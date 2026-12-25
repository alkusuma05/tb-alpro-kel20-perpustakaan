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
public class LinearSearch {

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
