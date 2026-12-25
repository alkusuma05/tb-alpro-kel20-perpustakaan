# Tugas Besar Algoritma dan Pemrograman — Kelompok 20

Implementasi dan analisis perbandingan algoritma **Selection Sort**, **Shell Sort**, **Linear Search**, dan **Interpolation Search** menggunakan Java pada studi kasus **Perpustakaan** (atribut `Tahun Terbit`, rentang `1990–2026`).

---

## Identitas Kelompok

| Item | Keterangan |
|---|---|
| Mata Kuliah | Algoritma dan Pemrograman (2026–2027) |
| Program Studi | Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang |
| Dosen Pengampu | Nur Hayatin, S.ST., M.Kom., Ph.D. |
| Kelompok / Kelas | Kelompok 20 — Kelas E |
| Anggota 1 | Anabela Salmaa Naifah (`202510370110295`) |
| Anggota 2 | Fajar Aisyah Al Kusuma (`202510370110236`) |
| Anggota 3 | Muhammad Razya Saleh (`202510370110298`) |
| Studi Kasus | Perpustakaan (`studiKasus = 2`), atribut `Tahun Terbit` (`1990–2026`, `Random(42)`) |
| Sorting | Selection Sort dan Shell Sort (ascending, array `int[]`) |
| Searching | Linear Search dan Interpolation Search |

---

## Struktur Repositori

```text
tb-alpro-kel20-perpustakaan/
├── .github/
│   └── workflows/
│       └── ci.yml                       # Compile check & Main --verify otomatis di JDK 17
├── src/                                 # Kode Java modular (komentar Bahasa Indonesia lengkap)
│   ├── DataGenerator.java               # Pembangkit 10.000 data Tahun Terbit (Random(42))
│   ├── DatasetHelper.java               # Potong subset, validasi urutan & multiset, statistik
│   ├── Metrics.java                     # Wadah metrik perbandingan, swap/shift, probe, waktu
│   ├── SelectionSort.java               # Implementasi manual + trace per pass
│   ├── ShellSort.java                   # Gap n/2 -> 1 manual + trace per gap
│   ├── LinearSearch.java                # Pencarian berurutan + trace langkah
│   ├── InterpolationSearch.java         # Rumus interpolasi aman overflow & duplikat + trace
│   ├── BenchmarkRunner.java             # Warm-up, 24+32 skenario (7 run), ekspor CSV
│   └── Main.java                        # Menu interaktif (0-5) & flag CLI
├── online_runner/
│   └── Main.java                        # Versi gabungan 1 file siap tempel ke OnlineGDB
├── scripts/
│   ├── generate_charts.py               # Generator 6 grafik hitam-putih 300 DPI dari CSV
│   ├── run.ps1                          # Skrip compile & run untuk Windows PowerShell
│   └── run.sh                           # Skrip compile & run untuk Linux/macOS
├── data/
│   └── tahun_terbit_10000.csv           # Hasil ekspor dataset 10.000 baris
├── results/
│   ├── dataset_stats.csv                # Ukuran, min, max, unik, target eksplisit
│   ├── distribusi_tahun_10000.csv       # Frekuensi 37 tahun unik (1990-2026)
│   ├── sorting_runs.csv                 # Log mentah 7 run tiap skenario sorting
│   ├── sorting_summary.csv              # Ringkasan 24 skenario sorting
│   ├── searching_runs.csv               # Log mentah 7 run (batch 200) searching
│   ├── searching_summary.csv            # Ringkasan 32 skenario searching
│   └── linear_random_vs_sorted.csv      # Uji tambahan Linear pada data acak vs terurut
├── charts/                              # 6 grafik hitam-putih 300 DPI
├── docs/
│   ├── Laporan_TB_Alpro_Kelompok20.docx # Laporan formal A4 (Times New Roman, 4-4-3-3)
│   ├── Laporan_TB_Alpro_Kelompok20.pdf  # Versi PDF siap kumpul
│   ├── SKRIP_VIDEO_DAN_QA.md            # Naskah video demo (04:40) & 10 Q&A
│   ├── assets/                          # Diagram arsitektur & alur benchmark hitam-putih
│   └── slides_video/                    # Slide pembuka & penutup video (16:9)
├── .gitignore
├── LICENSE
└── README.md
```

---

## Cara Menjalankan

### 1. Lewat Terminal (Manual)

```bash
# Kompilasi seluruh file Java
javac -encoding UTF-8 -Xlint:all -d out src/*.java

# Menu interaktif (untuk demo atau rekaman video)
java -cp out Main

# Mode langsung tanpa menu
java -cp out Main --generate    # Cetak & ekspor dataset 10.000 Tahun Terbit
java -cp out Main --verify      # Cek 10/10 validasi otomatis & edge case
java -cp out Main --benchmark   # Jalankan seluruh 24 + 32 skenario & tulis CSV
```

Untuk membuat ulang seluruh grafik hitam-putih dari folder `results/`:

```bash
python scripts/generate_charts.py
```

### 2. Lewat Skrip Bantu

- **Windows (PowerShell):** skrip otomatis mencari `javac`/`java` di `PATH` atau folder `~/.jdks/`.
  ```powershell
  .\scripts\run.ps1              # buka menu interaktif
  .\scripts\run.ps1 --benchmark  # jalankan benchmark penuh
  .\scripts\run.ps1 --verify     # jalankan verifikasi otomatis
  ```
- **Linux / macOS:**
  ```bash
  chmod +x scripts/run.sh
  ./scripts/run.sh --benchmark
  ```

