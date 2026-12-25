/*
 * VERSI GABUNGAN SATU FILE (ONLINE RUNNER) — TUGAS BESAR ALGORITMA & PEMROGRAMAN
 * Kelompok 20 — Kelas E (Program Studi Informatika, Universitas Muhammadiyah Malang)
 *
 * Anggota:
 *   1. Anabela Salmaa Naifah  (202510370110295)
 *   2. Fajar Aisyah Al Kusuma (202510370110236)
 *   3. Muhammad Razya Saleh   (202510370110298)
 *
 * Studi Kasus : Perpustakaan (Atribut: Tahun Terbit, 1990-2026, Random(42), n = 10.000)
 * Sorting     : Selection Sort dan Shell Sort (gap n/2 -> 1)
 * Searching   : Linear Search dan Interpolation Search (aman duplikat & overflow)
 *
 * Cara pakai di OnlineGDB (https://www.onlinegdb.com/online_java_compiler):
 *   1. Hapus kode bawaan, tempel seluruh isi file ini ke Main.java.
 *   2. Klik Run, lalu ketik menu 0-5 di konsol bawah (contoh: 1, 2, 3, 4, 5).
 *   3. Klik Share untuk mendapatkan tautan yang bisa langsung di-Run dosen/asisten.
 *
 * Catatan: Jika dijalankan di sandbox dengan STDIN kosong (mis. OneCompiler tanpa input),
 * program otomatis menampilkan ringkasan dataset, verifikasi 10/10, dan tabel benchmark.
 *
 * Versi modular 9 file, CSV, 6 grafik, laporan PDF, & Google Colab:
 *   GitHub : [ISI LINK GITHUB SETELAH DIUNGGAH]
 *   Colab  : [ISI LINK COLAB SETELAH DIUNGGAH]
 */

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

// ============================================================================
// Sumber asli: src/Main.java
// ============================================================================

