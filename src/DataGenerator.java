import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

/**
 * Pembangkit data numerik acak sesuai Panduan Tugas Besar Algoritma dan Pemrograman.
 * Untuk Kelompok 20 (Kelas E), studi kasus ditetapkan ke kode 2 (Perpustakaan)
 * dengan atribut Tahun Terbit pada rentang 1990 sampai 2026 dan seed Random(42)
 * agar dataset bisa direproduksi identik di komputer mana pun.
 */
public class DataGenerator {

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
