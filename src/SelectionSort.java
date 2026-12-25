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
public class SelectionSort {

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