/**
 * Program utama Tugas Besar Algoritma dan Pemrograman — Kelompok 20 (Kelas E).
 * Anggota:
 *   1. Anabela Salmaa Naifah  (202510370110295)
 *   2. Fajar Aisyah Al Kusuma (202510370110236)
 *   3. Muhammad Razya Saleh   (202510370110298)
 *
 * Studi Kasus : Perpustakaan (Atribut: Tahun Terbit, rentang 1990-2026)
 * Sorting     : Selection Sort dan Shell Sort
 * Searching   : Linear Search dan Interpolation Search
 *
 * Mode argumen CLI (opsional, berguna untuk Google Colab / otomasi):
 *   java -cp out Main --generate   : cetak & ekspor dataset 10.000 Tahun Terbit
 *   java -cp out Main --verify     : jalankan verifikasi otomatis & edge case
 *   java -cp out Main --benchmark  : jalankan seluruh 24 + 32 skenario & ekspor CSV
 * Tanpa argumen: membuka menu interaktif untuk demo langsung / rekaman video.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        DataGenerator.DatasetInfo info = DataGenerator.generateDefault();

        if (args.length > 0) {
            String mode = args[0].toLowerCase();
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
                    System.exit(ok ? 0 : 1);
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

        jalankanMenuInteraktif(info);
    }

    private static void cetakHeader() {
        System.out.println("========================================================================");
        System.out.println("  TUGAS BESAR ALGORITMA DAN PEMROGRAMAN - KELOMPOK 20 (KELAS E)");
        System.out.println("  Studi Kasus : Perpustakaan (Atribut: Tahun Terbit, 1990 - 2026)");
        System.out.println("  Algoritma   : Selection Sort & Shell Sort | Linear & Interpolation");
        System.out.println("  Anggota     : Anabela S.N. | Fajar Aisyah A.K. | Muhammad Razya S.");
        System.out.println("========================================================================");
    }

    private static void jalankanMenuInteraktif(DataGenerator.DatasetInfo info) throws IOException {
        Scanner scanner = new Scanner(System.in);

        boolean sudahAdaInput = false;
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

            Integer pilihanBox = bacaIntOpsional(scanner, "Pilih menu (0-5): ");
            if (pilihanBox == null) {
                System.out.println();
                if (!sudahAdaInput) {
                    System.out.println("[Info] STDIN kosong terdeteksi; menjalankan ringkasan, verifikasi, dan benchmark otomatis.");
                    DataGenerator.cetakRingkasan(info);
                    BenchmarkRunner.jalankanVerifikasiOtomatis(info);
                    BenchmarkRunner.jalankanSemua(info);
                } else {
                    System.out.println("Input berakhir. Program selesai.");
                }
                return;
            }
            sudahAdaInput = true;
            int pilihan = pilihanBox;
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

    private static void tampilkanRingkasanDistribusi(DataGenerator.DatasetInfo info) {
        int[] freq = DatasetHelper.hitungFrekuensiRentang(
                info.data, info.nilaiMinimumBatas, info.nilaiMaksimumBatas);
        int minF = freq[0], maxF = freq[0];
        int tahunMinF = info.nilaiMinimumBatas, tahunMaxF = info.nilaiMinimumBatas;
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

    private static void demoTraceKecil() {
        int[] sampel = {2019, 1998, 2025, 2004, 2012, 1991, 2021, 2008};

        System.out.println("--- Trace Selection Sort (Ascending) ---");
        int[] salinSel = DatasetHelper.salinArray(sampel);
        SelectionSort.sortAscendingWithTrace(salinSel);

        System.out.println("\n--- Trace Shell Sort (Ascending, Gap n/2 -> 1) ---");
        int[] salinShl = DatasetHelper.salinArray(sampel);
        ShellSort.sortAscendingWithTrace(salinShl);

        System.out.println("\n--- Trace Linear Search (target = 2021) ---");
        LinearSearch.searchWithTrace(salinShl, 2021);

        System.out.println("\n--- Trace Interpolation Search (target = 2021) ---");
        InterpolationSearch.searchWithTrace(salinShl, 2021);

        System.out.println("\n--- Trace Interpolation Search (target tidak ditemukan = 2030) ---");
        InterpolationSearch.searchWithTrace(salinShl, 2030);
    }

    private static void demoUkuranPilihan(Scanner scanner, DataGenerator.DatasetInfo info) {
        System.out.println("Pilih ukuran subset: 100 | 1000 | 5000 | 10000");
        int n = bacaInt(scanner, "Ukuran data: ");
        if (n <= 0 || n > info.data.length) {
            System.out.println("Ukuran harus di antara 1 sampai " + info.data.length + ".");
            return;
        }

        int[] awal = DatasetHelper.ambilAwalan(info.data, n);
        int[] arrSel = DatasetHelper.salinArray(awal);
        int[] arrShl = DatasetHelper.salinArray(awal);

        System.out.println("\n[1] Pengurutan Ascending (n=" + n + ")");
        DatasetHelper.tampilkanSebagian("Sebelum sorting ", awal, 15, 5);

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

        System.out.println("\n[2] Pencarian pada data terurut (contoh nilai tersedia: awal="
                + arrShl[0] + ", tengah=" + arrShl[n / 2] + ", akhir=" + arrShl[n - 1]
                + ", tidak ada=2030)");
        int target = bacaInt(scanner, "Masukkan target tahun terbit: ");

        Metrics.SearchResult rLin = LinearSearch.search(arrShl, target);
        Metrics.SearchResult rInt = InterpolationSearch.search(arrShl, target);

        tampilkanHasilCari("Linear Search", target, rLin);
        tampilkanHasilCari("Interpolation Search", target, rInt);

        if (rLin.foundIndex >= 0 && rInt.foundIndex >= 0 && rLin.foundIndex != rInt.foundIndex) {
            int freq = DatasetHelper.hitungKemunculan(arrShl, target);
            System.out.println("Catatan duplikasi: tahun " + target + " muncul " + freq
                    + " kali; Linear berhenti di indeks pertama (" + rLin.foundIndex
                    + "), sedangkan Interpolation mendarat di indeks " + rInt.foundIndex + ".");
        }
    }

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

    private static Integer bacaIntOpsional(Scanner scanner, String pesan) {
        while (true) {
            System.out.print(pesan);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String baris = scanner.nextLine().trim();
            if (baris.isEmpty()) {
                continue;
            }
            try {
                return Integer.parseInt(baris);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat. Coba lagi.");
            }
        }
    }

    private static int bacaInt(Scanner scanner, String pesan) {
        while (true) {
            System.out.print(pesan);
            String baris = scanner.nextLine().trim();
            try {
                return Integer.parseInt(baris);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat. Coba lagi.");
            }
        }
    }
}

// ============================================================================
// Sumber asli: src/DataGenerator.java
// ============================================================================

/**
 * Pembangkit data numerik acak sesuai Panduan Tugas Besar Algoritma dan Pemrograman.
 * Untuk Kelompok 20 (Kelas E), studi kasus ditetapkan ke kode 2 (Perpustakaan)
 * dengan atribut Tahun Terbit pada rentang 1990 sampai 2026 dan seed Random(42)
 * agar dataset bisa direproduksi identik di komputer mana pun.
 */
class DataGenerator {

    // Konstanta konfigurasi resmi Kelompok 20.
    public static final int STUDI_KASUS_DEFAULT = 2; // 2 = Perpustakaan
    public static final int JUMLAH_DATA_DEFAULT = 10000;
    public static final long SEED_DEFAULT = 42L;

    /**
     * Metadata deskriptif hasil pembangkitan agar informasi kasus tidak tersebar.
     */
    public static class DatasetInfo {
        public final int studiKasus;
        public final String namaKasus;
        public final String atribut;
        public final int nilaiMinimumBatas;
        public final int nilaiMaksimumBatas;
        public final int[] data;
        public final int minAktual;
        public final int maxAktual;

