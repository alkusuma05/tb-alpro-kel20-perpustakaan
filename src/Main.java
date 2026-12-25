import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * Program utama Tugas Besar Algoritma dan Pemrograman - Kelompok 20 (Kelas E).
 * Anggota:
 *   1. Anabela Salmaa Naifah  (202510370110295)
 *   2. Fajar Aisyah Al Kusuma (202510370110236)
 *   3. Muhammad Razya Saleh   (202510370110298)
 *
 * Studi Kasus : Perpustakaan (Atribut: Tahun Terbit, rentang 1990-2026)
 * Sorting     : Selection Sort dan Shell Sort
 * Searching   : Linear Search dan Interpolation Search
 *
 * Argumen baris perintah opsional:
 *   java -cp out Main --generate   : cetak ringkasan dan ekspor dataset 10.000 baris
 *   java -cp out Main --verify     : jalankan 10 pemeriksaan kebenaran otomatis
 *   java -cp out Main --benchmark  : jalankan 24 + 32 skenario dan ekspor CSV
 * Tanpa argumen: membuka menu interaktif 0-5 untuk demo langsung atau video.
 */
public class Main {

    /**
     * Titik masuk utama program Java.
     */
    public static void main(String[] args) throws IOException {
        // Bangkitkan dataset utama 10.000 Tahun Terbit sekali di awal (seed Random 42).
        DataGenerator.DatasetInfo info = DataGenerator.generateDefault();

        // Jika ada argumen CLI, jalankan mode otomatis yang sesuai lalu keluar.
        if (args.length > 0) {
            String mode = args[0].toLowerCase(); // normalkan ke huruf kecil
            switch (mode) {
                case "--generate":
                    cetakHeader();
                    DataGenerator.cetakRingkasan(info);
                    DataGenerator.simpanKeCsv(info, Paths.get("data", "tahun_terbit_10000.csv"));
                    System.out.println("\nDataset diekspor ke data/tahun_terbit_10000.csv");
                    return;
                case "--verify":
                    cetakHeader();
                    boolean ok = BenchmarkRunner.jalankanVerifikasiOtomatis(info);
                    System.exit(ok ? 0 : 1); // kode 0 jika semua tes lulus, 1 jika ada yang gagal
                    return;
                case "--benchmark":
                    cetakHeader();
                    DataGenerator.cetakRingkasan(info);
                    boolean valid = BenchmarkRunner.jalankanVerifikasiOtomatis(info);
                    BenchmarkRunner.jalankanSemua(info);
                    System.exit(valid ? 0 : 1);
                    return;
                default:
                    System.out.println("Argumen tidak dikenal: " + args[0]);
                    System.out.println("Pilihan: --generate | --verify | --benchmark");
                    return;
            }
        }

        // Bila tanpa argumen, tampilkan menu interaktif bagi pengguna.
        jalankanMenuInteraktif(info);
    }

    /**
     * Menampilkan informasi singkat identitas kelompok dan studi kasus di konsol.
     */
    private static void cetakHeader() {
        System.out.println("========================================================================");
        System.out.println("  TUGAS BESAR ALGORITMA DAN PEMROGRAMAN - KELOMPOK 20 (KELAS E)");
        System.out.println("  Studi Kasus : Perpustakaan (Atribut: Tahun Terbit, 1990 - 2026)");
        System.out.println("  Algoritma   : Selection Sort & Shell Sort | Linear & Interpolation");
        System.out.println("  Anggota     : Anabela S.N. | Fajar Aisyah A.K. | Muhammad Razya S.");
        System.out.println("========================================================================");
    }

