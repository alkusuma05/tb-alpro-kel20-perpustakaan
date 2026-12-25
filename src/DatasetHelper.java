import java.util.HashMap;
import java.util.Map;

/**
 * Kumpulan fungsi bantu untuk pengolahan array satu dimensi, validasi hasil,
 * serta pencetakan sebagian elemen tanpa memakai fungsi sorting/searching bawaan Java.
 */
public class DatasetHelper {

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