        public DatasetInfo(
                int studiKasus,
                String namaKasus,
                String atribut,
                int nilaiMinimumBatas,
                int nilaiMaksimumBatas,
                int[] data,
                int minAktual,
                int maxAktual) {
            this.studiKasus = studiKasus;
            this.namaKasus = namaKasus;
            this.atribut = atribut;
            this.nilaiMinimumBatas = nilaiMinimumBatas;
            this.nilaiMaksimumBatas = nilaiMaksimumBatas;
            this.data = data;
            this.minAktual = minAktual;
            this.maxAktual = maxAktual;
        }
    }

    /**
     * Menghasilkan dataset default Kelompok 20: 10.000 Tahun Terbit (1990-2026), seed 42.
     */
    public static DatasetInfo generateDefault() {
        return generate(STUDI_KASUS_DEFAULT, JUMLAH_DATA_DEFAULT, SEED_DEFAULT);
    }

    /**
     * Mengikuti struktur switch-case pada Panduan Tugas Besar halaman 3-4.
     * Disediakan parameter agar mudah dipakai ulang saat pengujian atau verifikasi.
     */
    public static DatasetInfo generate(int studiKasus, int jumlahData, long seed) {
        if (jumlahData <= 0) {
            throw new IllegalArgumentException("Jumlah data harus lebih dari 0.");
        }

        String namaKasus;
        String atribut;
        int nilaiMinimum;
        int nilaiMaksimum;

        switch (studiKasus) {
            case 1:
                namaKasus = "Manajemen Mahasiswa";
                atribut = "IPK x 100";
                nilaiMinimum = 0;
                nilaiMaksimum = 400;
                break;
            case 2:
                namaKasus = "Perpustakaan";
                atribut = "Tahun Terbit";
                nilaiMinimum = 1990;
                nilaiMaksimum = 2026;
                break;
            case 3:
                namaKasus = "Antrean Pasien";
                atribut = "Nomor Antrean";
                nilaiMinimum = 1;
                nilaiMaksimum = 10000;
                break;
            case 4:
                namaKasus = "Tiket Transportasi";
                atribut = "Harga Tiket";
                nilaiMinimum = 50000;
                nilaiMaksimum = 2000000;
                break;
            case 5:
                namaKasus = "Reservasi Hotel";
                atribut = "Total Harga";
                nilaiMinimum = 200000;
                nilaiMaksimum = 5000000;
                break;
            case 6:
                namaKasus = "Toko Online";
                atribut = "Harga Produk";
                nilaiMinimum = 5000;
                nilaiMaksimum = 20000000;
                break;
            default:
                throw new IllegalArgumentException("Studi kasus tidak valid: " + studiKasus);
        }

        Random rand = new Random(seed);
        int[] data = new int[jumlahData];

        // Pembangkitan angka bulat dalam rentang inklusif [nilaiMinimum, nilaiMaksimum].
        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }

        // Hitung min dan max aktual untuk validasi cepat bahwa rentang sesuai panduan.
        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) {
                min = data[i];
            }
            if (data[i] > max) {
                max = data[i];
            }
        }

        return new DatasetInfo(
                studiKasus, namaKasus, atribut, nilaiMinimum, nilaiMaksimum, data, min, max);
    }

    /**
     * Menampilkan ringkasan pembangkitan data sesuai format pemeriksaan Panduan halaman 4.
     */
    public static void cetakRingkasan(DatasetInfo info) {
        System.out.println("STUDI KASUS: " + info.namaKasus);
        System.out.println("Atribut: " + info.atribut);
        System.out.println("Rentang aturan: " + info.nilaiMinimumBatas + " - " + info.nilaiMaksimumBatas);
        System.out.println("Jumlah data: " + info.data.length);
        System.out.println("Seed Random: " + SEED_DEFAULT);

        int tampil = Math.min(20, info.data.length);
        System.out.println("\n" + tampil + " data pertama:");
        for (int i = 0; i < tampil; i++) {
            System.out.print(info.data[i] + (i + 1 < tampil ? " " : ""));
        }
        System.out.println();

        int jumlahUnik = DatasetHelper.hitungJumlahNilaiUnik(info.data);
        double rataDuplikat = (double) info.data.length / jumlahUnik;
        System.out.println("\nNilai minimum: " + info.minAktual);
        System.out.println("Nilai maksimum: " + info.maxAktual);
        System.out.println("Jumlah nilai unik: " + jumlahUnik
                + " (rata-rata " + String.format("%.1f", rataDuplikat) + " data per tahun)");
    }

    /**
     * Menyimpan dataset utama ke CSV agar dapat diperiksa atau dibuatkan histogram di Python/Colab.
     */
    public static void simpanKeCsv(DatasetInfo info, Path pathFile) throws IOException {
        if (pathFile.getParent() != null) {
            Files.createDirectories(pathFile.getParent());
        }
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(pathFile))) {
            out.println("index,tahun_terbit");
            for (int i = 0; i < info.data.length; i++) {
                out.println(i + "," + info.data[i]);
            }
        }
    }

    /**
     * Entry point mandiri sehingga DataGenerator.java bisa dijalankan terpisah sesuai Panduan.
     * Tambahkan argumen --export untuk ikut menulis file data/tahun_terbit_10000.csv.
     */
    public static void main(String[] args) throws IOException {
        DatasetInfo info = generateDefault();
        cetakRingkasan(info);

        boolean exportCsv = false;
        for (String arg : args) {
            if ("--export".equalsIgnoreCase(arg)) {
                exportCsv = true;
            }
        }
        if (exportCsv) {
            Path target = Paths.get("data", "tahun_terbit_10000.csv");
            simpanKeCsv(info, target);
            System.out.println("\nDataset disimpan ke: " + target);
        }
    }
}