    /**
     * Loop menu interaktif 0-5 untuk demo pembangkitan data, trace, dan pengujian target.
     */
    private static void jalankanMenuInteraktif(DataGenerator.DatasetInfo info) throws IOException {
        Scanner scanner = new Scanner(System.in); // pembaca input keyboard pengguna

        while (true) {
            System.out.println();
            cetakHeader();
            System.out.println("  [1] Tampilkan pembangkitan dataset & distribusi tahun terbit");
            System.out.println("  [2] Demo trace kecil (per pass / per gap / per probe)");
            System.out.println("  [3] Demo interaktif sorting & searching pada ukuran uji pilihan");
            System.out.println("  [4] Jalankan benchmark lengkap (24 + 32 skenario) & ekspor CSV");
            System.out.println("  [5] Jalankan verifikasi otomatis kebenaran & edge case");
            System.out.println("  [0] Keluar");
            System.out.println("------------------------------------------------------------------------");

            int pilihan = bacaInt(scanner, "Pilih menu (0-5): "); // baca pilihan menu dengan validasi
            System.out.println();

            switch (pilihan) {
                case 1:
                    DataGenerator.cetakRingkasan(info);
                    tampilkanRingkasanDistribusi(info);
                    break;
                case 2:
                    demoTraceKecil();
                    break;
                case 3:
                    demoUkuranPilihan(scanner, info);
                    break;
                case 4:
                    BenchmarkRunner.jalankanSemua(info);
                    break;
                case 5:
                    BenchmarkRunner.jalankanVerifikasiOtomatis(info);
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih.");
                    return;
                default:
                    System.out.println("Pilihan belum tersedia, masukkan angka 0 sampai 5.");
            }
        }
    }

    /**
     * Menampilkan tahun dengan jumlah kemunculan paling sedikit dan paling banyak.
     */
    private static void tampilkanRingkasanDistribusi(DataGenerator.DatasetInfo info) {
        int[] freq = DatasetHelper.hitungFrekuensiRentang(
                info.data, info.nilaiMinimumBatas, info.nilaiMaksimumBatas);
        int minF = freq[0];                      // frekuensi terendah sementara
        int maxF = freq[0];                      // frekuensi tertinggi sementara
        int tahunMinF = info.nilaiMinimumBatas;  // tahun dengan frekuensi terendah
        int tahunMaxF = info.nilaiMinimumBatas;  // tahun dengan frekuensi tertinggi

        // Telusuri seluruh 37 slot tahun (1990-2026).
        for (int i = 1; i < freq.length; i++) {
            int th = info.nilaiMinimumBatas + i;
            if (freq[i] < minF) {
                minF = freq[i];
                tahunMinF = th;
            }
            if (freq[i] > maxF) {
                maxF = freq[i];
                tahunMaxF = th;
            }
        }
        System.out.println("\nRingkasan distribusi 37 tahun terbit (1990-2026):");
        System.out.println("  Frekuensi terendah  : tahun " + tahunMinF + " (" + minF + " buku)");
        System.out.println("  Frekuensi tertinggi : tahun " + tahunMaxF + " (" + maxF + " buku)");
    }

    /**
     * Demo visual memakai 8 sampel tahun terbit agar langkah tiap algoritma mudah dijelaskan.
     */
    private static void demoTraceKecil() {
        int[] sampel = {2019, 1998, 2025, 2004, 2012, 1991, 2021, 2008};

        // 1. Trace Selection Sort pada salinan pertama.
        System.out.println("--- Trace Selection Sort (Ascending) ---");
        int[] salinSel = DatasetHelper.salinArray(sampel);
        SelectionSort.sortAscendingWithTrace(salinSel);

        // 2. Trace Shell Sort pada salinan kedua agar mulai dari kondisi acak yang sama.
        System.out.println("\n--- Trace Shell Sort (Ascending, Gap n/2 -> 1) ---");
        int[] salinShl = DatasetHelper.salinArray(sampel);
        ShellSort.sortAscendingWithTrace(salinShl);

        // 3. Trace Linear Search untuk target yang ada (2021).
        System.out.println("\n--- Trace Linear Search (target = 2021) ---");
        LinearSearch.searchWithTrace(salinShl, 2021);

        // 4. Trace Interpolation Search untuk target yang ada (2021).
        System.out.println("\n--- Trace Interpolation Search (target = 2021) ---");
        InterpolationSearch.searchWithTrace(salinShl, 2021);

        // 5. Trace Interpolation Search untuk target di luar rentang (2030).
        System.out.println("\n--- Trace Interpolation Search (target tidak ditemukan = 2030) ---");
        InterpolationSearch.searchWithTrace(salinShl, 2030);
    }

