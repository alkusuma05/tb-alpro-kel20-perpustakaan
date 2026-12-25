# Matriks Pemenuhan Komponen Penilaian 100%

Dokumen ini memetakan seluruh indikator penilaian pada **Panduan Tugas Besar Algoritma dan Pemrograman halaman 6** (total **100%**) serta catatan rubrik praktikum pada **Modul 1, Modul 2, dan Modul 4** ke artefak nyata di repositori **Kelompok 20 — Kelas E (`tb-alpro-kel20-perpustakaan`)**.

---

## 1. Tabel Pemetaan Rubrik Resmi Tugas Besar (Total 100%)

| Komponen Penilaian | Bobot | Indikator pada Panduan (hal. 6) | Bukti Pemenuhan di Proyek Kelompok 20 | Status |
|---|---:|---|---|---|
| **Implementasi program** | **25%** | Kebenaran sorting/searching, penggunaan array satu dimensi `int[]`, ketepatan hasil | • 9 file Java modular di `src/` tanpa `Arrays.sort()` / `Arrays.binarySearch()`<br>• Array satu dimensi `int[]` (`DataGenerator.java`, `studiKasus = 2`, `1990–2026`, `Random(42)`)<br>• `SelectionSort.java` (ascending/descending + trace, cek `minIdx != i`)<br>• `ShellSort.java` (gap `n/2 → 1` + trace, counter `while` eksplisit)<br>• `LinearSearch.java` & `InterpolationSearch.java` (guard `arr[low] == arr[high]` + `(long)` cast)<br>• `javac -encoding UTF-8 -Xlint:all`: **0 error, 0 warning**<br>• `Main --verify`: **10/10 lulus** (termasuk `n(n-1)/2` & *edge case*)<br>• Workflow otomatis `.github/workflows/ci.yml` | Lengkap (25/25) |
| **Pengujian eksperimen** | **20%** | Kelengkapan skenario, ketepatan pengukuran, konsistensi data | • Pembagian awalan `100`, `1.000`, `5.000`, `10.000` (`DatasetHelper.ambilAwalan`)<br>• **24 skenario sorting** (`2 × 4 × 3`: Random, Ascending, Descending) → `results/sorting_summary.csv` & `168` baris mentah `results/sorting_runs.csv`<br>• **32 skenario searching** (`2 × 4 × 4`: Awal, Tengah, Akhir, Tidak ditemukan `2030`) pada data urut & target identik → `results/searching_summary.csv` & `224` baris mentah `results/searching_runs.csv`<br>• `System.nanoTime()` terisolasi tanpa I/O, *warm-up* JVM, **7 pengulangan** (> minimal 5), reset array tiap run, `volatile blackhole`<br>• Batch `200×` panggilan untuk searching agar tahan resolusi clock OS<br>• Definisi konsisten penghitung perbandingan (`swap`/`shift`/`probe` dipisah)<br>• Uji tambahan `results/linear_random_vs_sorted.csv` | Lengkap (20/20) |
| **Analisis kompleksitas** | **20%** | Ketepatan analisis Big-O waktu dan ruang | • BAB II (`2.3–2.7`) & Tabel 2.1 selaras Modul 1, Modul 2, Modul 4, W4, W5:<br>  - Selection Sort: `O(n²)` best/avg/worst, `O(1)` space, tidak stabil<br>  - Shell Sort (`n/2`): `O(n log n)` best, bergantung gap avg, `O(n²)` worst, `O(1)` space, tidak stabil<br>  - Linear Search: `O(1)` best, `O(n)` avg/worst, `O(1)` space<br>  - Interpolation Search: `O(1)` best, `O(log log n)` avg (seragam), `O(n)` worst, `O(1)` space<br>• BAB IV (`4.6`, Tabel 4.4) membuktikan pertumbuhan rasio `10×` input (`1.000 → 10.000`): Selection `100,09×` cmp / `105,47×` waktu vs Shell `15,24×` cmp / `13,72×` waktu | Lengkap (20/20) |
| **Analisis hasil** | **15%** | Penjelasan hasil, grafik, perbedaan kinerja | • **4 grafik wajib** + **2 grafik pendukung** (300 DPI) di `charts/` dan sudah dicek visual tanpa label bertumpuk:<br>  1. `01_sorting_waktu_random.png`<br>  2. `02_sorting_perbandingan_random.png`<br>  3. `03_searching_waktu.png`<br>  4. `04_searching_perbandingan.png`<br>  5. `05_sorting_kondisi_asc_desc.png` (pendukung)<br>  6. `06_distribusi_tahun_terbit.png` (pendukung)<br>• BAB IV (`4.7–4.8`) membahas trade-off swap vs perbandingan, temuan *Shell Sort Descending* (`236,7 µs`) lebih cepat daripada *Random* (`710,7 µs`), kasus *Linear* menang di posisi `Awal`, efek duplikasi 37 tahun unik (`2026` muncul `279×` → indeks `9721` vs `9999`), serta keterbatasan noise OS/CPU secara jujur | Lengkap (15/15) |
| **Presentasi dan demonstrasi** | **20%** | Kemampuan menjelaskan dan mendemonstrasikan program (video ≤ 5 menit, semua anggota paham) | • Skrip produksi video lengkap target **04:40** di `docs/SKRIP_VIDEO_DAN_QA.md` (aman 20 detik di bawah batas 5 menit)<br>• Seluruh 3 anggota kebagian peran menjelaskan kode + hasil secara merata<br>• Mencakup 6 poin wajib demo Panduan: studi kasus/data, pembangkitan data, implementasi sorting, implementasi searching, hasil & perbandingan, pemahaman merata<br>• Bank 10 pertanyaan Q&A antisipasi dosen/asisten<br>• Menu interaktif `Main.java` (`0–5`) siap untuk demo langsung bila diminta | Siap direkam (20/20)* |
| **TOTAL** | **100%** | — | **Seluruh artefak teknis, laporan, grafik, Colab, GitHub, & skrip video selesai** | **100%** |

