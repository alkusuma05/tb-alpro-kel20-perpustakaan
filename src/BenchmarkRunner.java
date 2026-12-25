import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Locale;

/**
 * Pengelola seluruh skenario eksperimen, warm-up JVM, verifikasi otomatis,
 * serta ekspor data hasil pengukuran ke format CSV pada folder data/ dan results/.
 *
 * Rancangan eksperimen sesuai Panduan Tugas Besar:
 * - Sorting  : 2 algoritma x 4 ukuran (100, 1000, 5000, 10000) x 3 kondisi = 24 skenario.
 * - Searching: 2 algoritma x 4 ukuran (100, 1000, 5000, 10000) x 4 posisi  = 32 skenario.
 * - Pengulangan: 7 run resmi per skenario (melebihi syarat minimal 5 run).
 * - Khusus searching, tiap run menjalankan batch 200 panggilan berulang di dalam timer
 *   agar durasi nanodetik yang sangat kecil tidak terganggu resolusi clock sistem operasi.
 */
public class BenchmarkRunner {

    public static final int[] UKURAN_DATA = {100, 1000, 5000, 10000}; // 4 ukuran pengujian wajib
    public static final int PENGULANGAN_SORTING = 7;                  // jumlah run sorting per skenario
    public static final int PENGULANGAN_SEARCHING = 7;                // jumlah run searching per skenario
    public static final int BATCH_SEARCHING = 200;                    // panggilan berulang per run searching
    public static final int TARGET_TIDAK_DITEMUKAN = 2030;            // sengaja di luar rentang 1990-2026

    // Variabel volatile mencegah optimasi JIT menghapus pemanggilan algoritma yang tidak dicetak.
    private static volatile long blackhole = 0L;

    /**
     * Menjalankan seluruh tahapan benchmark dan menulis semua file CSV hasil eksperimen.
     */
    public static void jalankanSemua(DataGenerator.DatasetInfo info) throws IOException {
        Path dirData = Paths.get("data");       // folder penyimpanan dataset mentah
        Path dirResults = Paths.get("results"); // folder penyimpanan CSV hasil benchmark
        Files.createDirectories(dirData);       // pastikan folder data/ ada
        Files.createDirectories(dirResults);    // pastikan folder results/ ada

        // 1. Ekspor dataset 10.000 baris dan statistik distribusi 37 tahun unik (1990-2026).
        DataGenerator.simpanKeCsv(info, dirData.resolve("tahun_terbit_10000.csv"));
        eksporDistribusiDanStatistik(info, dirResults);

        // 2. Warm-up JVM agar kompilasi JIT tidak mengotori pengukuran run pertama.
        System.out.println("Menjalankan warm-up JVM sebelum pengukuran resmi...");
        lakukanWarmup(info.data);

        // 3. Jalankan 24 skenario sorting, 32 skenario searching, dan 1 uji tambahan Linear.
        boolean semuaValid = true;
        semuaValid &= jalankanEksperimenSorting(info.data, dirResults);
        semuaValid &= jalankanEksperimenSearching(info.data, dirResults);
        jalankanUjiTambahanLinear(info.data, dirResults);

        System.out.println("\nStatus validasi seluruh skenario benchmark: "
                + (semuaValid ? "LULUS (100% VALID)" : "ADA YANG GAGAL - CEK LOG"));
        System.out.println("File CSV tersimpan di folder: data/ dan results/");
    }