// ============================================================================
// Sumber asli: src/DatasetHelper.java
// ============================================================================

/**
 * Kumpulan fungsi bantu untuk pengolahan array satu dimensi, validasi hasil,
 * serta pencetakan sebagian elemen tanpa memakai fungsi sorting/searching bawaan Java.
 */
class DatasetHelper {

    /**
     * Mengambil awalan array utama sepanjang n elemen (misalnya 100, 1.000, 5.000, 10.000),
     * sesuai petunjuk pembagian data pada Panduan Tugas Besar halaman 4.
     */
    public static int[] ambilAwalan(int[] sumber, int panjang) {
        if (panjang < 0 || panjang > sumber.length) {
            throw new IllegalArgumentException(
                    "Panjang subset (" + panjang + ") di luar batas array (" + sumber.length + ").");
        }
        int[] hasil = new int[panjang];
        for (int i = 0; i < panjang; i++) {
            hasil[i] = sumber[i];
        }
        return hasil;
    }

    /**
     * Membuat salinan baru agar array awal tidak berubah antar pengulangan eksperimen.
     */
    public static int[] salinArray(int[] sumber) {
        int[] salinan = new int[sumber.length];
        for (int i = 0; i < sumber.length; i++) {
            salinan[i] = sumber[i];
        }
        return salinan;
    }

    /**
     * Membalik array yang sudah terurut ascending untuk menghasilkan kondisi Descending.
     */
    public static int[] balikArray(int[] sumber) {
        int[] hasil = new int[sumber.length];
        for (int i = 0; i < sumber.length; i++) {
            hasil[i] = sumber[sumber.length - 1 - i];
        }
        return hasil;
    }

    /**
     * Memeriksa secara manual apakah array sudah terurut menaik (ascending).
     */
    public static boolean isSortedAscending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Memeriksa secara manual apakah array sudah terurut menurun (descending).
     */
    public static boolean isSortedDescending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Memastikan dua array memiliki elemen dan frekuensi kemunculan yang persis sama.
     * Dipakai untuk memvalidasi bahwa proses sorting tidak menghilangkan atau mengubah data.
     */
    public static boolean memilikiIsiIdentik(int[] awal, int[] akhir) {
        if (awal.length != akhir.length) {
            return false;
        }
        Map<Integer, Integer> frekuensi = new HashMap<>();
        for (int nilai : awal) {
            frekuensi.put(nilai, frekuensi.getOrDefault(nilai, 0) + 1);
        }
        for (int nilai : akhir) {
            Integer sisa = frekuensi.get(nilai);
            if (sisa == null || sisa == 0) {
                return false;
            }
            if (sisa == 1) {
                frekuensi.remove(nilai);
            } else {
                frekuensi.put(nilai, sisa - 1);
            }
        }
        return frekuensi.isEmpty();
    }

