import java.util.HashMap;
import java.util.Map;

/**
 * Kumpulan fungsi bantu untuk memotong subset, menyalin/membalik array, memvalidasi
 * hasil sorting, serta menghitung statistik distribusi tanpa fungsi sort/search bawaan Java.
 */
public class DatasetHelper {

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