    /**
     * Memanaskan loop utama keempat algoritma agar JIT sudah mengompilasi kode sebelum timer dicatat.
     */
    private static void lakukanWarmup(int[] dataUtama) {
        int[] sampleRandom = DatasetHelper.ambilAwalan(dataUtama, 1000); // sampel acak 1.000 elemen
        int[] sampleSorted = DatasetHelper.salinArray(sampleRandom);     // salinan untuk diurutkan
        ShellSort.sortAscending(sampleSorted);                           // siapkan array terurut
        int target = sampleSorted[sampleSorted.length / 2];              // pilih target tengah

        // 4 pemanasan untuk masing-masing algoritma sorting.
        for (int i = 0; i < 4; i++) {
            int[] a = DatasetHelper.salinArray(sampleRandom);
            int[] b = DatasetHelper.salinArray(sampleRandom);
            blackhole += SelectionSort.sortAscending(a).comparisons;
            blackhole += ShellSort.sortAscending(b).comparisons;
        }
        // 300 pemanasan untuk masing-masing algoritma searching.
        for (int i = 0; i < 300; i++) {
            blackhole += LinearSearch.search(sampleSorted, target).foundIndex;
            blackhole += InterpolationSearch.search(sampleSorted, target).foundIndex;
        }
    }

    /**
     * Menulis file distribusi frekuensi 37 tahun dan statistik target eksplisit per ukuran.
     */
    private static void eksporDistribusiDanStatistik(DataGenerator.DatasetInfo info, Path dirResults)
            throws IOException {
        int[] freq = DatasetHelper.hitungFrekuensiRentang(
                info.data, info.nilaiMinimumBatas, info.nilaiMaksimumBatas);

        // Tulis frekuensi kemunculan tiap tahun (1990-2026) pada 10.000 data.
        try (PrintWriter out = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("distribusi_tahun_10000.csv")))) {
            out.println("tahun_terbit,frekuensi");
            for (int i = 0; i < freq.length; i++) {
                out.println((info.nilaiMinimumBatas + i) + "," + freq[i]);
            }
        }

        // Tulis min, max, jumlah tahun unik, dan daftar target pencarian eksplisit tiap ukuran.
        try (PrintWriter out = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("dataset_stats.csv")))) {
            out.println("ukuran,min,max,jumlah_unik,target_awal,target_tengah,target_akhir,target_tidak_ada,duplikat_akhir");
            for (int n : UKURAN_DATA) {
                int[] sub = DatasetHelper.ambilAwalan(info.data, n);
                int[] sorted = DatasetHelper.salinArray(sub);
                ShellSort.sortAscending(sorted); // urutkan manual agar tahu posisi target
                int min = DatasetHelper.cariMin(sub);
                int max = DatasetHelper.cariMax(sub);
                int unik = DatasetHelper.hitungJumlahNilaiUnik(sub);
                int dupAkhir = DatasetHelper.hitungKemunculan(sorted, sorted[n - 1]);
                out.printf(Locale.US, "%d,%d,%d,%d,%d,%d,%d,%d,%d%n",
                        n, min, max, unik, sorted[0], sorted[n / 2], sorted[n - 1],
                        TARGET_TIDAK_DITEMUKAN, dupAkhir);
            }
        }
    }

    /**
     * Menjalankan 24 skenario sorting (2 algoritma x 4 ukuran x 3 kondisi awal).
     */
    private static boolean jalankanEksperimenSorting(int[] dataUtama, Path dirResults) throws IOException {
        String[] daftarAlgoritma = {"Selection Sort", "Shell Sort"};
        String[] daftarKondisi = {"Random", "Ascending", "Descending"};
        boolean semuaValid = true;

        System.out.println("\n=== EKSPERIMEN SORTING (2 x 4 x 3 = 24 Skenario, "
                + PENGULANGAN_SORTING + " Pengulangan) ===");
        System.out.printf("%-15s %7s %-11s %14s %14s %12s %7s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata(ns)", "Perbandingan", "Swap/Shift", "Valid");
        System.out.println("---------------------------------------------------------------------------------------");

        try (PrintWriter runsOut = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("sorting_runs.csv")));
             PrintWriter sumOut = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("sorting_summary.csv")))) {

            runsOut.println("algoritma,ukuran,kondisi,run,waktu_ns,perbandingan,operasi_sekunder,label_sekunder");
            sumOut.println("algoritma,ukuran,kondisi,rata_rata_waktu_ns,min_waktu_ns,max_waktu_ns,std_waktu_ns,perbandingan,operasi_sekunder,label_sekunder,valid");

            for (String algo : daftarAlgoritma) {
                for (int n : UKURAN_DATA) {
                    // Siapkan ketiga kondisi input secara manual (tanpa Arrays.sort).
                    int[] randomArr = DatasetHelper.ambilAwalan(dataUtama, n);
                    int[] ascArr = DatasetHelper.salinArray(randomArr);
                    ShellSort.sortAscending(ascArr);
                    int[] descArr = DatasetHelper.balikArray(ascArr);

                    for (String kondisi : daftarKondisi) {
                        int[] sumber;
                        if ("Random".equals(kondisi)) {
                            sumber = randomArr;
                        } else if ("Ascending".equals(kondisi)) {
                            sumber = ascArr;
                        } else {
                            sumber = descArr;
                        }

                        double[] waktuSampel = new double[PENGULANGAN_SORTING];
                        long comparisonsTetap = -1;
                        long sekunderTetap = -1;
                        String labelSekunder = "";
                        boolean validKasus = true;

                        // Ulangi 7 kali dan kembalikan array ke kondisi awal sebelum tiap run.
                        for (int r = 1; r <= PENGULANGAN_SORTING; r++) {
                            int[] kerja = DatasetHelper.salinArray(sumber); // reset array di luar timer
                            Metrics.SortResult res = "Selection Sort".equals(algo)
                                    ? SelectionSort.sortAscending(kerja)
                                    : ShellSort.sortAscending(kerja);

                            // Periksa urutan akhir dan kelengkapan elemen (di luar timer).
                            boolean terurut = DatasetHelper.isSortedAscending(kerja);
                            boolean isiSama = DatasetHelper.memilikiIsiIdentik(sumber, kerja);
                            if (!terurut || !isiSama) {
                                validKasus = false;
                            }
                            // Checksum matematis wajib khusus Selection Sort: selalu n*(n-1)/2.
                            if ("Selection Sort".equals(algo)) {
                                long eksak = (long) n * (n - 1) / 2;
                                if (res.comparisons != eksak) {
                                    validKasus = false;
                                }
                            }

                            waktuSampel[r - 1] = res.executionTimeNs;
                            comparisonsTetap = res.comparisons;
                            sekunderTetap = res.secondaryOps;
                            labelSekunder = res.secondaryLabel;
                            blackhole += kerja[0] + kerja[n - 1]; // jaga agar hasil tetap dipakai JVM

                            // Simpan log mentah setiap run (memakai Locale.US agar desimal memakai titik).
                            runsOut.printf(Locale.US, "%s,%d,%s,%d,%d,%d,%d,%s%n",
                                    algo, n, kondisi, r, res.executionTimeNs,
                                    res.comparisons, res.secondaryOps, res.secondaryLabel);
                        }

                        // Hitung statistik rata-rata, min, max, dan simpangan baku dari 7 run.
                        Metrics.TimingStats stats = Metrics.TimingStats.dariSampel(waktuSampel);
                        semuaValid &= validKasus;

                        sumOut.printf(Locale.US, "%s,%d,%s,%.2f,%.2f,%.2f,%.2f,%d,%d,%s,%s%n",
                                algo, n, kondisi, stats.average, stats.min, stats.max, stats.stdDev,
                                comparisonsTetap, sekunderTetap, labelSekunder, validKasus ? "YA" : "TIDAK");

                        System.out.printf(Locale.US, "%-15s %7d %-11s %14.1f %14d %12d %7s%n",
                                algo, n, kondisi, stats.average, comparisonsTetap, sekunderTetap,
                                validKasus ? "YA" : "TIDAK");
                    }
                }
            }
        }
        return semuaValid;
    }

    /**
     * Menjalankan 32 skenario searching (2 algoritma x 4 ukuran x 4 posisi target)
     * menggunakan array terurut ascending dan target yang identik.
     */
    private static boolean jalankanEksperimenSearching(int[] dataUtama, Path dirResults) throws IOException {
        String[] daftarAlgoritma = {"Linear Search", "Interpolation Search"};
        String[] posisiLabels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
        boolean semuaValid = true;

        System.out.println("\n=== EKSPERIMEN SEARCHING (2 x 4 x 4 = 32 Skenario, "
                + PENGULANGAN_SEARCHING + " Run x " + BATCH_SEARCHING + " Batch) ===");
        System.out.printf("%-21s %6s %-16s %6s %7s %13s %12s %6s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Target", "Indeks", "Rata-rata(ns)", "Perbandingan", "Probe");
        System.out.println("------------------------------------------------------------------------------------------------");

        try (PrintWriter runsOut = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("searching_runs.csv")));
             PrintWriter sumOut = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("searching_summary.csv")))) {

            runsOut.println("algoritma,ukuran,posisi_target,target,run,batch_size,waktu_total_batch_ns,waktu_per_call_ns,perbandingan,probe,indeks_ditemukan");
            sumOut.println("algoritma,ukuran,posisi_target,target,indeks_ditemukan,indeks_pertama_asli,jumlah_duplikat,rata_rata_waktu_ns,min_waktu_ns,max_waktu_ns,std_waktu_ns,perbandingan,jumlah_probe,valid");

            for (int n : UKURAN_DATA) {
                int[] raw = DatasetHelper.ambilAwalan(dataUtama, n);
                int[] sorted = DatasetHelper.salinArray(raw);
                ShellSort.sortAscending(sorted); // prasyarat wajib Interpolation Search

                // Target eksplisit identik untuk kedua algoritma pada ukuran n ini.
                int[] targets = {
                    sorted[0],              // posisi Awal
                    sorted[n / 2],          // posisi Tengah
                    sorted[n - 1],          // posisi Akhir
                    TARGET_TIDAK_DITEMUKAN  // di luar rentang 1990-2026
                };

                for (String algo : daftarAlgoritma) {
                    for (int p = 0; p < posisiLabels.length; p++) {
                        String posisi = posisiLabels[p];
                        int target = targets[p];
                        int indeksPertama = DatasetHelper.indeksKemunculanPertama(sorted, target);
                        int duplikat = DatasetHelper.hitungKemunculan(sorted, target);

                        double[] waktuSampel = new double[PENGULANGAN_SEARCHING];
                        int idxTerakhir = -1;
                        long cmpTerakhir = 0;
                        int probeTerakhir = 0;
                        boolean validKasus = true;

                        for (int r = 1; r <= PENGULANGAN_SEARCHING; r++) {
                            int idx = -1;
                            long cmp = 0;
                            int prb = 0;

                            // Ukur 200 panggilan berulang agar durasi jauh di atas resolusi clock OS.
                            long startBatch = System.nanoTime();
                            if ("Linear Search".equals(algo)) {
                                for (int b = 0; b < BATCH_SEARCHING; b++) {
                                    Metrics.SearchResult res = LinearSearch.search(sorted, target);
                                    idx = res.foundIndex;
                                    cmp = res.comparisons;
                                    prb = res.probes;
                                    blackhole += idx; // cegah penghapusan loop oleh JIT
                                }
                            } else {
                                for (int b = 0; b < BATCH_SEARCHING; b++) {
                                    Metrics.SearchResult res = InterpolationSearch.search(sorted, target);
                                    idx = res.foundIndex;
                                    cmp = res.comparisons;
                                    prb = res.probes;
                                    blackhole += idx;
                                }
                            }
                            long totalBatchNs = System.nanoTime() - startBatch;
                            double perCallNs = (double) totalBatchNs / BATCH_SEARCHING; // rata-rata per panggilan

                            // Validasi status ditemukan/tidak ditemukan dan kecocokan nilai pada indeks hasil.
                            boolean seharusnyaAda = (indeksPertama >= 0);
                            if (seharusnyaAda) {
                                if (idx < 0 || idx >= n || sorted[idx] != target) {
                                    validKasus = false;
                                }
                            } else if (idx != -1) {
                                validKasus = false;
                            }

                            waktuSampel[r - 1] = perCallNs;
                            idxTerakhir = idx;
                            cmpTerakhir = cmp;
                            probeTerakhir = prb;

                            runsOut.printf(Locale.US, "%s,%d,%s,%d,%d,%d,%d,%.2f,%d,%d,%d%n",
                                    algo, n, posisi, target, r, BATCH_SEARCHING,
                                    totalBatchNs, perCallNs, cmp, prb, idx);
                        }

                        Metrics.TimingStats stats = Metrics.TimingStats.dariSampel(waktuSampel);
                        semuaValid &= validKasus;

                        sumOut.printf(Locale.US, "%s,%d,%s,%d,%d,%d,%d,%.2f,%.2f,%.2f,%.2f,%d,%d,%s%n",
                                algo, n, posisi, target, idxTerakhir, indeksPertama, duplikat,
                                stats.average, stats.min, stats.max, stats.stdDev,
                                cmpTerakhir, probeTerakhir, validKasus ? "YA" : "TIDAK");

                        System.out.printf(Locale.US, "%-21s %6d %-16s %6d %7d %13.1f %12d %6d%n",
                                algo, n, posisi, target, idxTerakhir, stats.average, cmpTerakhir, probeTerakhir);
                    }
                }
            }
        }
        return semuaValid;
    }

    /**
     * Uji pelengkap (terpisah dari 32 skenario wajib) untuk membandingkan Linear Search
     * pada data acak dibanding data terurut.
     */
    private static void jalankanUjiTambahanLinear(int[] dataUtama, Path dirResults) throws IOException {
        try (PrintWriter out = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("linear_random_vs_sorted.csv")))) {
            out.println("ukuran,kondisi_data,posisi_target,target,indeks_ditemukan,perbandingan");
            for (int n : UKURAN_DATA) {
                int[] raw = DatasetHelper.ambilAwalan(dataUtama, n);
                int[] sorted = DatasetHelper.salinArray(raw);
                ShellSort.sortAscending(sorted);

                int[] targets = {sorted[0], sorted[n / 2], sorted[n - 1], TARGET_TIDAK_DITEMUKAN};
                String[] labels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};

                for (int i = 0; i < labels.length; i++) {
                    Metrics.SearchResult rRand = LinearSearch.search(raw, targets[i]);
                    Metrics.SearchResult rSort = LinearSearch.search(sorted, targets[i]);
                    out.printf(Locale.US, "%d,Random,%s,%d,%d,%d%n",
                            n, labels[i], targets[i], rRand.foundIndex, rRand.comparisons);
                    out.printf(Locale.US, "%d,Sorted,%s,%d,%d,%d%n",
                            n, labels[i], targets[i], rSort.foundIndex, rSort.comparisons);
                }
            }
        }
    }

    /**
     * Pengujian otomatis 10 kasus untuk memastikan kebenaran keempat algoritma,
     * checksum n*(n-1)/2, duplikasi, dan edge case (array kosong, 1 elemen, semua sama).
     */
    public static boolean jalankanVerifikasiOtomatis(DataGenerator.DatasetInfo info) {
        System.out.println("\n=== VERIFIKASI OTOMATIS KEBENARAN ALGORITMA ===");
        int lulus = 0; // jumlah pengujian yang berhasil
        int total = 0; // jumlah pengujian yang dijalankan

        // 1. Cek Selection Sort selalu n*(n-1)/2 dan output identik dengan Shell Sort.
        for (int n : UKURAN_DATA) {
            int[] raw = DatasetHelper.ambilAwalan(info.data, n);
            int[] a = DatasetHelper.salinArray(raw);
            int[] b = DatasetHelper.salinArray(raw);
            Metrics.SortResult resSel = SelectionSort.sortAscending(a);
            Metrics.SortResult resShl = ShellSort.sortAscending(b);

            long eksak = (long) n * (n - 1) / 2;
            total++;
            boolean okSel = DatasetHelper.isSortedAscending(a)
                    && DatasetHelper.memilikiIsiIdentik(raw, a)
                    && resSel.comparisons == eksak;
            System.out.println("  [" + (okSel ? "OK" : "FAIL") + "] Selection Sort n=" + n
                    + " cmp=" + resSel.comparisons + " (eksak " + eksak + ")");
            if (okSel) lulus++;

            total++;
            boolean okShl = DatasetHelper.isSortedAscending(b)
                    && DatasetHelper.memilikiIsiIdentik(raw, b)
                    && DatasetHelper.samaPersis(a, b);
            System.out.println("  [" + (okShl ? "OK" : "FAIL") + "] Shell Sort     n=" + n
                    + " identik dgn Selection Sort, cmp=" + resShl.comparisons);
            if (okShl) lulus++;
        }

        // 2. Cek edge case searching: array kosong, 1 elemen, semua sama, dan di luar rentang.
        int[][] edgeArrays = {
            {},                             // array kosong
            {2015},                         // hanya 1 elemen
            {2010, 2010, 2010, 2010, 2010}, // semua sama (menguji guard anti bagi-nol)
            {1990, 1995, 2000, 2010, 2026}  // terdistribusi unik
        };
        int[] edgeTargets = {2015, 2010, 1985, 2005, 2030};
        boolean edgeOk = true;
        for (int[] arr : edgeArrays) {
            for (int t : edgeTargets) {
                Metrics.SearchResult rLin = LinearSearch.search(arr, t);
                Metrics.SearchResult rInt = InterpolationSearch.search(arr, t);
                boolean adaLin = rLin.foundIndex >= 0;
                boolean adaInt = rInt.foundIndex >= 0;
                if (adaLin != adaInt) {
                    edgeOk = false;
                    System.out.println("  [FAIL] Beda status pada " + Arrays.toString(arr) + " target=" + t);
                } else if (adaInt && arr[rInt.foundIndex] != t) {
                    edgeOk = false;
                    System.out.println("  [FAIL] Salah nilai indeks pada " + Arrays.toString(arr) + " target=" + t);
                }
            }
        }
        total++;
        System.out.println("  [" + (edgeOk ? "OK" : "FAIL") + "] Edge case Searching (kosong, 1 elemen, semua sama, out-of-range)");
        if (edgeOk) lulus++;

        // 3. Cek efek duplikasi pada n = 10.000 untuk tahun 2026.
        int[] sortedFull = DatasetHelper.salinArray(info.data);
        ShellSort.sortAscending(sortedFull);
        int targetAkhir = sortedFull[sortedFull.length - 1];
        Metrics.SearchResult rL = LinearSearch.search(sortedFull, targetAkhir);
        Metrics.SearchResult rI = InterpolationSearch.search(sortedFull, targetAkhir);
        int freqAkhir = DatasetHelper.hitungKemunculan(sortedFull, targetAkhir);
        total++;
        boolean dupOk = rL.foundIndex >= 0 && rI.foundIndex >= 0
                && sortedFull[rL.foundIndex] == targetAkhir
                && sortedFull[rI.foundIndex] == targetAkhir;
        System.out.println("  [" + (dupOk ? "OK" : "FAIL") + "] Uji duplikasi target=" + targetAkhir
                + " (muncul " + freqAkhir + "x): Linear idx=" + rL.foundIndex
                + ", Interpolation idx=" + rI.foundIndex);
        if (dupOk) lulus++;

        System.out.println("Ringkasan verifikasi: " + lulus + "/" + total + " pengujian lulus.");
        return lulus == total;
    }

    /**
     * Mengembalikan nilai blackhole (menghindari warning variabel tidak pernah dibaca).
     */
    public static long getBlackhole() {
        return blackhole;
    }
}
