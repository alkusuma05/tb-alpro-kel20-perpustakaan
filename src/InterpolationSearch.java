/**
 * Implementasi manual algoritma Interpolation Search pada array int[] terurut ascending.
 * Mengacu pada Modul 4 halaman 13-16:
 *   pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
 *
 * Penyesuaian penting untuk keamanan dataset Tahun Terbit (1990-2026):
 * 1. Casting (long) saat perkalian mencegah integer overflow pada rentang nilai besar.
 * 2. Guard arr[low] == arr[high] mencegah ArithmeticException (pembagian nol)
 *    karena hanya terdapat 37 tahun unik di dalam 10.000 data.
 * 3. Pengecekan batas target < arr[low] dan target > arr[high] diletakkan di dalam
 *    blok loop agar perbandingan batas tetap terhitung jujur dan tidak dilaporkan 0.
 * 4. Field probes dicatat terpisah sebagai jumlah lompatan rumus interpolasi.
 */
public class InterpolationSearch {

    /**
     * Mencari nilai target pada array yang sudah terurut ascending.
     */
    public static Metrics.SearchResult search(int[] arr, int target) {
        long comparisons = 0;
        int probes = 0;
        int foundIndex = -1;

        long startTime = System.nanoTime();
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            // Cek batas bawah dan atas array terhadap target.
            comparisons++;
            if (target < arr[low]) {
                break;
            }
            comparisons++;
            if (target > arr[high]) {
                break;
            }

            // Jika seluruh rentang [low..high] bernilai sama, hindari pembagian nol.
            if (arr[low] == arr[high]) {
                comparisons++;
                if (arr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            // Rumus interpolasi dengan casting long agar perkalian tidak overflow.
            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                break;
            }

            probes++;
            comparisons++;
            if (arr[pos] == target) {
                foundIndex = pos;
                break;
            } else if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        long endTime = System.nanoTime();

        return new Metrics.SearchResult(foundIndex, comparisons, probes, endTime - startTime);
    }

    /**
     * Versi trace per probe untuk demo array kecil pada presentasi atau Google Colab.
     */
    public static Metrics.SearchResult searchWithTrace(int[] arr, int target) {
        long comparisons = 0;
        int probes = 0;
        int foundIndex = -1;

        System.out.println("Array (terurut) : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Target          : " + target);

        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            comparisons++;
            if (target < arr[low]) {
                System.out.println("  Batas: target " + target + " < arr[" + low + "] (" + arr[low] + ") -> berhenti.");
                break;
            }
            comparisons++;
            if (target > arr[high]) {
                System.out.println("  Batas: target " + target + " > arr[" + high + "] (" + arr[high] + ") -> berhenti.");
                break;
            }

            if (arr[low] == arr[high]) {
                comparisons++;
                System.out.println("  Rentang datar [" + low + ".." + high + "] bernilai " + arr[low]
                        + " (guard anti bagi-nol aktif).");
                if (arr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                System.out.println("  Posisi probe di luar rentang -> berhenti.");
                break;
            }

            probes++;
            comparisons++;
            System.out.println("  Probe #" + probes + ": low=" + low + " (" + arr[low] + "), high=" + high
                    + " (" + arr[high] + ") -> pos=" + pos + " (arr[pos]=" + arr[pos] + ")");

            if (arr[pos] == target) {
                foundIndex = pos;
                System.out.println("    -> COCOK di indeks " + pos);
                break;
            } else if (arr[pos] < target) {
                System.out.println("    -> " + arr[pos] + " < " + target + ", geser low ke " + (pos + 1));
                low = pos + 1;
            } else {
                System.out.println("    -> " + arr[pos] + " > " + target + ", geser high ke " + (pos - 1));
                high = pos - 1;
            }
        }

        if (foundIndex >= 0) {
            System.out.println("Hasil  : ditemukan di indeks " + foundIndex
                    + " (probe = " + probes + ", total perbandingan = " + comparisons + ")");
        } else {
            System.out.println("Hasil  : tidak ditemukan (probe = " + probes
                    + ", total perbandingan = " + comparisons + ")");
        }
        return new Metrics.SearchResult(foundIndex, comparisons, probes, 0L);
    }
}
