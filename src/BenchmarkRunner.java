import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Locale;

/**
 * Pengelola seluruh skenario eksperimen, warm-up JVM, validasi otomatis,
 * serta ekspor data hasil pengukuran ke format CSV di folder results/.
 *
 * Skenario wajib sesuai Panduan Tugas Besar:
 * - Sorting  : 2 algoritma x 4 ukuran (100, 1000, 5000, 10000) x 3 kondisi = 24 skenario
 * - Searching: 2 algoritma x 4 ukuran (100, 1000, 5000, 10000) x 4 posisi  = 32 skenario
 * - Pengulangan: 7 run resmi per skenario (melebihi batas minimal 5 run di Panduan).
 * - Khusus searching, tiap run menjalankan batch 200 panggilan berulang di dalam timer
 *   agar waktu nanodetik yang sangat kecil tidak terdistorsi oleh resolusi clock OS.
 */
public class BenchmarkRunner {

    public static final int[] UKURAN_DATA = {100, 1000, 5000, 10000};
    public static final int PENGULANGAN_SORTING = 7;
    public static final int PENGULANGAN_SEARCHING = 7;
    public static final int BATCH_SEARCHING = 200;
    public static final int TARGET_TIDAK_DITEMUKAN = 2030; // di luar rentang 1990-2026

    // Variabel volatile mencegah optimasi JIT menghapus pemanggilan algoritma (dead-code elimination).
    private static volatile long blackhole = 0L;

    /**
     * Menjalankan benchmark penuh, verifikasi kebenaran, dan menulis seluruh file CSV.
     */
    public static void jalankanSemua(DataGenerator.DatasetInfo info) throws IOException {
        Path dirData = Paths.get("data");
        Path dirResults = Paths.get("results");
        Files.createDirectories(dirData);
        Files.createDirectories(dirResults);

        // 1. Simpan dataset mentah dan statistik distribusi Tahun Terbit (1990-2026).
        DataGenerator.simpanKeCsv(info, dirData.resolve("tahun_terbit_10000.csv"));
        eksporDistribusiDanStatistik(info, dirResults);

        // 2. Warm-up JVM terlebih dahulu agar kompilasi JIT tidak mengotori run pertama.
        System.out.println("Menjalankan warm-up JVM sebelum pengukuran resmi...");
        lakukanWarmup(info.data);

        // 3. Jalankan 24 skenario sorting + 32 skenario searching + uji samping Linear random vs sorted.
        boolean semuaValid = true;
        semuaValid &= jalankanEksperimenSorting(info.data, dirResults);
        semuaValid &= jalankanEksperimenSearching(info.data, dirResults);
        jalankanUjiTambahanLinear(info.data, dirResults);

        System.out.println("\nStatus validasi seluruh skenario benchmark: "
                + (semuaValid ? "LULUS (100% VALID)" : "ADA YANG GAGAL - CEK LOG"));
        System.out.println("File CSV tersimpan di folder: data/ dan results/");
    }

    /**
     * Warm-up agar metode inti sudah di-compile oleh JIT sebelum System.nanoTime() dicatat.
     */
    private static void lakukanWarmup(int[] dataUtama) {
        int[] sampleRandom = DatasetHelper.ambilAwalan(dataUtama, 1000);
        int[] sampleSorted = DatasetHelper.salinArray(sampleRandom);
        ShellSort.sortAscending(sampleSorted);
        int target = sampleSorted[sampleSorted.length / 2];

        for (int i = 0; i < 4; i++) {
            int[] a = DatasetHelper.salinArray(sampleRandom);
            int[] b = DatasetHelper.salinArray(sampleRandom);
            blackhole += SelectionSort.sortAscending(a).comparisons;
            blackhole += ShellSort.sortAscending(b).comparisons;
        }
        for (int i = 0; i < 300; i++) {
            blackhole += LinearSearch.search(sampleSorted, target).foundIndex;
            blackhole += InterpolationSearch.search(sampleSorted, target).foundIndex;
        }
    }

