/**
 * Wadah struktur hasil eksekusi dan statistik pengukuran kinerja.
 * Dipisah ke kelas tersendiri supaya format keluaran dari keempat algoritma
 * (Selection Sort, Shell Sort, Linear Search, dan Interpolation Search) seragam.
 */
public class Metrics {

    /**
     * Menyimpan hasil satu kali eksekusi algoritma sorting.
     */
    public static class SortResult {
        public final long comparisons;       // total perbandingan dua elemen array
        public final long secondaryOps;      // jumlah swap (Selection) atau shift (Shell)
        public final String secondaryLabel;  // keterangan jenis operasi sekunder ("swap" / "shift")
        public final long executionTimeNs;   // durasi eksekusi murni dalam satuan nanodetik

        /**
         * Membuat objek hasil sorting baru setelah proses pengurutan selesai.
         */
        public SortResult(long comparisons, long secondaryOps, String secondaryLabel, long executionTimeNs) {
            this.comparisons = comparisons;       // simpan total perbandingan elemen
            this.secondaryOps = secondaryOps;     // simpan total swap atau shift
            this.secondaryLabel = secondaryLabel; // simpan label jenis operasi sekunder
            this.executionTimeNs = executionTimeNs; // simpan lama waktu eksekusi (ns)
        }
    }

    /**
     * Menyimpan hasil satu kali eksekusi algoritma searching.
     */
    public static class SearchResult {
        public final int foundIndex;       // indeks elemen jika ditemukan, atau -1 jika tidak ada
        public final long comparisons;     // jumlah pemeriksaan nilai elemen array terhadap target
        public final int probes;           // khusus Interpolation Search: jumlah lompatan rumus posisi
        public final long executionTimeNs; // durasi eksekusi murni dalam satuan nanodetik

        /**
         * Membuat objek hasil searching baru setelah pencarian berakhir.
         */
        public SearchResult(int foundIndex, long comparisons, int probes, long executionTimeNs) {
            this.foundIndex = foundIndex;         // simpan indeks temu (-1 bila gagal)
            this.comparisons = comparisons;       // simpan total perbandingan terhadap target
            this.probes = probes;                 // simpan jumlah probe (0 untuk Linear Search)
            this.executionTimeNs = executionTimeNs; // simpan lama waktu eksekusi (ns)
        }
    }

    /**
     * Menyimpan ringkasan statistik dari beberapa kali pengulangan waktu eksekusi (ns).
     */
    public static class TimingStats {
        public final double average; // nilai rata-rata dari seluruh run
        public final double min;     // waktu tercepat dari seluruh run
        public final double max;     // waktu terlambat dari seluruh run
        public final double stdDev;  // simpangan baku populasi untuk melihat kestabilan hasil

        /**
         * Menyimpan keempat metrik statistik ke satu objek tak berubah (immutable).
         */
        public TimingStats(double average, double min, double max, double stdDev) {
            this.average = average; // simpan rata-rata waktu
            this.min = min;         // simpan batas waktu terendah
            this.max = max;         // simpan batas waktu tertinggi
            this.stdDev = stdDev;   // simpan simpangan baku
        }

        /**
         * Menghitung rata-rata, minimum, maksimum, dan simpangan baku populasi
         * dari larik sampel waktu eksekusi.
         */
        public static TimingStats dariSampel(double[] samples) {
            // Tolak array kosong agar tidak terjadi pembagian nol saat menghitung rata-rata.
            if (samples == null || samples.length == 0) {
                throw new IllegalArgumentException("Sampel waktu tidak boleh kosong.");
            }

            double sum = 0.0;        // penampung jumlah seluruh sampel
            double min = samples[0]; // nilai minimum awal diambil dari elemen pertama
            double max = samples[0]; // nilai maksimum awal diambil dari elemen pertama

            // Telusuri seluruh sampel untuk menjumlahkan sekaligus mencari min dan max.
            for (double v : samples) {
                sum += v;            // tambahkan nilai sampel saat ini ke total
                if (v < min) {       // perbarui min jika ditemukan nilai lebih kecil
                    min = v;
                }
                if (v > max) {       // perbarui max jika ditemukan nilai lebih besar
                    max = v;
                }
            }

            double avg = sum / samples.length; // hitung rata-rata aritmetika

            // Hitung jumlah kuadrat selisih terhadap rata-rata untuk simpangan baku populasi.
            double sumSq = 0.0;
            for (double v : samples) {
                double diff = v - avg; // selisih satu sampel terhadap rata-rata
                sumSq += diff * diff;  // akumulasi kuadrat selisih
            }

            double std = Math.sqrt(sumSq / samples.length); // akar dari variansi populasi
            return new TimingStats(avg, min, max, std);     // kembalikan hasil ringkasan
        }
    }
}
