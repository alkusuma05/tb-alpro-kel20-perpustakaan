/**
 * Wadah struktur hasil eksekusi dan statistik pengukuran kinerja.
 * Dipisah ke kelas tersendiri agar tanda tangan method di keempat algoritma konsisten.
 */
public class Metrics {

    /**
     * Hasil satu kali eksekusi algoritma sorting.
     */
    public static class SortResult {
        public final long comparisons;
        public final long secondaryOps; // swap (Selection Sort) atau shift (Shell Sort)
        public final String secondaryLabel;
        public final long executionTimeNs;

        public SortResult(long comparisons, long secondaryOps, String secondaryLabel, long executionTimeNs) {
            this.comparisons = comparisons;
            this.secondaryOps = secondaryOps;
            this.secondaryLabel = secondaryLabel;
            this.executionTimeNs = executionTimeNs;
        }
    }

    /**
     * Hasil satu kali eksekusi algoritma searching.
     */
    public static class SearchResult {
        public final int foundIndex; // -1 bila target tidak ditemukan
        public final long comparisons; // setiap pemeriksaan elemen array terhadap target
        public final int probes; // khusus Interpolation: jumlah lompatan rumus posisi
        public final long executionTimeNs;

        public SearchResult(int foundIndex, long comparisons, int probes, long executionTimeNs) {
            this.foundIndex = foundIndex;
            this.comparisons = comparisons;
            this.probes = probes;
            this.executionTimeNs = executionTimeNs;
        }
    }

    /**
     * Ringkasan statistik dari sekumpulan sampel waktu eksekusi (nanodetik).
     */
    public static class TimingStats {
        public final double average;
        public final double min;
        public final double max;
        public final double stdDev;

        public TimingStats(double average, double min, double max, double stdDev) {
            this.average = average;
            this.min = min;
            this.max = max;
            this.stdDev = stdDev;
        }

        public static TimingStats dariSampel(double[] samples) {
            if (samples == null || samples.length == 0) {
                throw new IllegalArgumentException("Sampel waktu tidak boleh kosong.");
            }
            double sum = 0.0;
            double min = samples[0];
            double max = samples[0];
            for (double v : samples) {
                sum += v;
                if (v < min) {
                    min = v;
                }
                if (v > max) {
                    max = v;
                }
            }
            double avg = sum / samples.length;

            // Simpangan baku populasi untuk melihat seberapa stabil pengukuran antar run.
            double sumSq = 0.0;
            for (double v : samples) {
                double diff = v - avg;
                sumSq += diff * diff;
            }
            double std = Math.sqrt(sumSq / samples.length);
            return new TimingStats(avg, min, max, std);
        }
    }
}
