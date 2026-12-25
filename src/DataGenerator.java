import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

/**
 * Pembangkit data numerik acak sesuai Panduan Tugas Besar halaman 3-4.
 * Untuk Kelompok 20 (Kelas E), studi kasus ditetapkan ke kode 2 (Perpustakaan)
 * dengan atribut Tahun Terbit rentang 1990 sampai 2026 serta seed Random(42)
 * supaya seluruh 10.000 data dapat direproduksi identik di perangkat mana pun.
 */
public class DataGenerator {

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