    /**
     * Demo interaktif: pengguna memilih ukuran array dan target tahun yang dicari.
     */
    private static void demoUkuranPilihan(Scanner scanner, DataGenerator.DatasetInfo info) {
        System.out.println("Pilih ukuran subset: 100 | 1000 | 5000 | 10000");
        int n = bacaInt(scanner, "Ukuran data: ");
        if (n <= 0 || n > info.data.length) {
            System.out.println("Ukuran harus di antara 1 sampai " + info.data.length + ".");
            return;
        }

        // Ambil awalan array dan siapkan dua salinan identik untuk kedua algoritma sorting.
        int[] awal = DatasetHelper.ambilAwalan(info.data, n);
        int[] arrSel = DatasetHelper.salinArray(awal);
        int[] arrShl = DatasetHelper.salinArray(awal);

        System.out.println("\n[1] Pengurutan Ascending (n=" + n + ")");
        DatasetHelper.tampilkanSebagian("Sebelum sorting ", awal, 15, 5);

        // Jalankan Selection Sort dan Shell Sort secara terpisah pada salinannya masing-masing.
        Metrics.SortResult resSel = SelectionSort.sortAscending(arrSel);
        Metrics.SortResult resShl = ShellSort.sortAscending(arrShl);

        DatasetHelper.tampilkanSebagian("Sesudah (Sel.)  ", arrSel, 15, 5);
        DatasetHelper.tampilkanSebagian("Sesudah (Shell) ", arrShl, 15, 5);
        System.out.println("Selection Sort : waktu = " + resSel.executionTimeNs
                + " ns | perbandingan = " + resSel.comparisons
                + " | swap = " + resSel.secondaryOps
                + " | valid = " + DatasetHelper.isSortedAscending(arrSel));
        System.out.println("Shell Sort     : waktu = " + resShl.executionTimeNs
                + " ns | perbandingan = " + resShl.comparisons
                + " | shift = " + resShl.secondaryOps
                + " | valid = " + DatasetHelper.isSortedAscending(arrShl));

        // Tampilkan contoh target valid agar pengguna mudah mencoba posisi awal, tengah, akhir.
        System.out.println("\n[2] Pencarian pada data terurut (contoh nilai tersedia: awal="
                + arrShl[0] + ", tengah=" + arrShl[n / 2] + ", akhir=" + arrShl[n - 1]
                + ", tidak ada=2030)");
        int target = bacaInt(scanner, "Masukkan target tahun terbit: ");

        // Uji kedua algoritma pencarian pada array terurut dan target yang sama persis.
        Metrics.SearchResult rLin = LinearSearch.search(arrShl, target);
        Metrics.SearchResult rInt = InterpolationSearch.search(arrShl, target);

        tampilkanHasilCari("Linear Search", target, rLin);
        tampilkanHasilCari("Interpolation Search", target, rInt);

        // Jelaskan secara otomatis bila kedua algoritma menunjuk indeks berbeda akibat duplikasi.
        if (rLin.foundIndex >= 0 && rInt.foundIndex >= 0 && rLin.foundIndex != rInt.foundIndex) {
            int freq = DatasetHelper.hitungKemunculan(arrShl, target);
            System.out.println("Catatan duplikasi: tahun " + target + " muncul " + freq
                    + " kali; Linear berhenti di indeks pertama (" + rLin.foundIndex
                    + "), sedangkan Interpolation mendarat di indeks " + rInt.foundIndex + ".");
        }
    }

    /**
     * Menampilkan satu baris ringkasan hasil pencarian dengan pesan jelas bila gagal.
     */
    private static void tampilkanHasilCari(String nama, int target, Metrics.SearchResult res) {
        if (res.foundIndex >= 0) {
            System.out.println(nama + " : DITEMUKAN tahun " + target
                    + " di indeks " + res.foundIndex
                    + " | waktu = " + res.executionTimeNs + " ns"
                    + " | perbandingan = " + res.comparisons
                    + (res.probes > 0 ? " | probe = " + res.probes : ""));
        } else {
            System.out.println(nama + " : Tahun " + target + " TIDAK DITEMUKAN dalam array"
                    + " | waktu = " + res.executionTimeNs + " ns"
                    + " | perbandingan = " + res.comparisons
                    + (res.probes > 0 ? " | probe = " + res.probes : ""));
        }
    }

    /**
     * Membaca bilangan bulat dari input pengguna dengan pencegahan error non-angka.
     */
    private static int bacaInt(Scanner scanner, String pesan) {
        while (true) {
            System.out.print(pesan);
            String baris = scanner.nextLine().trim(); // baca satu baris dan buang spasi tepi
            try {
                return Integer.parseInt(baris); // konversi teks ke integer
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat. Coba lagi.");
            }
        }
    }
}