    private static void eksporDistribusiDanStatistik(DataGenerator.DatasetInfo info, Path dirResults)
            throws IOException {
        int[] freq = DatasetHelper.hitungFrekuensiRentang(
                info.data, info.nilaiMinimumBatas, info.nilaiMaksimumBatas);

        try (PrintWriter out = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("distribusi_tahun_10000.csv")))) {
            out.println("tahun_terbit,frekuensi");
            for (int i = 0; i < freq.length; i++) {
                out.println((info.nilaiMinimumBatas + i) + "," + freq[i]);
            }
        }

        try (PrintWriter out = new PrintWriter(
                Files.newBufferedWriter(dirResults.resolve("dataset_stats.csv")))) {
            out.println("ukuran,min,max,jumlah_unik,target_awal,target_tengah,target_akhir,target_tidak_ada,duplikat_akhir");
            for (int n : UKURAN_DATA) {
                int[] sub = DatasetHelper.ambilAwalan(info.data, n);
                int[] sorted = DatasetHelper.salinArray(sub);
                ShellSort.sortAscending(sorted);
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
                    int[] randomArr = DatasetHelper.ambilAwalan(dataUtama, n);
                    int[] ascArr = DatasetHelper.salinArray(randomArr);
                    // Susun kondisi Ascending & Descending memakai algoritma manual (bukan Arrays.sort).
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

                        for (int r = 1; r <= PENGULANGAN_SORTING; r++) {
                            // Kembalikan array ke kondisi awal sebelum setiap pengulangan.
                            int[] kerja = DatasetHelper.salinArray(sumber);
                            Metrics.SortResult res = "Selection Sort".equals(algo)
                                    ? SelectionSort.sortAscending(kerja)
                                    : ShellSort.sortAscending(kerja);

                            // Validasi kebenaran hasil pengurutan di luar blok timer.
                            boolean terurut = DatasetHelper.isSortedAscending(kerja);
                            boolean isiSama = DatasetHelper.memilikiIsiIdentik(sumber, kerja);
                            if (!terurut || !isiSama) {
                                validKasus = false;
                            }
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
                            blackhole += kerja[0] + kerja[n - 1];

                            runsOut.printf(Locale.US, "%s,%d,%s,%d,%d,%d,%d,%s%n",
                                    algo, n, kondisi, r, res.executionTimeNs,
                                    res.comparisons, res.secondaryOps, res.secondaryLabel);
                        }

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
                ShellSort.sortAscending(sorted);

                // Target eksplisit identik untuk kedua algoritma pada tiap ukuran data.
                int[] targets = {
                    sorted[0],                 // Awal
                    sorted[n / 2],             // Tengah
                    sorted[n - 1],             // Akhir
                    TARGET_TIDAK_DITEMUKAN     // Tidak ditemukan (2030 > 2026)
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

                            // Ukur waktu untuk BATCH_SEARCHING panggilan berulang agar lebih presisi.
                            long startBatch = System.nanoTime();
                            if ("Linear Search".equals(algo)) {
                                for (int b = 0; b < BATCH_SEARCHING; b++) {
                                    Metrics.SearchResult res = LinearSearch.search(sorted, target);
                                    idx = res.foundIndex;
                                    cmp = res.comparisons;
                                    prb = res.probes;
                                    blackhole += idx;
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
                            double perCallNs = (double) totalBatchNs / BATCH_SEARCHING;

                            // Validasi status ditemukan / tidak ditemukan dan nilai pada indeks hasil.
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
     * Uji tambahan (terpisah dari 32 skenario wajib): memperlihatkan bahwa Linear Search
     * tetap bekerja langsung pada data acak tanpa sorting terlebih dahulu.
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
     * Pemeriksaan otomatis untuk memastikan keempat algoritma tahan uji edge case
     * (array kosong, 1 elemen, semua nilai sama, target di bawah min / di atas max).
     */
    public static boolean jalankanVerifikasiOtomatis(DataGenerator.DatasetInfo info) {
        System.out.println("\n=== VERIFIKASI OTOMATIS KEBENARAN ALGORITMA ===");
        int lulus = 0;
        int total = 0;

        // 1. Cek Selection Sort comparison count selalu n*(n-1)/2 dan hasil sama dengan Shell Sort.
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

        // 2. Cek edge cases Interpolation Search & Linear Search.
        int[][] edgeArrays = {
            {},                              // array kosong
            {2015},                          // 1 elemen
            {2010, 2010, 2010, 2010, 2010},  // seluruh nilai identik (uji anti bagi-nol)
            {1990, 1995, 2000, 2010, 2026}   // unik terdistribusi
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

        // 3. Cek efek duplikasi pada n = 10000 untuk tahun 2026.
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
     * Memastikan variabel volatile pernah dipakai (menghindari warning IDE).
     */
    public static long getBlackhole() {
        return blackhole;
    }
}
