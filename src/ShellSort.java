/**
 * Implementasi manual algoritma Shell Sort pada array satu dimensi int[].
 * Mengacu pada Modul 2 (hal. 9-13) dan slide kuliah W5 (hal. 12-23)
 * dengan urutan jarak (gap sequence) standar Shell: n/2, n/4, ..., 1.
 *
 * Catatan penghitung perbandingan:
 * Kondisi while ditulis eksplisit agar perbandingan elemen yang bernilai false
 * (misalnya pada data sudah ascending) tetap dihitung secara akurat.
 */
public class ShellSort {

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
