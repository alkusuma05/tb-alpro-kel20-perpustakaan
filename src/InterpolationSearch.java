/**
 * Implementasi manual algoritma Interpolation Search pada array int[] terurut ascending.
 * Mengacu pada Modul 4 halaman 13-16 dengan rumus perkiraan posisi:
 *   pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])
 *
 * Penyesuaian keamanan khusus dataset Tahun Terbit (1990-2026):
 * 1. Casting (long) saat perkalian mencegah integer overflow bila dipakai pada angka besar.
 * 2. Guard arr[low] == arr[high] mencegah ArithmeticException (pembagian nol)
 *    karena hanya terdapat 37 tahun unik di dalam 10.000 baris data.
 * 3. Pengecekan batas target < arr[low] dan target > arr[high] diletakkan di dalam loop
 *    agar pemeriksaan tersebut ikut terhitung sebagai perbandingan (tidak dilaporkan 0).
 * 4. Field probes mencatat terpisah berapa kali rumus interpolasi dihitung.
 */
public class InterpolationSearch {

    /**
     * Mencari nilai target pada array yang sudah terurut ascending.
     * Mengembalikan indeks yang cocok (bisa salah satu indeks duplikat) atau -1 jika tidak ada.
     */
    public static Metrics.SearchResult search(int[] arr, int target) {
        long comparisons = 0; // total perbandingan nilai elemen array terhadap target
        int probes = 0;       // total lompatan perhitungan rumus posisi interpolasi
        int foundIndex = -1;  // -1 menandakan target belum ditemukan

        long startTime = System.nanoTime(); // mulai pencatatan waktu murni

        int low = 0;               // batas bawah ruang pencarian saat ini
        int high = arr.length - 1; // batas atas ruang pencarian saat ini (bernilai -1 jika kosong)

        // Ulangi selama ruang pencarian [low .. high] masih valid.
        while (low <= high) {
            // 1. Cek apakah target berada di bawah elemen terkecil pada rentang saat ini.
            comparisons++;
            if (target < arr[low]) {
                break; // target pasti tidak ada karena array sudah terurut ascending
            }

            // 2. Cek apakah target berada di atas elemen terbesar pada rentang saat ini.
            comparisons++;
            if (target > arr[high]) {
                break; // target pasti tidak ada karena melebihi batas atas
            }

            // 3. Guard anti pembagian nol bila seluruh nilai pada [low .. high] identik.
            if (arr[low] == arr[high]) {
                comparisons++;
                if (arr[low] == target) {
                    foundIndex = low; // cocok dengan nilai seragam pada rentang ini
                }
                break; // rentang datar tidak perlu dibagi lagi
            }

            // 4. Hitung posisi perkiraan (probe) memakai long agar perkalian tidak overflow.
            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));

            // Pengaman tambahan bila perhitungan keluar dari rentang [low .. high].
            if (pos < low || pos > high) {
                break;
            }

            probes++;      // catat satu kali evaluasi rumus interpolasi
            comparisons++; // catat satu perbandingan arr[pos] terhadap target

            // 5. Evaluasi elemen pada posisi tebakan pos.
            if (arr[pos] == target) {
                foundIndex = pos; // target ditemukan di indeks pos
                break;            // hentikan pencarian
            } else if (arr[pos] < target) {
                low = pos + 1; // target lebih besar -> geser batas bawah ke kanan pos
            } else {
                high = pos - 1; // target lebih kecil -> geser batas atas ke kiri pos
            }
        }

        long endTime = System.nanoTime(); // hentikan pencatatan waktu

        return new Metrics.SearchResult(foundIndex, comparisons, probes, endTime - startTime);
    }

    /**
     * Versi trace per probe untuk demo array kecil agar perubahan nilai low, high,
     * dan hasil rumus pos terlihat jelas di layar.
     */
    public static Metrics.SearchResult searchWithTrace(int[] arr, int target) {
        long comparisons = 0; // total perbandingan
        int probes = 0;       // total lompatan probe
        int foundIndex = -1;  // hasil indeks temu

        // Tampilkan array terurut dan target yang dicari.
        System.out.println("Array (terurut) : " + DatasetHelper.arrayKeString(arr));
        System.out.println("Target          : " + target);

        int low = 0;               // batas bawah awal
        int high = arr.length - 1; // batas atas awal

        while (low <= high) {
            // Pemeriksaan batas bawah.
            comparisons++;
            if (target < arr[low]) {
                System.out.println("  Batas: target " + target + " < arr[" + low + "] (" + arr[low] + ") -> berhenti.");
                break;
            }

            // Pemeriksaan batas atas.
            comparisons++;
            if (target > arr[high]) {
                System.out.println("  Batas: target " + target + " > arr[" + high + "] (" + arr[high] + ") -> berhenti.");
                break;
            }

            // Guard anti pembagian nol untuk rentang bernilai sama.
            if (arr[low] == arr[high]) {
                comparisons++;
                System.out.println("  Rentang datar [" + low + ".." + high + "] bernilai " + arr[low]
                        + " (guard anti bagi-nol aktif).");
                if (arr[low] == target) {
                    foundIndex = low;
                }
                break;
            }

            // Hitung posisi probe dengan cast long agar aman dari overflow.
            int pos = low + (int) (((long) (target - arr[low]) * (high - low))
                    / (arr[high] - arr[low]));
            if (pos < low || pos > high) {
                System.out.println("  Posisi probe di luar rentang -> berhenti.");
                break;
            }

            probes++;      // tambah hitungan probe
            comparisons++; // tambah hitungan perbandingan elemen di pos
            System.out.println("  Probe #" + probes + ": low=" + low + " (" + arr[low] + "), high=" + high
                    + " (" + arr[high] + ") -> pos=" + pos + " (arr[pos]=" + arr[pos] + ")");

            // Tentukan apakah cocok, terlalu kecil, atau terlalu besar.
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

        // Cetak kesimpulan akhir pencarian.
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