### 3. Lewat OnlineGDB (1 Klik Langsung Run)

Untuk tautan `Link sourcecode` yang langsung bisa dijalankan di browser tanpa instalasi, salin isi file [`online_runner/Main.java`](online_runner/Main.java) ke [OnlineGDB Java](https://www.onlinegdb.com/online_java_compiler) lalu klik **Run**. Menu interaktif `0–5` berjalan langsung di konsol; jika ditempel di sandbox tanpa input (STDIN kosong), program otomatis mencetak ringkasan dataset, verifikasi `10/10`, dan seluruh tabel benchmark.

---

## Ringkasan Hasil Eksperimen

Dataset `Random(42)` pada rentang `1990–2026` memiliki tepat **37 nilai unik** (rata-rata `270,3` buku/tahun; terendah `1996: 233`, tertinggi `2024: 327`). Seluruh skenario memakai 7 pengulangan setelah warm-up JVM, dan khusus searching setiap run mengukur batch `200` panggilan lalu dibagi `200`.

### Sorting (`n = 10.000`, Kondisi Random)

| Algoritma | Rata-rata Waktu | Perbandingan | Swap / Shift | Rasio vs Selection |
|---|---:|---:|---:|---:|
| Selection Sort | 46,58 ms | 49.995.000 | 9.719 swap | 1,0× |
| Shell Sort (`gap = n/2`) | 0,89 ms | 183.923 | 68.618 shift | **52,4× lebih cepat** |

### Searching (`n = 10.000`, Data Terurut Ascending)

| Posisi Target | Target | Indeks Linear | Indeks Interp. | Perbandingan (Lin / Int) | Rata-rata Waktu (Lin / Int) |
|---|---:|---:|---:|---:|---:|
| Awal | 1990 | 0 | 0 | 1 / 3 (1 probe) | 156,4 ns / 106,6 ns |
| Tengah | 2008 | 4782 | 4999 | 4.783 / 3 (1 probe) | 2.054,1 ns / 105,9 ns |
| Akhir | 2026 | 9721 | 9999 | 9.722 / 3 (1 probe) | 2.640,4 ns / 203,7 ns |
| Tidak ditemukan | 2030 | -1 | -1 | 10.000 / 2 (0 probe) | 3.492,6 ns / 159,4 ns |

---

## Visualisasi

| Waktu Eksekusi Sorting (Random) | Jumlah Perbandingan Sorting (Random) |
|---|---|
| ![Waktu Sorting](charts/01_sorting_waktu_random.png) | ![Perbandingan Sorting](charts/02_sorting_perbandingan_random.png) |

| Waktu Eksekusi Searching | Jumlah Perbandingan Searching |
|---|---|
| ![Waktu Searching](charts/03_searching_waktu.png) | ![Perbandingan Searching](charts/04_searching_perbandingan.png) |

Grafik pendukung lain di folder `charts/`:
- [`05_sorting_kondisi_asc_desc.png`](charts/05_sorting_kondisi_asc_desc.png) — perbandingan `Random`, `Ascending`, dan `Descending`
- [`06_distribusi_tahun_terbit.png`](charts/06_distribusi_tahun_terbit.png) — sebaran frekuensi 37 tahun terbit (`1990–2026`)

---

## Dokumen Utama

- **Laporan PDF:** [`docs/Laporan_TB_Alpro_Kelompok20.pdf`](docs/Laporan_TB_Alpro_Kelompok20.pdf)
- **Laporan DOCX (editable):** [`docs/Laporan_TB_Alpro_Kelompok20.docx`](docs/Laporan_TB_Alpro_Kelompok20.docx)
- **Naskah Video Demo (≤ 5 menit) & Q&A:** [`docs/SKRIP_VIDEO_DAN_QA.md`](docs/SKRIP_VIDEO_DAN_QA.md)
- **Link OnlineGDB:** `[ISI LINK ONLINEGDB SHARE]`
- **Link Video Demonstrasi:** `[ISI LINK YOUTUBE / GOOGLE DRIVE]`

---

## Pembagian Kontribusi

| Anggota | Tanggung Jawab Utama |
|---|---|
| Anabela Salmaa Naifah (`202510370110295`) | `DataGenerator`, `DatasetHelper`, statistik distribusi tahun, Bab I–II laporan, segmen pembukaan & dataset pada video demo |
| Fajar Aisyah Al Kusuma (`202510370110236`) | `SelectionSort`, `ShellSort`, `BenchmarkRunner`, ekspor CSV & repositori GitHub, segmen sorting & hasil benchmark pada video demo |
| Muhammad Razya Saleh (`202510370110298`) | `LinearSearch`, `InterpolationSearch`, `Metrics`, `Main`, pembuatan grafik, Bab IV–V & kesimpulan, segmen searching & penutup pada video demo |

---

## Referensi

1. Tim Dosen Algoritma dan Pemrograman. (2026). *Panduan Tugas Besar: Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching*. Universitas Muhammadiyah Malang.
2. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 1 — Iterative Sorting (Bubble & Selection Sort)*. Informatics Laboratory, Universitas Muhammadiyah Malang.
3. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 2 — Insertion Sort & Shell Sort*. Informatics Laboratory, Universitas Muhammadiyah Malang.
4. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 4 — Linear Search, Binary Search, Interpolation Search*. Informatics Laboratory, Universitas Muhammadiyah Malang.
5. Hayatin, N. (2026). *Slide Perkuliahan W4 (Bubble & Selection Sort) dan W5 (Insertion & Shell Sort)*. Universitas Muhammadiyah Malang.
