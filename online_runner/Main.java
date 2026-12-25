/*
 * VERSI GABUNGAN SATU FILE (ONLINE RUNNER) - TUGAS BESAR ALGORITMA & PEMROGRAMAN
 * Kelompok 20 - Kelas E (Program Studi Informatika, Universitas Muhammadiyah Malang)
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
 * Repositori GitHub lengkap (kode modular 9 file, CSV, grafik, laporan):
 *   https://github.com/alkusuma05/tb-alpro-kel20-perpustakaan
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

            Integer pilihanBox = bacaIntOpsional(scanner, "Pilih menu (0-5): "); // baca pilihan menu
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
     * Versi aman pembaca menu: mengembalikan null jika aliran STDIN sudah habis (EOF),
     * sehingga sandbox tanpa input interaktif bisa langsung menjalankan demo otomatis.
     */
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

// ============================================================================
// Sumber asli: src/DataGenerator.java
// ============================================================================

/**
 * Pembangkit data numerik acak sesuai Panduan Tugas Besar halaman 3-4.
 * Untuk Kelompok 20 (Kelas E), studi kasus ditetapkan ke kode 2 (Perpustakaan)
 * dengan atribut Tahun Terbit rentang 1990 sampai 2026 serta seed Random(42)
 * supaya seluruh 10.000 data dapat direproduksi identik di perangkat mana pun.
 */
class DataGenerator {

    // Konstanta konfigurasi resmi Kelompok 20.
    public static final int STUDI_KASUS_DEFAULT = 2;    // 2 = Perpustakaan
    public static final int JUMLAH_DATA_DEFAULT = 10000; // jumlah elemen dataset utama
    public static final long SEED_DEFAULT = 42L;         // seed tetap agar hasil konsisten

    /**
     * Wadah metadata dan isi array dataset agar informasi studi kasus mudah dibawa bersama.
     */
    public static class DatasetInfo {
        public final int studiKasus;         // kode studi kasus (1-6)
        public final String namaKasus;       // nama studi kasus (Perpustakaan)
        public final String atribut;         // nama atribut numerik (Tahun Terbit)
        public final int nilaiMinimumBatas;  // batas bawah rentang aturan (1990)
        public final int nilaiMaksimumBatas; // batas atas rentang aturan (2026)
        public final int[] data;             // array satu dimensi hasil pembangkitan
        public final int minAktual;          // nilai terkecil yang benar-benar muncul
        public final int maxAktual;          // nilai terbesar yang benar-benar muncul

        /**
         * Menyimpan seluruh informasi dataset ke objek tak berubah (immutable).
         */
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
     * Menerima parameter agar tetap fleksibel untuk pengujian maupun verifikasi.
     */
    public static DatasetInfo generate(int studiKasus, int jumlahData, long seed) {
        // Pastikan ukuran dataset positif sebelum mengalokasikan array.
        if (jumlahData <= 0) {
            throw new IllegalArgumentException("Jumlah data harus lebih dari 0.");
        }

        String namaKasus;  // label studi kasus sesuai kode
        String atribut;    // label atribut numerik sesuai kode
        int nilaiMinimum;  // batas minimum inklusif
        int nilaiMaksimum; // batas maksimum inklusif

        // Tentukan rentang nilai berdasarkan kode studi kasus (1-6).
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

        Random rand = new Random(seed);  // generator pseudo-acak berseed tetap
        int[] data = new int[jumlahData]; // alokasi array satu dimensi int[]

        // Isi seluruh elemen dengan angka acak inklusif [nilaiMinimum, nilaiMaksimum].
        // Rumus +1 memastikan batas maksimum (tahun 2026) juga dapat terpilih.
        for (int i = 0; i < jumlahData; i++) {
            data[i] = nilaiMinimum + rand.nextInt(nilaiMaksimum - nilaiMinimum + 1);
        }

        // Cari nilai minimum dan maksimum aktual untuk validasi bahwa data sesuai rentang.
        int min = data[0];
        int max = data[0];
        for (int i = 1; i < jumlahData; i++) {
            if (data[i] < min) {
                min = data[i]; // perbarui minimum jika ditemukan lebih kecil
            }
            if (data[i] > max) {
                max = data[i]; // perbarui maksimum jika ditemukan lebih besar
            }
        }

        return new DatasetInfo(
                studiKasus, namaKasus, atribut, nilaiMinimum, nilaiMaksimum, data, min, max);
    }

    /**
     * Mencetak ringkasan pembangkitan data sesuai langkah pemeriksaan Panduan halaman 4.
     */
    public static void cetakRingkasan(DatasetInfo info) {
        System.out.println("STUDI KASUS: " + info.namaKasus);
        System.out.println("Atribut: " + info.atribut);
        System.out.println("Rentang aturan: " + info.nilaiMinimumBatas + " - " + info.nilaiMaksimumBatas);
        System.out.println("Jumlah data: " + info.data.length);
        System.out.println("Seed Random: " + SEED_DEFAULT);

        // Cetak 20 elemen pertama sebagai sampel inspeksi visual.
        int tampil = Math.min(20, info.data.length);
        System.out.println("\n" + tampil + " data pertama:");
        for (int i = 0; i < tampil; i++) {
            System.out.print(info.data[i] + (i + 1 < tampil ? " " : ""));
        }
        System.out.println();

        // Hitung banyak tahun unik serta rata-rata duplikasi per tahun.
        int jumlahUnik = DatasetHelper.hitungJumlahNilaiUnik(info.data);
        double rataDuplikat = (double) info.data.length / jumlahUnik;
        System.out.println("\nNilai minimum: " + info.minAktual);
        System.out.println("Nilai maksimum: " + info.maxAktual);
        System.out.println("Jumlah nilai unik: " + jumlahUnik
                + " (rata-rata " + String.format("%.1f", rataDuplikat) + " data per tahun)");
    }