    /**
     * Membandingkan kesamaan urutan dan nilai setiap indeks dari dua array.
     */
    public static boolean samaPersis(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Menghitung jumlah nilai unik pada dataset (untuk Tahun Terbit 1990-2026 maksimal 37 nilai).
     */
    public static int hitungJumlahNilaiUnik(int[] arr) {
        Map<Integer, Integer> peta = new HashMap<>();
        for (int nilai : arr) {
            peta.put(nilai, peta.getOrDefault(nilai, 0) + 1);
        }
        return peta.size();
    }

    /**
     * Menghitung frekuensi kemunculan setiap tahun pada rentang inklusif [tahunMin, tahunMax].
     * Indeks 0 mewakili tahunMin, indeks terakhir mewakili tahunMax.
     */
    public static int[] hitungFrekuensiRentang(int[] arr, int tahunMin, int tahunMax) {
        int[] hitung = new int[tahunMax - tahunMin + 1];
        for (int nilai : arr) {
            if (nilai >= tahunMin && nilai <= tahunMax) {
                hitung[nilai - tahunMin]++;
            }
        }
        return hitung;
    }

    /**
     * Mencari indeks pertama kemunculan target untuk keperluan diagnostik duplikasi
     * (dipanggil di luar pengukuran waktu benchmark).
     */
    public static int indeksKemunculanPertama(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Menghitung berapa kali nilai target muncul di dalam array (diagnostik duplikasi).
     */
    public static int hitungKemunculan(int[] arr, int target) {
        int jumlah = 0;
        for (int nilai : arr) {
            if (nilai == target) {
                jumlah++;
            }
        }
        return jumlah;
    }

    /**
     * Mencari nilai minimum pada array non-kosong.
     */
    public static int cariMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    /**
     * Mencari nilai maksimum pada array non-kosong.
     */
    public static int cariMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    /**
     * Format array menjadi string ringkas untuk keperluan trace demo berukuran kecil.
     */
    public static String arrayKeString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i + 1 < arr.length) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Menampilkan isi array secara penuh jika pendek, atau sebagian awal & akhir jika panjang.
     */
    public static void tampilkanSebagian(String label, int[] arr, int jumlahAwal, int jumlahAkhir) {
        System.out.print(label + " (n=" + arr.length + "): ");
        if (arr.length <= jumlahAwal + jumlahAkhir) {
            System.out.println(arrayKeString(arr));
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < jumlahAwal; i++) {
            sb.append(arr[i]).append(", ");
        }
        sb.append("... , ");
        for (int i = arr.length - jumlahAkhir; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i + 1 < arr.length) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
}

// ============================================================================
// Sumber asli: src/Metrics.java
// ============================================================================

/**
 * Wadah struktur hasil eksekusi dan statistik pengukuran kinerja.
 * Dipisah ke kelas tersendiri agar tanda tangan method di keempat algoritma konsisten.
 */
class Metrics {

    /**
     * Hasil satu kali eksekusi algoritma sorting.
     */
    public static class SortResult {
        public final long comparisons;
        public final long secondaryOps; // swap (Selection Sort) atau shift (Shell Sort)
        public final String secondaryLabel;
        public final long executionTimeNs;

        public SortResult(long comparisons, long secondaryOps, String secondaryLabel, long executionTimeNs) {
            this.comparisons = comparisons;
            this.secondaryOps = secondaryOps;
            this.secondaryLabel = secondaryLabel;
            this.executionTimeNs = executionTimeNs;
        }
    }

    /**
     * Hasil satu kali eksekusi algoritma searching.
     */
    public static class SearchResult {
        public final int foundIndex; // -1 bila target tidak ditemukan
        public final long comparisons; // setiap pemeriksaan elemen array terhadap target
        public final int probes; // khusus Interpolation: jumlah lompatan rumus posisi
        public final long executionTimeNs;

        public SearchResult(int foundIndex, long comparisons, int probes, long executionTimeNs) {
            this.foundIndex = foundIndex;
            this.comparisons = comparisons;
            this.probes = probes;
            this.executionTimeNs = executionTimeNs;
        }
    }

    /**
     * Ringkasan statistik dari sekumpulan sampel waktu eksekusi (nanodetik).
     */
    public static class TimingStats {
        public final double average;
        public final double min;
        public final double max;
        public final double stdDev;

        public TimingStats(double average, double min, double max, double stdDev) {
            this.average = average;
            this.min = min;
            this.max = max;
            this.stdDev = stdDev;
        }

        public static TimingStats dariSampel(double[] samples) {
            if (samples == null || samples.length == 0) {
                throw new IllegalArgumentException("Sampel waktu tidak boleh kosong.");
            }
            double sum = 0.0;
            double min = samples[0];
            double max = samples[0];
            for (double v : samples) {
                sum += v;
                if (v < min) {
                    min = v;
                }
                if (v > max) {
                    max = v;
                }
            }
            double avg = sum / samples.length;

            // Simpangan baku populasi untuk melihat seberapa stabil pengukuran antar run.
            double sumSq = 0.0;
            for (double v : samples) {
                double diff = v - avg;
                sumSq += diff * diff;
            }
            double std = Math.sqrt(sumSq / samples.length);
            return new TimingStats(avg, min, max, std);
        }
    }
}

// ============================================================================
// Sumber asli: src/SelectionSort.java
// ============================================================================

/**
 * Implementasi manual algoritma Selection Sort pada array satu dimensi int[].
 * Mengacu pada Modul 1 (hal. 10-13) dan slide kuliah W4 (hal. 20-30).
 *
 * Karakteristik utama:
 * - Kompleksitas waktu: O(n^2) untuk best, average, maupun worst case.
 * - Jumlah perbandingan elemen selalu eksak: n * (n - 1) / 2.
 * - Kompleksitas ruang tambahan: O(1) (in-place), tidak stabil.
 * - Pertukaran (swap) paling banyak n - 1 kali; pengecekan minIdx != i menghindari swap kosong.
 */
class SelectionSort {

    /**
     * Mengurutkan array secara ascending dan menghitung perbandingan, swap, serta waktu (ns).
     */
    public static Metrics.SortResult sortAscending(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long swaps = 0;

        long startTime = System.nanoTime();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            // Cari indeks elemen terkecil di bagian array yang belum terurut [i+1 .. n-1].
            for (int j = i + 1; j < n; j++) {
                comparisons++; // dihitung setiap perbandingan dua elemen, tukar maupun tidak
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Tukar hanya jika ditemukan elemen lebih kecil (selaras langkah slide W4 hal. 28).
            if (minIdx != i) {
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
                swaps++;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SortResult(comparisons, swaps, "swap", endTime - startTime);
    }

    /**
     * Mengurutkan array secara descending (dipakai untuk demo maupun menyiapkan data uji terbalik).
     */
    public static Metrics.SortResult sortDescending(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long swaps = 0;

        long startTime = System.nanoTime();
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }
            if (maxIdx != i) {
                int temp = arr[i];
                arr[i] = arr[maxIdx];
                arr[maxIdx] = temp;
                swaps++;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SortResult(comparisons, swaps, "swap", endTime - startTime);
    }

    /**
     * Versi trace per pass untuk demo array kecil agar proses seleksi dan swap terlihat jelas.
     * Jangan dipakai untuk benchmark karena mengandung pencetakan ke layar.
     */
    public static Metrics.SortResult sortAscendingWithTrace(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long swaps = 0;

        System.out.println("Data awal   : " + DatasetHelper.arrayKeString(arr));
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            String aksi;
            if (minIdx != i) {
                int sebelumI = arr[i];
                int sebelumMin = arr[minIdx];
                int temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
                swaps++;
                aksi = "tukar idx " + i + " (" + sebelumI + ") <-> idx " + minIdx + " (" + sebelumMin + ")";
            } else {
                aksi = "tidak ada tukar (min sudah di idx " + i + ")";
            }
            System.out.println("Pass " + (i + 1) + "      : " + DatasetHelper.arrayKeString(arr) + " | " + aksi);
        }
        System.out.println("Hasil akhir : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Total perbandingan = " + comparisons + ", total swap = " + swaps);
        return new Metrics.SortResult(comparisons, swaps, "swap", 0L);
    }
}

// ============================================================================
// Sumber asli: src/ShellSort.java
// ============================================================================

/**
 * Implementasi manual algoritma Shell Sort pada array satu dimensi int[].
 * Mengacu pada Modul 2 (hal. 9-13) dan slide kuliah W5 (hal. 12-23)
 * dengan urutan jarak (gap sequence) standar Shell: n/2, n/4, ..., 1.
 *
 * Catatan penghitung perbandingan:
 * Kondisi while ditulis eksplisit agar perbandingan elemen yang bernilai false
 * (misalnya pada data sudah ascending) tetap dihitung secara akurat.
 */
class ShellSort {

    /**
     * Mengurutkan array secara ascending dan menghitung perbandingan, pergeseran (shift), serta waktu (ns).
     */
    public static Metrics.SortResult sortAscending(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long shifts = 0;

        long startTime = System.nanoTime();
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                // Gapped insertion sort: pisahkan pengecekan batas indeks dan nilai elemen
                // supaya perbandingan gagal tetap terhitung satu kali.
                while (j >= gap) {
                    comparisons++;
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        shifts++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SortResult(comparisons, shifts, "shift", endTime - startTime);
    }

    /**
     * Mengurutkan array secara descending dengan urutan gap yang sama (n/2, n/4, ..., 1).
     */
    public static Metrics.SortResult sortDescending(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long shifts = 0;

        long startTime = System.nanoTime();
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                while (j >= gap) {
                    comparisons++;
                    if (arr[j - gap] < temp) {
                        arr[j] = arr[j - gap];
                        shifts++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SortResult(comparisons, shifts, "shift", endTime - startTime);
    }

    /**
     * Versi trace per tahap gap untuk demo array kecil pada presentasi atau Colab.
     */
    public static Metrics.SortResult sortAscendingWithTrace(int[] arr) {
        int n = arr.length;
        long comparisons = 0;
        long shifts = 0;

        System.out.println("Data awal   : " + DatasetHelper.arrayKeString(arr));
        for (int gap = n / 2; gap > 0; gap /= 2) {
            long cmpGap = 0;
            long shiftGap = 0;
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap) {
                    comparisons++;
                    cmpGap++;
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        shifts++;
                        shiftGap++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
            }
            System.out.println("Gap = " + gap + "     : " + DatasetHelper.arrayKeString(arr)
                    + " | cmp tahap = " + cmpGap + ", shift tahap = " + shiftGap);
        }
        System.out.println("Hasil akhir : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Total perbandingan = " + comparisons + ", total shift = " + shifts);
        return new Metrics.SortResult(comparisons, shifts, "shift", 0L);
    }
}

// ============================================================================
// Sumber asli: src/LinearSearch.java
// ============================================================================

/**
 * Implementasi manual algoritma Linear Search pada array satu dimensi int[].
 * Mengacu pada Modul 4 halaman 4-7.
 *
 * Karakteristik utama:
 * - Tidak memerlukan data terurut; tetap memindai dari indeks 0 ke kanan.
 * - Kompleksitas waktu: best O(1), average O(n), worst O(n).
 * - Kompleksitas ruang tambahan: O(1).
 * - Pada data dengan nilai duplikat, selalu berhenti di kemunculan paling awal (indeks terkecil).
 */
class LinearSearch {

    /**
     * Mencari nilai target secara berurutan dari indeks 0 sampai n - 1.
     */
    public static Metrics.SearchResult search(int[] arr, int target) {
        long comparisons = 0;
        int foundIndex = -1;

        long startTime = System.nanoTime();
        for (int i = 0; i < arr.length; i++) {
            comparisons++; // setiap pengecekan arr[i] terhadap target dihitung satu perbandingan
            if (arr[i] == target) {
                foundIndex = i;
                break;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SearchResult(foundIndex, comparisons, 0, endTime - startTime);
    }

    /**
     * Versi trace langkah demi langkah untuk demo array kecil.
     */
    public static Metrics.SearchResult searchWithTrace(int[] arr, int target) {
        long comparisons = 0;
        int foundIndex = -1;

        System.out.println("Array  : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Target : " + target);
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            boolean cocok = (arr[i] == target);
            System.out.println("  Cek idx " + i + " -> arr[" + i + "] = " + arr[i]
                    + (cocok ? " == " + target + " (COCOK)" : " != " + target));
            if (cocok) {
                foundIndex = i;
                break;
            }
        }
        if (foundIndex >= 0) {
            System.out.println("Hasil  : ditemukan di indeks " + foundIndex
                    + " (total perbandingan = " + comparisons + ")");
        } else {
            System.out.println("Hasil  : tidak ditemukan (total perbandingan = " + comparisons + ")");
        }
        return new Metrics.SearchResult(foundIndex, comparisons, 0, 0L);
    }
}

// ============================================================================
// Sumber asli: src/InterpolationSearch.java
// ============================================================================

/**
 * Implementasi manual algoritma Interpolation Search pada array int[] terurut ascending.
 * Mengacu pada Modul 4 halaman 13-16:
 *   pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
 *
 * Penyesuaian penting untuk keamanan dataset Tahun Terbit (1990-2026):
 * 1. Casting (long) saat perkalian mencegah integer overflow pada rentang nilai besar.
 * 2. Guard arr[low] == arr[high] mencegah ArithmeticException (pembagian nol)
 *    karena hanya terdapat 37 tahun unik di dalam 10.000 data.
 * 3. Pengecekan batas target < arr[low] dan target > arr[high] diletakkan di dalam
 *    blok loop agar perbandingan batas tetap terhitung jujur dan tidak dilaporkan 0.
 * 4. Field probes dicatat terpisah sebagai jumlah lompatan rumus interpolasi.
 */
class InterpolationSearch {

    /**
     * Mencari nilai target pada array yang sudah terurut ascending.
     */
    public static Metrics.SearchResult search(int[] arr, int target) {
        long comparisons = 0;
        int probes = 0;
        int foundIndex = -1;

        long startTime = System.nanoTime();
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            // Cek batas bawah dan atas array terhadap target.
            comparisons++;
            if (target < arr[low]) {
                break;
            }
            comparisons++;
            if (target > arr[high]) {
                break;
            }

            // Jika seluruh rentang [low..high] bernilai sama, hindari pembagian nol.
            if (arr[low] == arr[high]) {
                comparisons++;
                if (arr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            // Rumus interpolasi dengan casting long agar perkalian tidak overflow.
            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                break;
            }

            probes++;
            comparisons++;
            if (arr[pos] == target) {
                foundIndex = pos;
                break;
            } else if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SearchResult(foundIndex, comparisons, probes, endTime - startTime);
    }

    /**
     * Versi trace per probe untuk demo array kecil pada presentasi atau Google Colab.
     */
    public static Metrics.SearchResult searchWithTrace(int[] arr, int target) {
        long comparisons = 0;
        int probes = 0;
        int foundIndex = -1;

        System.out.println("Array (terurut) : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Target          : " + target);

        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            comparisons++;
            if (target < arr[low]) {
                System.out.println("  Batas: target " + target + " < arr[" + low + "] (" + arr[low] + ") -> berhenti.");
                break;
            }
            comparisons++;
            if (target > arr[high]) {
                System.out.println("  Batas: target " + target + " > arr[" + high + "] (" + arr[high] + ") -> berhenti.");
                break;
            }

            if (arr[low] == arr[high]) {
                comparisons++;
                System.out.println("  Rentang datar [" + low + ".." + high + "] bernilai " + arr[low]
                        + " (guard anti bagi-nol aktif).");
                if (arr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                System.out.println("  Posisi probe di luar rentang -> berhenti.");
                break;
            }

            probes++;
            comparisons++;
            System.out.println("  Probe #" + probes + ": low=" + low + " (" + arr[low] + "), high=" + high
                    + " (" + arr[high] + ") -> pos=" + pos + " (arr[pos]=" + arr[pos] + ")");

            if (arr[pos] == target) {
                foundIndex = pos;
                System.out.println("    -> COCOK di indeks " + pos);
                break;
            } else if (arr[pos] < target) {
                System.out.println("    -> " + arr[pos] + " < " + target + ", geser low ke " + (pos + 1));
                low = pos + 1;
            } else {
                System.out.println("    -> " + arr[pos] + " > " + target + ", geser high ke " + (pos - 1));
                high = pos - 1;
            }
        }

        if (foundIndex >= 0) {
            System.out.println("Hasil  : ditemukan di indeks " + foundIndex
                    + " (probe = " + probes + ", total perbandingan = " + comparisons + ")");
        } else {
            System.out.println("Hasil  : tidak ditemukan (probe = " + probes
                    + ", total perbandingan = " + comparisons + ")");
        }
        return new Metrics.SearchResult(foundIndex, comparisons, probes, 0L);
    }
}

// ============================================================================
// Sumber asli: src/BenchmarkRunner.java
// ============================================================================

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
class BenchmarkRunner {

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
    private static PrintWriter bukaWriterAman(Path path) {
        try {
            return new PrintWriter(Files.newBufferedWriter(path));
        } catch (IOException | SecurityException e) {
            return new PrintWriter(new java.io.OutputStream() {
                @Override
                public void write(int b) {
                    // Buang output CSV bila direktori tidak boleh ditulis di sandbox online.
                }
            });
        }
    }

    public static void jalankanSemua(DataGenerator.DatasetInfo info) {
        Path dirData = Paths.get("data");
        Path dirResults = Paths.get("results");
        boolean bisaTulisFile = true;
        try {
            Files.createDirectories(dirData);
            Files.createDirectories(dirResults);
            // 1. Simpan dataset mentah dan statistik distribusi Tahun Terbit (1990-2026).
            DataGenerator.simpanKeCsv(info, dirData.resolve("tahun_terbit_10000.csv"));
            eksporDistribusiDanStatistik(info, dirResults);
        } catch (IOException | SecurityException e) {
            bisaTulisFile = false;
            System.out.println("[Info] Izin tulis CSV terbatas di sandbox ini; seluruh tabel tetap ditampilkan di layar.");
        }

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
        if (bisaTulisFile) {
            System.out.println("File CSV tersimpan di folder: data/ dan results/");
        }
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

    private static boolean jalankanEksperimenSorting(int[] dataUtama, Path dirResults) {
        String[] daftarAlgoritma = {"Selection Sort", "Shell Sort"};
        String[] daftarKondisi = {"Random", "Ascending", "Descending"};
        boolean semuaValid = true;

        System.out.println("\n=== EKSPERIMEN SORTING (2 x 4 x 3 = 24 Skenario, "
                + PENGULANGAN_SORTING + " Pengulangan) ===");
        System.out.printf("%-15s %7s %-11s %14s %14s %12s %7s%n",
                "Algoritma", "Ukuran", "Kondisi", "Rata-rata(ns)", "Perbandingan", "Swap/Shift", "Valid");
        System.out.println("---------------------------------------------------------------------------------------");

        try (PrintWriter runsOut = bukaWriterAman(dirResults.resolve("sorting_runs.csv"));
             PrintWriter sumOut = bukaWriterAman(dirResults.resolve("sorting_summary.csv"))) {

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

    private static boolean jalankanEksperimenSearching(int[] dataUtama, Path dirResults) {
        String[] daftarAlgoritma = {"Linear Search", "Interpolation Search"};
        String[] posisiLabels = {"Awal", "Tengah", "Akhir", "Tidak ditemukan"};
        boolean semuaValid = true;

        System.out.println("\n=== EKSPERIMEN SEARCHING (2 x 4 x 4 = 32 Skenario, "
                + PENGULANGAN_SEARCHING + " Run x " + BATCH_SEARCHING + " Batch) ===");
        System.out.printf("%-21s %6s %-16s %6s %7s %13s %12s %6s%n",
                "Algoritma", "Ukuran", "Posisi Target", "Target", "Indeks", "Rata-rata(ns)", "Perbandingan", "Probe");
        System.out.println("------------------------------------------------------------------------------------------------");

        try (PrintWriter runsOut = bukaWriterAman(dirResults.resolve("searching_runs.csv"));
             PrintWriter sumOut = bukaWriterAman(dirResults.resolve("searching_summary.csv"))) {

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
    private static void jalankanUjiTambahanLinear(int[] dataUtama, Path dirResults) {
        try (PrintWriter out = bukaWriterAman(dirResults.resolve("linear_random_vs_sorted.csv"))) {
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