*\*Tinggal tahap eksekusi manusia: merekam video mengikuti `docs/SKRIP_VIDEO_DAN_QA.md`, mengunggah repo ke GitHub, mengonversi laporan ke PDF, lalu mengisi link final di `README.md`, Laporan, dan spreadsheet kelas.*

---

## 2. Checklist Dokumen Wajib yang Dikumpulkan (Panduan hal. 6)

| Dokumen / Luaran | Status | Lokasi |
|---|---|---|
| Source code Java Data Generator | Selesai | `src/DataGenerator.java` |
| Source code dua algoritma sorting (Selection & Shell) | Selesai | `src/SelectionSort.java`, `src/ShellSort.java` |
| Source code dua algoritma searching (Linear & Interpolation) | Selesai | `src/LinearSearch.java`, `src/InterpolationSearch.java` |
| Source code pengujian & pengukuran kinerja | Selesai | `src/BenchmarkRunner.java`, `src/DatasetHelper.java`, `src/Metrics.java`, `src/Main.java` |
| Tabel hasil eksperimen seluruh skenario (24 + 32) | Selesai | `results/sorting_summary.csv`, `results/searching_summary.csv`, Laporan Tabel 4.2 & 4.3 |
| Minimal 4 grafik perbandingan | Selesai (6 grafik) | `charts/01_*.png` s.d. `charts/06_*.png` |
| Laporan lengkap struktur akademik umum | Selesai (`.md`) | `docs/LAPORAN_TB_ALPRO_KELOMPOK_20.md` *(tinggal ekspor PDF/DOCX)* |
| Google Colab interaktif per sel dengan komentar jelas | Selesai | `notebooks/TB_Alpro_Kelompok20_Perpustakaan.ipynb` |
| Repositori GitHub rapi & siap push | Selesai lokal | Root `tb-alpro-kel20-perpustakaan/` + `docs/PANDUAN_GITHUB_DAN_COMMIT.md` |
| Video demonstrasi maksimal 5 menit | Naskah siap | `docs/SKRIP_VIDEO_DAN_QA.md` *(tinggal rekam & unggah)* |

---

## 3. Kesesuaian Tambahan dengan Rubrik Modul Praktikum

Modul 1 (hal. 17), Modul 2 (hal. 17), dan Modul 4 (hal. 22) memberi bobot besar pada **demo (80%)**, terutama akurasi output (`10%`), kebenaran implementasi (`40%`), dan **menjawab pertanyaan (`30%`)**. Pastikan ketiga anggota mencoba langsung:
1. Menjalankan `.\scripts\run.ps1` (menu `1`, `2`, `3`, `5`).
2. Menjelaskan minimal tiga baris penting ini tanpa membaca teks:
   - Alasan `if (minIdx != i)` pada `SelectionSort.java` (W4 hal. 28).
   - Alasan loop `while (j >= gap)` dipisah dari `if (arr[j - gap] > temp)` pada `ShellSort.java`.
   - Alasan `if (arr[low] == arr[high])` dan casting `(long)` pada `InterpolationSearch.java`.
3. Berlatih menjawab 10 pertanyaan pada `docs/SKRIP_VIDEO_DAN_QA.md` sebelum merekam video atau maju demo.

---

## 4. Checklist Final Sebelum Mengisi Spreadsheet Pengumpulan

- [ ] Seluruh nama dan NIM sudah dicek ulang: Anabela (`202510370110295`), Fajar (`202510370110236`), Razya (`202510370110298`).
- [ ] Laporan `LAPORAN_TB_ALPRO_KELOMPOK_20.md` sudah diberi logo UMM dan diekspor ke PDF (`Laporan_TB_Alpro_Kelompok20.pdf`).
- [ ] Repo GitHub sudah di-push, berstatus **Public**, dan tab **Actions** berwarna hijau.
- [ ] Notebook Colab sudah dibuka minimal satu kali dan di-set akses **Anyone with the link can view** (atau langsung lewat tautan `colab.research.google.com/github/...`).
- [ ] Durasi video final **≤ 05:00** (target `04:30–04:50`), suara jelas, layar tajam (`1080p`), semua placeholder `[ISI LINK ...]` di `README.md` dan Laporan sudah diganti.
- [ ] Tautan sudah dites buka di jendela *Incognito*.
