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
public class SelectionSort {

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
