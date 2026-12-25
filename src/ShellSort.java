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
public class ShellSort {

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