    /**
     * Menyimpan seluruh dataset ke file CSV agar mudah dicek ulang atau dibuatkan grafik.
     */
    public static void simpanKeCsv(DatasetInfo info, Path pathFile) throws IOException {
        // Buat folder tujuan bila belum ada.
        if (pathFile.getParent() != null) {
            Files.createDirectories(pathFile.getParent());
        }
        // Gunakan try-with-resources agar file selalu tertutup otomatis setelah ditulis.
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(pathFile))) {
            out.println("index,tahun_terbit"); // tulis baris judul kolom (header CSV)
            for (int i = 0; i < info.data.length; i++) {
                out.println(i + "," + info.data[i]); // tulis pasangan indeks dan tahun terbit
            }
        }
    }

    /**
     * Entry point mandiri agar DataGenerator.java bisa dijalankan terpisah sesuai Panduan.
     * Tambahkan argumen --export untuk ikut menulis file data/tahun_terbit_10000.csv.
     */
    public static void main(String[] args) throws IOException {
        DatasetInfo info = generateDefault(); // bangkitkan 10.000 data Tahun Terbit
        cetakRingkasan(info);                 // cetak ringkasan ke layar

        // Periksa apakah pengguna menyertakan flag --export.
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
 * Kumpulan fungsi bantu untuk memotong subset, menyalin/membalik array, memvalidasi
 * hasil sorting, serta menghitung statistik distribusi tanpa fungsi sort/search bawaan Java.
 */
class DatasetHelper {

    /**
     * Mengambil awalan array utama sepanjang jumlah elemen tertentu (100, 1.000, 5.000, 10.000)
     * sesuai petunjuk pembagian data pada Panduan Tugas Besar halaman 4.
     */
    public static int[] ambilAwalan(int[] sumber, int panjang) {
        // Cegah panjang negatif atau melebihi kapasitas array sumber.
        if (panjang < 0 || panjang > sumber.length) {
            throw new IllegalArgumentException(
                    "Panjang subset (" + panjang + ") di luar batas array (" + sumber.length + ").");
        }
        int[] hasil = new int[panjang]; // alokasi array subset baru
        for (int i = 0; i < panjang; i++) {
            hasil[i] = sumber[i]; // salin elemen dari indeks 0 hingga panjang - 1
        }
        return hasil;
    }

    /**
     * Membuat salinan identik dari array agar array sumber tidak termodifikasi
     * saat pengujian diulang berkali-kali.
     */
    public static int[] salinArray(int[] sumber) {
        int[] salinan = new int[sumber.length]; // alokasi array baru seukuran sumber
        for (int i = 0; i < sumber.length; i++) {
            salinan[i] = sumber[i]; // salin tiap elemen satu per satu
        }
        return salinan;
    }

    /**
     * Membalik urutan array (biasanya dipakai pada array ascending untuk membuat
     * kondisi input Descending pada pengujian sorting).
     */
    public static int[] balikArray(int[] sumber) {
        int[] hasil = new int[sumber.length]; // alokasi array hasil pembalikan
        for (int i = 0; i < sumber.length; i++) {
            hasil[i] = sumber[sumber.length - 1 - i]; // ambil dari belakang ke depan
        }
        return hasil;
    }

    /**
     * Memeriksa apakah setiap elemen selalu lebih besar atau sama dengan elemen sebelumnya.
     */
    public static boolean isSortedAscending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) { // ditemukan pelanggaran urutan menaik
                return false;
            }
        }
        return true; // seluruh pasangan bersebelahan sudah terurut ascending
    }

    /**
     * Memeriksa apakah setiap elemen selalu lebih kecil atau sama dengan elemen sebelumnya.
     */
    public static boolean isSortedDescending(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) { // ditemukan pelanggaran urutan menurun
                return false;
            }
        }
        return true; // seluruh pasangan sudah terurut descending
    }

    /**
     * Memastikan dua array berisi elemen dan jumlah kemunculan (multiset) yang persis sama.
     * Dipakai untuk membuktikan algoritma sorting tidak menghilangkan atau mengubah data.
     */
    public static boolean memilikiIsiIdentik(int[] awal, int[] akhir) {
        // Jika panjangnya berbeda, isinya pasti tidak identik.
        if (awal.length != akhir.length) {
            return false;
        }
        Map<Integer, Integer> frekuensi = new HashMap<>(); // tabel hitung frekuensi nilai awal
        for (int nilai : awal) {
            frekuensi.put(nilai, frekuensi.getOrDefault(nilai, 0) + 1); // tambah 1 hitungan
        }
        // Kurangi hitungan berdasarkan setiap nilai pada array akhir.
        for (int nilai : akhir) {
            Integer sisa = frekuensi.get(nilai);
            if (sisa == null || sisa == 0) {
                return false; // ada nilai asing atau jumlahnya berlebih
            }
            if (sisa == 1) {
                frekuensi.remove(nilai); // hapus kunci bila hitungannya sudah nol
            } else {
                frekuensi.put(nilai, sisa - 1); // kurangi sisa kemunculan sebanyak 1
            }
        }
        return frekuensi.isEmpty(); // identik bila seluruh hitungan tepat habis
    }

    /**
     * Membandingkan kesamaan nilai pada setiap indeks dari dua array (cek konsistensi
     * hasil antara Selection Sort dan Shell Sort).
     */
    public static boolean samaPersis(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) { // perbedaan ditemukan pada indeks i
                return false;
            }
        }
        return true;
    }

    /**
     * Menghitung berapa banyak nilai tahun yang berbeda di dalam array.
     */
    public static int hitungJumlahNilaiUnik(int[] arr) {
        Map<Integer, Integer> peta = new HashMap<>(); // gunakan kunci HashMap sebagai himpunan unik
        for (int nilai : arr) {
            peta.put(nilai, peta.getOrDefault(nilai, 0) + 1);
        }
        return peta.size(); // jumlah kunci berbeda adalah jumlah nilai unik
    }

    /**
     * Menghitung frekuensi tiap tahun pada rentang inklusif [tahunMin, tahunMax].
     * Indeks 0 mewakili tahunMin dan indeks terakhir mewakili tahunMax.
     */
    public static int[] hitungFrekuensiRentang(int[] arr, int tahunMin, int tahunMax) {
        int[] hitung = new int[tahunMax - tahunMin + 1]; // 37 slot untuk rentang 1990-2026
        for (int nilai : arr) {
            if (nilai >= tahunMin && nilai <= tahunMax) {
                hitung[nilai - tahunMin]++; // petakan tahun ke indeks slot dan tambah 1
            }
        }
        return hitung;
    }

    /**
     * Mencari indeks pertama kemunculan target untuk diagnostik duplikasi
     * (selalu dipanggil di luar zona pengukuran waktu benchmark).
     */
    public static int indeksKemunculanPertama(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // kembalikan indeks kemunculan paling awal
            }
        }
        return -1; // target tidak ditemukan
    }

    /**
     * Menghitung total berapa kali nilai target muncul di dalam array (diagnostik duplikasi).
     */
    public static int hitungKemunculan(int[] arr, int target) {
        int jumlah = 0; // penampung frekuensi kemunculan target
        for (int nilai : arr) {
            if (nilai == target) {
                jumlah++; // tambah bila nilai sama dengan target
            }
        }
        return jumlah;
    }

    /**
     * Mencari nilai terkecil pada array non-kosong.
     */
    public static int cariMin(int[] arr) {
        int min = arr[0]; // nilai awal sementara
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; // perbarui minimum baru
            }
        }
        return min;
    }

    /**
     * Mencari nilai terbesar pada array non-kosong.
     */
    public static int cariMax(int[] arr) {
        int max = arr[0]; // nilai awal sementara
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // perbarui maksimum baru
            }
        }
        return max;
    }

    /**
     * Mengubah isi array menjadi teks berbentuk [a, b, c] untuk tampilan trace kecil.
     */
    public static String arrayKeString(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]); // tambahkan nilai elemen
            if (i + 1 < arr.length) {
                sb.append(", "); // pisahkan dengan koma kecuali elemen terakhir
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Menampilkan seluruh isi array jika pendek, atau sebagian elemen awal dan akhir
     * jika panjang, agar layar konsol tetap rapi saat menangani data besar.
     */
    public static void tampilkanSebagian(String label, int[] arr, int jumlahAwal, int jumlahAkhir) {
        System.out.print(label + " (n=" + arr.length + "): ");
        if (arr.length <= jumlahAwal + jumlahAkhir) {
            System.out.println(arrayKeString(arr)); // cukup pendek, tampilkan seluruhnya
            return;
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < jumlahAwal; i++) {
            sb.append(arr[i]).append(", "); // tampilkan elemen bagian awal
        }
        sb.append("... , "); // penanda elemen tengah yang disingkat
        for (int i = arr.length - jumlahAkhir; i < arr.length; i++) {
            sb.append(arr[i]); // tampilkan elemen bagian akhir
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
 * Dipisah ke kelas tersendiri supaya format keluaran dari keempat algoritma
 * (Selection Sort, Shell Sort, Linear Search, dan Interpolation Search) seragam.
 */
class Metrics {

    /**
     * Menyimpan hasil satu kali eksekusi algoritma sorting.
     */
    public static class SortResult {
        public final long comparisons;       // total perbandingan dua elemen array
        public final long secondaryOps;      // jumlah swap (Selection) atau shift (Shell)
        public final String secondaryLabel;  // keterangan jenis operasi sekunder ("swap" / "shift")
        public final long executionTimeNs;   // durasi eksekusi murni dalam satuan nanodetik

        /**
         * Membuat objek hasil sorting baru setelah proses pengurutan selesai.
         */
        public SortResult(long comparisons, long secondaryOps, String secondaryLabel, long executionTimeNs) {
            this.comparisons = comparisons;       // simpan total perbandingan elemen
            this.secondaryOps = secondaryOps;     // simpan total swap atau shift
            this.secondaryLabel = secondaryLabel; // simpan label jenis operasi sekunder
            this.executionTimeNs = executionTimeNs; // simpan lama waktu eksekusi (ns)
        }
    }

    /**
     * Menyimpan hasil satu kali eksekusi algoritma searching.
     */
    public static class SearchResult {
        public final int foundIndex;       // indeks elemen jika ditemukan, atau -1 jika tidak ada
        public final long comparisons;     // jumlah pemeriksaan nilai elemen array terhadap target
        public final int probes;           // khusus Interpolation Search: jumlah lompatan rumus posisi
        public final long executionTimeNs; // durasi eksekusi murni dalam satuan nanodetik

        /**
         * Membuat objek hasil searching baru setelah pencarian berakhir.
         */
        public SearchResult(int foundIndex, long comparisons, int probes, long executionTimeNs) {
            this.foundIndex = foundIndex;         // simpan indeks temu (-1 bila gagal)
            this.comparisons = comparisons;       // simpan total perbandingan terhadap target
            this.probes = probes;                 // simpan jumlah probe (0 untuk Linear Search)
            this.executionTimeNs = executionTimeNs; // simpan lama waktu eksekusi (ns)
        }
    }

    /**
     * Menyimpan ringkasan statistik dari beberapa kali pengulangan waktu eksekusi (ns).
     */
    public static class TimingStats {
        public final double average; // nilai rata-rata dari seluruh run
        public final double min;     // waktu tercepat dari seluruh run
        public final double max;     // waktu terlambat dari seluruh run
        public final double stdDev;  // simpangan baku populasi untuk melihat kestabilan hasil

        /**
         * Menyimpan keempat metrik statistik ke satu objek tak berubah (immutable).
         */
        public TimingStats(double average, double min, double max, double stdDev) {
            this.average = average; // simpan rata-rata waktu
            this.min = min;         // simpan batas waktu terendah
            this.max = max;         // simpan batas waktu tertinggi
            this.stdDev = stdDev;   // simpan simpangan baku
        }

        /**
         * Menghitung rata-rata, minimum, maksimum, dan simpangan baku populasi
         * dari larik sampel waktu eksekusi.
         */
        public static TimingStats dariSampel(double[] samples) {
            // Tolak array kosong agar tidak terjadi pembagian nol saat menghitung rata-rata.
            if (samples == null || samples.length == 0) {
                throw new IllegalArgumentException("Sampel waktu tidak boleh kosong.");
            }

            double sum = 0.0;        // penampung jumlah seluruh sampel
            double min = samples[0]; // nilai minimum awal diambil dari elemen pertama
            double max = samples[0]; // nilai maksimum awal diambil dari elemen pertama

            // Telusuri seluruh sampel untuk menjumlahkan sekaligus mencari min dan max.
            for (double v : samples) {
                sum += v;            // tambahkan nilai sampel saat ini ke total
                if (v < min) {       // perbarui min jika ditemukan nilai lebih kecil
                    min = v;
                }
                if (v > max) {       // perbarui max jika ditemukan nilai lebih besar
                    max = v;
                }
            }

            double avg = sum / samples.length; // hitung rata-rata aritmetika

            // Hitung jumlah kuadrat selisih terhadap rata-rata untuk simpangan baku populasi.
            double sumSq = 0.0;
            for (double v : samples) {
                double diff = v - avg; // selisih satu sampel terhadap rata-rata
                sumSq += diff * diff;  // akumulasi kuadrat selisih
            }

            double std = Math.sqrt(sumSq / samples.length); // akar dari variansi populasi
            return new TimingStats(avg, min, max, std);     // kembalikan hasil ringkasan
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
 * Ringkasan karakteristik:
 * - Kompleksitas waktu: O(n^2) pada best case, average case, maupun worst case.
 * - Jumlah perbandingan elemen selalu eksak: n * (n - 1) / 2.
 * - Kompleksitas ruang tambahan: O(1) karena mengurutkan langsung di dalam array (in-place).
 * - Tidak stabil (urutan relatif dua tahun yang bernilai sama dapat berubah).
 * - Pertukaran (swap) paling banyak n - 1 kali; cek minIdx != i menghindari swap sia-sia.
 */
class SelectionSort {

    /**
     * Mengurutkan array secara ascending (kecil ke besar).
     * Mengembalikan jumlah perbandingan, jumlah swap, dan waktu eksekusi murni (ns).
     */
    public static Metrics.SortResult sortAscending(int[] arr) {
        int n = arr.length;    // simpan panjang array agar tidak dipanggil berulang di loop
        long comparisons = 0;  // penghitung perbandingan dua elemen (tukar maupun tidak)
        long swaps = 0;        // penghitung pertukaran elemen yang benar-benar terjadi

        long startTime = System.nanoTime(); // mulai timer tepat sebelum perulangan utama

        // Loop luar: tentukan posisi indeks i yang akan diisi elemen terkecil berikutnya.
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i; // anggap sementara elemen terkecil berada di posisi i

            // Loop dalam: pindai sisa bagian belum terurut [i+1 .. n-1] untuk mencari minimum.
            for (int j = i + 1; j < n; j++) {
                comparisons++; // hitung setiap perbandingan elemen agar sesuai definisi panduan
                if (arr[j] < arr[minIdx]) { // jika elemen di j lebih kecil dari minimum sementara
                    minIdx = j;             // perbarui indeks minimum ke posisi j
                }
            }

            // Tukar hanya jika ditemukan nilai lebih kecil di sebelah kanan (slide W4 hal. 28).
            if (minIdx != i) {
                int temp = arr[i];      // simpan nilai lama di posisi i ke variabel sementara
                arr[i] = arr[minIdx];   // pindahkan elemen terkecil ke posisi i
                arr[minIdx] = temp;     // taruh nilai lama i ke posisi minIdx
                swaps++;                // tambah penghitung swap karena pertukaran terjadi
            }
        }

        long endTime = System.nanoTime(); // hentikan timer segera setelah loop selesai

        // Bungkus seluruh metrik hasil ke objek SortResult dengan label operasi sekunder "swap".
        return new Metrics.SortResult(comparisons, swaps, "swap", endTime - startTime);
    }

    /**
     * Mengurutkan array secara descending (besar ke kecil).
     * Disediakan untuk kebutuhan demo maupun pembentukan data uji terbalik secara manual.
     */
    public static Metrics.SortResult sortDescending(int[] arr) {
        int n = arr.length;   // simpan jumlah elemen array
        long comparisons = 0; // penghitung total perbandingan elemen
        long swaps = 0;       // penghitung total pertukaran elemen

        long startTime = System.nanoTime(); // mulai pencatatan waktu

        // Loop luar: tentukan posisi i yang akan diisi nilai terbesar berikutnya.
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i; // anggap sementara elemen terbesar ada di indeks i

            // Loop dalam: cari nilai maksimum pada rentang [i+1 .. n-1].
            for (int j = i + 1; j < n; j++) {
                comparisons++; // hitung perbandingan antara arr[j] dan arr[maxIdx]
                if (arr[j] > arr[maxIdx]) { // jika nilai di j lebih besar
                    maxIdx = j;             // perbarui indeks maksimum
                }
            }

            // Tukar hanya bila elemen maksimum tidak berada di indeks i.
            if (maxIdx != i) {
                int temp = arr[i];    // simpan elemen i ke variabel sementara
                arr[i] = arr[maxIdx]; // letakkan elemen terbesar di indeks i
                arr[maxIdx] = temp;   // pindahkan nilai lama i ke maxIdx
                swaps++;              // catat satu kali swap
            }
        }

        long endTime = System.nanoTime(); // hentikan pencatatan waktu

        return new Metrics.SortResult(comparisons, swaps, "swap", endTime - startTime);
    }

    /**
     * Versi trace per pass khusus demo array kecil agar setiap langkah seleksi dan swap
     * terlihat jelas di layar. Tidak dipakai untuk benchmark karena memuat perintah cetak.
     */
    public static Metrics.SortResult sortAscendingWithTrace(int[] arr) {
        int n = arr.length;   // panjang sampel array
        long comparisons = 0; // penghitung perbandingan
        long swaps = 0;       // penghitung swap

        // Tampilkan kondisi array sebelum pengurutan dimulai.
        System.out.println("Data awal   : " + DatasetHelper.arrayKeString(arr));

        // Jalankan Selection Sort sambil mencetak isi array di setiap akhir pass.
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i; // kandidat indeks minimum awal pada pass ke-(i+1)

            // Cari nilai terkecil di bagian yang belum terurut.
            for (int j = i + 1; j < n; j++) {
                comparisons++; // catat satu perbandingan
                if (arr[j] < arr[minIdx]) {
                    minIdx = j; // simpan posisi minimum baru
                }
            }

            String aksi; // keterangan teks aksi pertukaran pada pass ini
            if (minIdx != i) {
                int sebelumI = arr[i];       // catat nilai asli di i untuk teks penjelasan
                int sebelumMin = arr[minIdx]; // catat nilai minimum yang dipindah
                int temp = arr[i];           // mulai pertukaran tiga langkah
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
                swaps++; // tambah jumlah swap
                aksi = "tukar idx " + i + " (" + sebelumI + ") <-> idx " + minIdx + " (" + sebelumMin + ")";
            } else {
                aksi = "tidak ada tukar (min sudah di idx " + i + ")";
            }

            // Cetak keadaan array setelah pass ke-(i+1) selesai.
            System.out.println("Pass " + (i + 1) + "      : " + DatasetHelper.arrayKeString(arr) + " | " + aksi);
        }

        // Tampilkan array akhir beserta total operasi.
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
 * Mengacu pada Modul 2 (hal. 9-13) dan slide kuliah W5 (hal. 12-23),
 * memakai urutan jarak (gap sequence) standar Shell: n/2, n/4, ..., 1.
 *
 * Catatan penting penghitung perbandingan:
 * Pengecekan batas indeks (j >= gap) sengaja dipisah dari perbandingan nilai elemen
 * (arr[j - gap] > temp). Jika digabung dalam syarat while, perbandingan yang gagal
 * (contoh: pada data yang sudah ascending) tidak akan ikut terhitung.
 */
class ShellSort {

    /**
     * Mengurutkan array secara ascending dan menghitung perbandingan, pergeseran (shift),
     * serta waktu eksekusi murni (ns).
     */
    public static Metrics.SortResult sortAscending(int[] arr) {
        int n = arr.length;   // simpan jumlah elemen array
        long comparisons = 0; // penghitung perbandingan dua elemen (termasuk yang gagal)
        long shifts = 0;      // penghitung pergeseran elemen ke kanan sejauh gap

        long startTime = System.nanoTime(); // mulai timer tepat sebelum tahap gap pertama

        // Tahap luar: mulai dari gap = n/2 lalu dibagi dua terus sampai gap bernilai 1.
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // Lakukan gapped insertion sort untuk setiap elemen mulai indeks gap hingga akhir.
            for (int i = gap; i < n; i++) {
                int temp = arr[i]; // simpan elemen yang sedang akan disisipkan ke posisi tepat
                int j = i;         // indeks penelusuran ke kiri dengan lompatan sebesar gap

                // Bandingkan ke kiri selama masih ada elemen berjarak gap di belakang j.
                while (j >= gap) {
                    comparisons++; // hitung perbandingan arr[j - gap] terhadap temp (benar/salah)
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap]; // geser elemen yang lebih besar ke kanan sejauh gap
                        shifts++;              // catat satu operasi pergeseran (shift)
                        j -= gap;              // mundur sejauh gap untuk cek elemen sebelumnya
                    } else {
                        break; // posisi sisip sudah benar; hentikan penelusuran ke kiri
                    }
                }

                // Tempatkan nilai temp ke celah akhir yang sudah kosong.
                arr[j] = temp;
            }
        }

        long endTime = System.nanoTime(); // hentikan timer segera setelah gap = 1 selesai

        // Kembalikan seluruh metrik dengan label operasi sekunder "shift".
        return new Metrics.SortResult(comparisons, shifts, "shift", endTime - startTime);
    }

    /**
     * Mengurutkan array secara descending dengan urutan gap yang sama (n/2, n/4, ..., 1).
     */
    public static Metrics.SortResult sortDescending(int[] arr) {
        int n = arr.length;   // simpan panjang array
        long comparisons = 0; // penghitung perbandingan elemen
        long shifts = 0;      // penghitung pergeseran elemen

        long startTime = System.nanoTime(); // mulai pencatatan waktu

        // Kurangi gap setengahnya di tiap putaran hingga menjadi 1.
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i]; // nilai elemen yang sedang dicari posisi turunnya
                int j = i;         // posisi geser sementara

                // Geser elemen yang lebih kecil daripada temp ke kanan sejauh gap.
                while (j >= gap) {
                    comparisons++; // catat perbandingan elemen
                    if (arr[j - gap] < temp) {
                        arr[j] = arr[j - gap]; // pindahkan nilai lebih kecil ke kanan
                        shifts++;              // tambah jumlah pergeseran
                        j -= gap;              // lanjut periksa elemen di kiri sejauh gap
                    } else {
                        break; // posisi sudah tepat untuk urutan descending
                    }
                }

                arr[j] = temp; // sisipkan temp pada posisi akhirnya
            }
        }

        long endTime = System.nanoTime(); // hentikan pencatatan waktu

        return new Metrics.SortResult(comparisons, shifts, "shift", endTime - startTime);
    }

    /**
     * Versi trace per tahap gap khusus demo array kecil agar perpindahan elemen
     * dari gap besar ke gap 1 mudah diamati. Tidak dipakai saat benchmark waktu.
     */
    public static Metrics.SortResult sortAscendingWithTrace(int[] arr) {
        int n = arr.length;   // panjang sampel array
        long comparisons = 0; // total seluruh perbandingan di semua tahap gap
        long shifts = 0;      // total seluruh shift di semua tahap gap

        // Cetak data sebelum diproses.
        System.out.println("Data awal   : " + DatasetHelper.arrayKeString(arr));

        // Telusuri setiap nilai gap dan tampilkan hasil sementara setelah satu tahap selesai.
        for (int gap = n / 2; gap > 0; gap /= 2) {
            long cmpGap = 0;   // perbandingan khusus tahap gap ini
            long shiftGap = 0; // shift khusus tahap gap ini

            for (int i = gap; i < n; i++) {
                int temp = arr[i]; // elemen yang akan disisipkan
                int j = i;         // indeks penelusuran ke kiri

                while (j >= gap) {
                    comparisons++; // tambah total perbandingan
                    cmpGap++;      // tambah perbandingan tahap gap ini
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap]; // geser elemen ke kanan
                        shifts++;              // tambah total shift
                        shiftGap++;            // tambah shift tahap gap ini
                        j -= gap;              // mundur sejauh gap
                    } else {
                        break; // berhenti karena posisi sudah sesuai
                    }
                }
                arr[j] = temp; // taruh temp pada posisinya
            }

            // Cetak isi array serta ringkasan operasi setelah satu tahap gap berakhir.
            System.out.println("Gap = " + gap + "     : " + DatasetHelper.arrayKeString(arr)
                    + " | cmp tahap = " + cmpGap + ", shift tahap = " + shiftGap);
        }

        // Cetak hasil akhir terurut beserta total keseluruhan.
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
 * Ringkasan karakteristik:
 * - Tidak mensyaratkan data terurut; tetap memindai berurutan dari indeks 0 ke kanan.
 * - Kompleksitas waktu: best case O(1), average case O(n), worst case O(n).
 * - Kompleksitas ruang tambahan: O(1).
 * - Jika nilai target duplikat, selalu berhenti di kemunculan paling awal (indeks terkecil).
 */
