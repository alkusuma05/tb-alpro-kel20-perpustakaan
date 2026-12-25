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
public class LinearSearch {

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
