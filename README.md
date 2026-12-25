# Tugas Besar Algoritma dan Pemrograman — Kelompok 20

Implementasi dan analisis perbandingan algoritma **Selection Sort**, **Shell Sort**, **Linear Search**, dan **Interpolation Search** menggunakan Java pada studi kasus **Perpustakaan** (atribut `Tahun Terbit`, rentang `1990–2026`).

![Java](https://img.shields.io/badge/Java-17%2B-1F4E79?style=flat-square)
![Notebook](https://img.shields.io/badge/Google%20Colab-Notebook%20Tersedia-C55A11?style=flat-square)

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
├── src/
│   ├── DataGenerator.java               # Pembangkit 10.000 data Tahun Terbit (Random(42))
│   ├── DatasetHelper.java               # Potong subset, validasi urutan & multiset, statistik
│   ├── Metrics.java                     # Wadah metrik perbandingan, swap/shift, probe, waktu
│   ├── SelectionSort.java               # Implementasi manual + trace per pass
│   ├── ShellSort.java                   # Gap n/2 -> 1 manual + trace per gap
│   ├── LinearSearch.java                # Pencarian berurutan + trace langkah
│   ├── InterpolationSearch.java         # Rumus interpolasi aman overflow & duplikat + trace
│   ├── BenchmarkRunner.java             # Warm-up, 24+32 skenario (7 run), ekspor CSV
│   └── Main.java                        # Menu interaktif (0-5) & flag CLI
├── notebooks/
│   └── TB_Alpro_Kelompok20_Perpustakaan.ipynb   # Notebook Colab (Java asli + grafik Python)
├── scripts/
│   ├── generate_charts.py               # Generator 6 grafik PNG 300 DPI dari CSV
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
├── charts/                              # 4 grafik wajib + 2 grafik pendukung (300 DPI)
├── docs/                                # Laporan, matriks rubrik, skrip video, panduan GitHub
├── .gitignore
├── LICENSE
└── README.md
```

---

## Cara Menjalankan

### Prasyarat
- JDK 17 atau lebih baru (hasil benchmark pada repositori ini dijalankan dengan OpenJDK 25.0.2)
- Python 3 dengan `matplotlib` (opsional, hanya untuk membuat ulang grafik di `charts/`)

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

Jika ingin membuat ulang seluruh grafik dari folder `results/`:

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

### 3. Lewat Google Colab

Buka file [`notebooks/TB_Alpro_Kelompok20_Perpustakaan.ipynb`](notebooks/TB_Alpro_Kelompok20_Perpustakaan.ipynb) di Google Colab (unggah file `.ipynb` atau arahkan dari GitHub setelah di-push), lalu pilih **Runtime → Run all**. Notebook akan memasang OpenJDK secara otomatis, menjalankan kode Java asli, memverifikasi hasil, dan menggambar keenam grafik.

### 4. Lewat OnlineGDB / OneCompiler (1 Klik Langsung Run)

Untuk tautan `Link sourcecode` yang bisa langsung di-Run tanpa instalasi, gunakan file gabungan mandiri [`online_runner/Main.java`](online_runner/Main.java). Pada OnlineGDB menu interaktif `0–5` berjalan langsung di konsol; jika ditempel di sandbox tanpa input (STDIN kosong), program otomatis mencetak ringkasan dataset, verifikasi `10/10`, dan seluruh tabel benchmark.

---

## Ringkasan Hasil Eksperimen

Dataset `Random(42)` pada rentang `1990–2026` memiliki tepat **37 nilai unik** (rata-rata `270,3` buku/tahun; terendah `1996: 233`, tertinggi `2024: 327`). Seluruh skenario memakai 7 pengulangan setelah warm-up JVM, dan khusus searching setiap run mengukur batch `200` panggilan lalu dibagi `200`.

### Sorting (`n = 10.000`, Kondisi Random)

| Algoritma | Rata-rata Waktu | Perbandingan | Swap / Shift | Rasio vs Selection |
|---|---:|---:|---:|---:|
| Selection Sort | 35,83 ms | 49.995.000 | 9.719 swap | 1,0× |
| Shell Sort (`gap = n/2`) | 0,71 ms | 183.923 | 68.618 shift | **50,4× lebih cepat** |

### Searching (`n = 10.000`, Data Terurut Ascending)

| Posisi Target | Target | Indeks Linear | Indeks Interp. | Perbandingan (Lin / Int) | Rata-rata Waktu (Lin / Int) |
|---|---:|---:|---:|---:|---:|
| Awal | 1990 | 0 | 0 | 1 / 3 (1 probe) | 97,2 ns / 136,8 ns |
| Tengah | 2008 | 4782 | 4999 | 4.783 / 3 (1 probe) | 1.633,4 ns / 140,4 ns |
| Akhir | 2026 | 9721 | 9999 | 9.722 / 3 (1 probe) | 1.897,3 ns / 135,4 ns |
| Tidak ditemukan | 2030 | -1 | -1 | 10.000 / 2 (0 probe) | 2.147,9 ns / 132,9 ns |

### Temuan Utama
- **Perbandingan Selection Sort konstan** sebesar `n(n-1)/2` di semua kondisi input (`4.950`, `499.500`, `12.497.500`, `49.995.000`). Keunggulannya hanya pada jumlah penulisan memori (maksimal `n - 1` swap, `0` swap pada data terurut).
- **Shell Sort jauh lebih adaptif.** Pada `n = 10.000`, kondisi `Ascending` hanya memakai `120.005` perbandingan (`0` shift, `97,4 µs`), dan kondisi `Descending` (`140.899` perbandingan, `236,7 µs`) justru lebih cepat dibanding `Random` (`183.923` perbandingan, `710,7 µs`).
- **Linear Search tetap bisa menang pada posisi paling awal.** Saat target ada di indeks `0` (`1990`), Linear Search selesai dalam `1` perbandingan (`97,2 ns`), sedangkan Interpolation Search memerlukan evaluasi batas dan rumus posisi (`3` perbandingan, `136,8 ns`).
- **Duplikasi tinggi memengaruhi indeks hasil.** Karena tahun `2026` muncul `279×` pada `n = 10.000`, Linear Search selalu berhenti di kemunculan pertama (`9721`), sedangkan Interpolation Search langsung mendarat di `9999`. Guard `arr[low] == arr[high]` dan casting `long` ditambahkan agar aman dari pembagian nol serta overflow.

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

## Tautan Dokumen & Demonstrasi

- **Laporan Lengkap:** [`docs/LAPORAN_TB_ALPRO_KELOMPOK_20.md`](docs/LAPORAN_TB_ALPRO_KELOMPOK_20.md) *(konversi PDF/DOCX: `[ISI LINK GOOGLE DRIVE]`)*
- **Google Colab:** `[ISI LINK COLAB SETELAH DIUNGGAH]`
- **Video Demonstrasi (≤ 5 menit):** `[ISI LINK YOUTUBE / GOOGLE DRIVE]`
- **Naskah Demo & Matriks Rubrik 100%:** [`docs/SKRIP_VIDEO_DAN_QA.md`](docs/SKRIP_VIDEO_DAN_QA.md) dan [`docs/MATRIKS_PENILAIAN_100.md`](docs/MATRIKS_PENILAIAN_100.md)

---

## Pembagian Kontribusi

| Anggota | Tanggung Jawab Utama |
|---|---|
| Anabela Salmaa Naifah (`202510370110295`) | `DataGenerator`, `DatasetHelper`, analisis dataset & distribusi tahun, BAB I–II laporan, segmen pembukaan & dataset pada video demo |
| Fajar Aisyah Al Kusuma (`202510370110236`) | `SelectionSort`, `ShellSort`, `BenchmarkRunner`, pengujian & ekspor CSV, struktur GitHub & Colab, segmen sorting & hasil benchmark pada video demo |
| Muhammad Razya Saleh (`202510370110298`) | `LinearSearch`, `InterpolationSearch`, `Metrics`, `Main`, pembuatan grafik, BAB IV–V & kesimpulan, segmen searching & penutup pada video demo |

*(Seluruh anggota memahami keseluruhan alur kode, metrik pengujian, dan analisis kompleksitas.)*

---

## Referensi

1. Panduan Tugas Besar Algoritma dan Pemrograman — Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching.
2. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 1 — Iterative Sorting (Bubble & Selection Sort)*. Informatics Laboratory, Universitas Muhammadiyah Malang.
3. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 2 — Insertion Sort & Shell Sort*. Informatics Laboratory, Universitas Muhammadiyah Malang.
4. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 4 — Linear Search, Binary Search, Interpolation Search*. Informatics Laboratory, Universitas Muhammadiyah Malang.
5. Hayatin, N. (2026). *Slide Perkuliahan W4 (Bubble & Selection Sort) dan W5 (Insertion & Shell Sort)*. Program Studi Informatika, Universitas Muhammadiyah Malang.