class LinearSearch {

    /**
     * Mencari nilai target dari indeks 0 sampai n - 1.
     * Mengembalikan indeks pertama yang cocok, atau -1 jika target tidak ditemukan.
     */
    public static Metrics.SearchResult search(int[] arr, int target) {
        long comparisons = 0; // penghitung pengecekan nilai array terhadap target
        int foundIndex = -1;  // nilai awal -1 menandakan target belum ditemukan

        long startTime = System.nanoTime(); // mulai timer tepat sebelum pemindaian

        // Pindai setiap elemen dari indeks pertama hingga indeks terakhir.
        for (int i = 0; i < arr.length; i++) {
            comparisons++; // hitung setiap perbandingan arr[i] dengan target
            if (arr[i] == target) {
                foundIndex = i; // catat indeks pertama yang cocok
                break;          // hentikan loop segera karena target sudah ditemukan
            }
        }

        long endTime = System.nanoTime(); // hentikan timer segera setelah loop berakhir

        // Nilai probe = 0 karena Linear Search tidak melakukan lompatan rumus posisi.
        return new Metrics.SearchResult(foundIndex, comparisons, 0, endTime - startTime);
    }

    /**
     * Versi trace langkah demi langkah untuk demo array kecil pada presentasi atau pengujian.
     */
    public static Metrics.SearchResult searchWithTrace(int[] arr, int target) {
        long comparisons = 0; // penghitung langkah perbandingan
        int foundIndex = -1;  // status indeks temu awal

        // Tampilkan isi array dan target yang akan dicari.
        System.out.println("Array  : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Target : " + target);

        // Periksa elemen satu per satu sambil mencetak kecocokan tiap indeks.
        for (int i = 0; i < arr.length; i++) {
            comparisons++;                  // catat perbandingan pada indeks i
            boolean cocok = (arr[i] == target); // cek apakah nilai sama dengan target
            System.out.println("  Cek idx " + i + " -> arr[" + i + "] = " + arr[i]
                    + (cocok ? " == " + target + " (COCOK)" : " != " + target));
            if (cocok) {
                foundIndex = i; // simpan posisi ditemukan
                break;          // berhenti langsung saat cocok
            }
        }

        // Tampilkan kesimpulan pencarian.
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
 * Mengacu pada Modul 4 halaman 13-16 dengan rumus perkiraan posisi:
 *   pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
 *
 * Penyesuaian keamanan khusus dataset Tahun Terbit (1990-2026):
 * 1. Casting (long) saat perkalian mencegah integer overflow bila dipakai pada angka besar.
 * 2. Guard arr[low] == arr[high] mencegah ArithmeticException (pembagian nol)
 *    karena hanya terdapat 37 tahun unik di dalam 10.000 baris data.
 * 3. Pengecekan batas target < arr[low] dan target > arr[high] diletakkan di dalam loop
 *    agar pemeriksaan tersebut ikut terhitung sebagai perbandingan (tidak dilaporkan 0).
 * 4. Field probes mencatat terpisah berapa kali rumus interpolasi dihitung.
 */
class InterpolationSearch {

    /**
     * Mencari nilai target pada array yang sudah terurut ascending.
     * Mengembalikan indeks yang cocok (bisa salah satu indeks duplikat) atau -1 jika tidak ada.
     */
    public static Metrics.SearchResult search(int[] arr, int target) {
        long comparisons = 0; // total perbandingan nilai elemen array terhadap target
        int probes = 0;       // total lompatan perhitungan rumus posisi interpolasi
        int foundIndex = -1;  // -1 menandakan target belum ditemukan

        long startTime = System.nanoTime(); // mulai pencatatan waktu murni

        int low = 0;               // batas bawah ruang pencarian saat ini
        int high = arr.length - 1; // batas atas ruang pencarian saat ini (bernilai -1 jika kosong)

        // Ulangi selama ruang pencarian [low .. high] masih valid.
        while (low <= high) {
            // 1. Cek apakah target berada di bawah elemen terkecil pada rentang saat ini.
            comparisons++;
            if (target < arr[low]) {
                break; // target pasti tidak ada karena array sudah terurut ascending
            }

            // 2. Cek apakah target berada di atas elemen terbesar pada rentang saat ini.
            comparisons++;
            if (target > arr[high]) {
                break; // target pasti tidak ada karena melebihi batas atas
            }

            // 3. Guard anti pembagian nol bila seluruh nilai pada [low .. high] identik.
            if (arr[low] == arr[high]) {
                comparisons++;
                if (arr[low] == target) {
                    foundIndex = low; // cocok dengan nilai seragam pada rentang ini
                }
                break; // rentang datar tidak perlu dibagi lagi
            }

            // 4. Hitung posisi perkiraan (probe) memakai long agar perkalian tidak overflow.
            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));

            // Pengaman tambahan bila perhitungan keluar dari rentang [low .. high].
            if (pos < low || pos > high) {
                break;
            }

            probes++;      // catat satu kali evaluasi rumus interpolasi
            comparisons++; // catat satu perbandingan arr[pos] terhadap target

            // 5. Evaluasi elemen pada posisi tebakan pos.
            if (arr[pos] == target) {
                foundIndex = pos; // target ditemukan di indeks pos
                break;            // hentikan pencarian
            } else if (arr[pos] < target) {
                low = pos + 1; // target lebih besar -> geser batas bawah ke kanan pos
            } else {
                high = pos - 1; // target lebih kecil -> geser batas atas ke kiri pos
            }
        }

        long endTime = System.nanoTime(); // hentikan pencatatan waktu

        return new Metrics.SearchResult(foundIndex, comparisons, probes, endTime - startTime);
    }

    /**
     * Versi trace per probe untuk demo array kecil agar perubahan nilai low, high,
     * dan hasil rumus pos terlihat jelas di layar.
     */
    public static Metrics.SearchResult searchWithTrace(int[] arr, int target) {
        long comparisons = 0; // total perbandingan
        int probes = 0;       // total lompatan probe
        int foundIndex = -1;  // hasil indeks temu

        // Tampilkan array terurut dan target yang dicari.
        System.out.println("Array (terurut) : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Target          : " + target);

        int low = 0;               // batas bawah awal
        int high = arr.length - 1; // batas atas awal

        while (low <= high) {
            // Pemeriksaan batas bawah.
            comparisons++;
            if (target < arr[low]) {
                System.out.println("  Batas: target " + target + " < arr[" + low + "] (" + arr[low] + ") -> berhenti.");
                break;
            }

            // Pemeriksaan batas atas.
            comparisons++;
            if (target > arr[high]) {
                System.out.println("  Batas: target " + target + " > arr[" + high + "] (" + arr[high] + ") -> berhenti.");
                break;
            }

            // Guard anti pembagian nol untuk rentang bernilai sama.
            if (arr[low] == arr[high]) {
                comparisons++;
                System.out.println("  Rentang datar [" + low + ".." + high + "] bernilai " + arr[low]
                        + " (guard anti bagi-nol aktif).");
                if (arr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            // Hitung posisi probe dengan cast long agar aman dari overflow.
            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                System.out.println("  Posisi probe di luar rentang -> berhenti.");
                break;
            }

            probes++;      // tambah hitungan probe
            comparisons++; // tambah hitungan perbandingan elemen di pos
            System.out.println("  Probe #" + probes + ": low=" + low + " (" + arr[low] + "), high=" + high
                    + " (" + arr[high] + ") -> pos=" + pos + " (arr[pos]=" + arr[pos] + ")");

            // Tentukan apakah cocok, terlalu kecil, atau terlalu besar.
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

        // Cetak kesimpulan akhir pencarian.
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
class BenchmarkRunner {

    public static final int[] UKURAN_DATA = {100, 1000, 5000, 10000}; // 4 ukuran pengujian wajib
    public static final int PENGULANGAN_SORTING = 7;                  // jumlah run sorting per skenario
    public static final int PENGULANGAN_SEARCHING = 7;                // jumlah run searching per skenario
    public static final int BATCH_SEARCHING = 200;                    // panggilan berulang per run searching
    public static final int TARGET_TIDAK_DITEMUKAN = 2030;            // sengaja di luar rentang 1990-2026

    // Variabel volatile mencegah optimasi JIT menghapus pemanggilan algoritma yang tidak dicetak.
    private static volatile long blackhole = 0L;

    /**
     * Membuka writer CSV secara aman; jika sandbox melarang tulis file, alihkan ke no-op writer.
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
        Path dirData = Paths.get("data");       // folder penyimpanan dataset mentah
        Path dirResults = Paths.get("results"); // folder penyimpanan CSV hasil benchmark
        boolean bisaTulisFile = true;           // penanda izin tulis direktori pada sandbox online
        try {
            Files.createDirectories(dirData);
            Files.createDirectories(dirResults);
            // 1. Ekspor dataset 10.000 baris dan statistik distribusi 37 tahun unik (1990-2026).
            DataGenerator.simpanKeCsv(info, dirData.resolve("tahun_terbit_10000.csv"));
            eksporDistribusiDanStatistik(info, dirResults);
        } catch (IOException | SecurityException e) {
            bisaTulisFile = false;
            System.out.println("[Info] Izin tulis CSV terbatas di sandbox ini; seluruh tabel tetap ditampilkan di layar.");
        }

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
        if (bisaTulisFile) {
            System.out.println("File CSV tersimpan di folder: data/ dan results/");
        }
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
