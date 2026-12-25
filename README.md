<p align="center">
  <img src="docs/assets/readme_banner.png" alt="Sorting & Searching Analytics — Kelompok 20 Perpustakaan" width="100%" />
</p>

<h1 align="center">Perpustakaan — Sorting & Searching Analytics</h1>

<p align="center">
  Implementasi manual dan analisis perbandingan <strong>Selection Sort</strong>, <strong>Shell Sort</strong>, <strong>Linear Search</strong>, dan <strong>Interpolation Search</strong><br/>
  menggunakan <strong>Java</strong> murni pada studi kasus <strong>Data Tahun Terbit Buku Perpustakaan (1990–2026)</strong> — Kelompok 20 Kelas E, Informatika UMM.
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-17%2B-0C2333?style=flat-square&logo=openjdk&logoColor=white" />
  <img alt="Dataset" src="https://img.shields.io/badge/Dataset-10.000%20Elemen-0F766E?style=flat-square" />
  <img alt="Unique" src="https://img.shields.io/badge/Tahun%20Unik-37%20Nilai-C87A54?style=flat-square" />
  <img alt="Speedup" src="https://img.shields.io/badge/Shell%20Speedup-52.4%C3%97-0F766E?style=flat-square" />
  <img alt="Verification" src="https://img.shields.io/badge/Verifikasi-10%2F10%20Lulus-0C2333?style=flat-square" />
  <a href="https://onlinegdb.com/0QxIC4G3Aq"><img alt="OnlineGDB" src="https://img.shields.io/badge/OnlineGDB-Live%20Demo-EA580C?style=flat-square" /></a>
  <a href="https://github.com/alkusuma05/tb-alpro-kel20-perpustakaan/actions"><img alt="CI" src="https://github.com/alkusuma05/tb-alpro-kel20-perpustakaan/actions/workflows/ci.yml/badge.svg?style=flat-square" /></a>
  <img alt="License" src="https://img.shields.io/badge/License-MIT-0C2333?style=flat-square" />
</p>

---

## Daftar Isi

- [1. Ringkasan Proyek & Identitas Kelompok](#1-ringkasan-proyek--identitas-kelompok)
- [2. Arsitektur Sistem & Alur Benchmark](#2-arsitektur-sistem--alur-benchmark)
- [3. Dataset & Analisis Duplikasi Tahun Terbit](#3-dataset--analisis-duplikasi-tahun-terbit)
- [4. Implementasi & Kompleksitas Keempat Algoritma](#4-implementasi--kompleksitas-keempat-algoritma)
- [5. Metodologi Pengukuran & Verifikasi Otomatis](#5-metodologi-pengukuran--verifikasi-otomatis)
- [6. Hasil Eksperimen Sorting (24 Skenario)](#6-hasil-eksperimen-sorting-24-skenario)
- [7. Hasil Eksperimen Searching (32 Skenario)](#7-hasil-eksperimen-searching-32-skenario)
- [8. Pembahasan Mendalam & Temuan Kunci](#8-pembahasan-mendalam--temuan-kunci)
- [9. Struktur Repositori](#9-struktur-repositori)
- [10. Cara Menjalankan & Reproduksi Eksperimen](#10-cara-menjalankan--reproduksi-eksperimen)
- [11. Dokumen, Tautan & Pembagian Kontribusi](#11-dokumen-tautan--pembagian-kontribusi)
- [12. Keterbatasan, Rencana Pengembangan & Referensi](#12-keterbatasan-rencana-pengembangan--referensi)

---

## 1. Ringkasan Proyek & Identitas Kelompok

Pada koleksi katalog perpustakaan, pengurutan dan pencarian berbasis **tahun terbit** terlihat sederhana ketika jumlah buku masih puluhan. Namun saat koleksi tumbuh ke ribuan hingga puluhan ribu data, selisih antara algoritma kuadratik `O(n²)` dan algoritma yang lebih adaptif langsung terasa. Proyek ini menguji dan membandingkan secara objektif empat algoritma inti dalam Java **tanpa fungsi sort/search bawaan** (`Arrays.sort()` / `Arrays.binarySearch()`).

| Atribut | Keterangan |
| :--- | :--- |
| **Mata Kuliah** | Algoritma dan Pemrograman (Semester 2026–2027) |
| **Program Studi / Institusi** | Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang |
| **Dosen Pengampu** | Nur Hayatin, S.ST., M.Kom., Ph.D. |
| **Kelompok / Kelas** | **Kelompok 20 — Kelas E** |
| **Anggota 1** | Anabela Salmaa Naifah (`202510370110295`) |
| **Anggota 2** | Fajar Aisyah Al Kusuma (`202510370110236`) |
| **Anggota 3** | Muhammad Razya Saleh (`202510370110298`) |
| **Studi Kasus Resmi** | **Perpustakaan** (`studiKasus = 2`), atribut `Tahun Terbit` (`1990–2026`, `Random(42)`) |
| **Algoritma Sorting** | *Selection Sort* dan *Shell Sort* (`gap = n/2, n/4, ..., 1`, *ascending*) |
| **Algoritma Searching** | *Linear Search* dan *Interpolation Search* (data terurut & target identik) |

### Ringkasan Angka Kunci (`n = 10.000`)

| Indikator Utama | Hasil Aktual | Catatan |
| :--- | :---: | :--- |
| **Kecepatan *Shell Sort* vs *Selection Sort*** | **52,4× lebih cepat** | `0,89 ms` vs `46,58 ms` (*Random*, rata-rata 7 *run*) |
| **Penghematan Perbandingan *Shell Sort*** | **271,8× lebih sedikit** | `183.923` vs `49.995.000` (`n(n-1)/2` eksak) |
| **Kecepatan *Interpolation* vs *Linear*** | **13,0× – 21,9× lebih cepat** | Posisi *Tengah* (`19,4×`), *Akhir* (`13,0×`), *Tidak ditemukan* (`21,9×`) |
| **Cakupan Pengujian & Verifikasi** | **56 skenario · 10/10 lulus** | 24 *sorting* + 32 *searching* + uji *edge case* & duplikasi |

---

## 2. Arsitektur Sistem & Alur Benchmark

Kode dipisahkan ke **9 kelas Java modular** di `src/` dengan komentar baris demi baris dalam Bahasa Indonesia. Untuk kebutuhan eksekusi instan 1 klik di *browser* (OnlineGDB), seluruh kelas juga dibundel ke satu file mandiri [`online_runner/Main.java`](online_runner/Main.java).

<p align="center">
  <img src="docs/assets/diagram_01_arsitektur.png" alt="Arsitektur Modular Kelas Java Kelompok 20" width="94%" /><br/>
  <sub><b>Gambar 1.</b> Diagram hubungan antar 9 kelas Java di dalam <code>src/</code>.</sub>
</p>

```mermaid
sequenceDiagram
    participant U as Pengguna / CLI
    participant M as Main.java
    participant D as DataGenerator & DatasetHelper
    participant B as BenchmarkRunner.java
    participant A as 4 Kelas Algoritma
    U->>M: Pilih menu 0-5 (atau --verify / --benchmark)
    M->>D: Bangkitkan 10.000 Tahun Terbit (Random 42)
    M->>B: Jalankan warm-up JVM & skenario pengujian
    B->>A: Eksekusi manual (timer System.nanoTime() terisolasi)
    A-->>B: SortResult / SearchResult (cmp, swap/shift, probe, ns)
    B-->>M: Validasi 10/10, ringkasan konsol & ekspor CSV
```

| File Kelas | Tanggung Jawab Utama |
| :--- | :--- |
| [`DataGenerator.java`](src/DataGenerator.java) | Pembangkit 10.000 data `int[]` (`studiKasus = 2`, `1990–2026`, `Random(42)`), cetak 20 data awal + min/max, ekspor CSV |
| [`DatasetHelper.java`](src/DatasetHelper.java) | Potong awalan `100/1.000/5.000/10.000`, salin/balik *array*, cek urutan & *multiset*, statistik frekuensi 37 tahun |
| [`Metrics.java`](src/Metrics.java) | Kontrak immutable `SortResult`, `SearchResult` (memisah `comparisons` & `probes`), dan `TimingStats` |
| [`SelectionSort.java`](src/SelectionSort.java) | *Ascending*, *descending* (cek `minIdx != i` sesuai slide W4 hal. 28), dan *trace* per *pass* |
| [`ShellSort.java`](src/ShellSort.java) | *Gap* standar `n/2 → 1` (Modul 2 & W5) dengan *while* eksplisit agar perbandingan gagal tetap terhitung |
| [`LinearSearch.java`](src/LinearSearch.java) | Pencarian sekuensial dari indeks `0` (berhenti di kemunculan pertama) + *trace* langkah |
| [`InterpolationSearch.java`](src/InterpolationSearch.java) | Rumus interpolasi aman (`long` cast anti-*overflow*, *guard* `arr[low] == arr[high]`) + *trace* *probe* |
| [`BenchmarkRunner.java`](src/BenchmarkRunner.java) | *Warm-up* JVM, 24 + 32 skenario (`7 run`, *batch* `200×` *searching*), *blackhole* `volatile`, validasi `10/10`, ekspor CSV |
| [`Main.java`](src/Main.java) | Antarmuka menu interaktif `0–5` sekaligus dukungan *flag* `--generate`, `--verify`, dan `--benchmark` |

---

## 3. Dataset & Analisis Duplikasi Tahun Terbit

Dataset utama dibangkitkan dengan kode persis mengikuti **Panduan Tugas Besar halaman 3–4** (`Random(42)` sehingga identik di komputer mana pun).

- **20 data pertama (`data/tahun_terbit_10000.csv`):**  
  `2004 2004 1992 2000 2001 1998 2001 2004 2010 1990 2017 2011 2014 2008 2001 1999 2020 2004 2018 1991`
- **Rentang aturan & aktual:** `1990` sampai `2026` (**37 nilai bulat unik** → rata-rata **270,3 buku/tahun**).
- **Tahun paling jarang / paling sering muncul:** `1996` (**233 buku**) dan `2024` (**327 buku**); tahun `2026` muncul **279 kali**.

<p align="center">
  <img src="charts/06_distribusi_tahun_terbit.png" alt="Distribusi Frekuensi Data Tahun Terbit Buku" width="95%" /><br/>
  <sub><b>Gambar 2.</b> Sebaran 37 tahun terbit pada 10.000 data mendekati seragam, tetapi memiliki duplikasi tinggi (~270 data/tahun).</sub>
</p>

### Statistik Subset & Nilai Target Eksplisit (`results/dataset_stats.csv`)

| Ukuran (`n`) | Min | Max | Nilai Unik | Target Awal | Target Tengah | Target Akhir | Tidak Ditemukan | Duplikat Tahun Akhir |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| `100` | 1990 | 2026 | **32** | `1990` | `2010` | `2026` | `2030` | 4× |
| `1.000` | 1990 | 2026 | **37** | `1990` | `2010` | `2026` | `2030` | 27× |
| `5.000` | 1990 | 2026 | **37** | `1990` | `2008` | `2026` | `2030` | 131× |
| `10.000` | 1990 | 2026 | **37** | `1990` | `2008` | `2026` | `2030` | 279× |

> **Implikasi Domain:** Karena hanya ada 37 nilai unik, subarray *Interpolation Search* sangat sering memiliki `arr[low] == arr[high]`. Tanpa *guard* khusus, rumus pembagian akan memicu `ArithmeticException: / by zero`.

---

## 4. Implementasi & Kompleksitas Keempat Algoritma

| Algoritma | Kategori | Prasyarat Urut | Best Case | Average Case | Worst Case | Space | Stabil |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Selection Sort** | Sorting | Tidak | `O(n²)` | `O(n²)` | `O(n²)` | `O(1)` | Tidak |
| **Shell Sort** (`gap = n/2`) | Sorting | Tidak | `O(n log n)` | Bergantung *gap* | `O(n²)` | `O(1)` | Tidak |
| **Linear Search** | Searching | Tidak | `O(1)` | `O(n)` | `O(n)` | `O(1)` | — |
| **Interpolation Search** | Searching | Ya (*ascending*) | `O(1)` | `O(log log n)`* | `O(n)` | `O(1)` | — |

<sub><i>*Berlaku untuk data terurut dengan sebaran seragam (Modul 4, hal. 15). Seluruh kompleksitas mengikuti Modul 1, Modul 2, Modul 4, serta slide W4–W5 Informatika UMM.</i></sub>

### Keputusan Rekayasa Penting di Kode

```java
// src/ShellSort.java — pemisahan cek batas indeks dan perbandingan nilai
while (j >= gap) {
    comparisons++; // perbandingan yang gagal (false) tetap dihitung 1 kali
    if (arr[j - gap] > temp) {
        arr[j] = arr[j - gap];
        shifts++;
        j -= gap;
    } else {
        break;
    }
}

// src/InterpolationSearch.java — guard anti bagi-nol & cast long anti overflow
if (arr[low] == arr[high]) {
    comparisons++;
    if (arr[low] == target) foundIndex = low;
    break;
}
int pos = low + (int) (((long) (target - arr[low]) * (high - low)) / (arr[high] - arr[low]));
```

---

## 5. Metodologi Pengukuran & Verifikasi Otomatis

<p align="center">
  <img src="docs/assets/diagram_02_alur_benchmark.png" alt="Alur Pengukuran Kinerja Benchmark" width="95%" /><br/>
  <sub><b>Gambar 3.</b> Zona timer <code>System.nanoTime()</code> hanya mengapit eksekusi inti algoritma tanpa I/O atau kloning array.</sub>
</p>

| Protokol | Implementasi |
| :--- | :--- |
| **Lingkungan Uji** | Intel Core i5-1235U (10C/12T), RAM 7,7 GB, Windows 11, OpenJDK 25.0.2 |
| **Pengulangan** | **7 *run*** resmi per skenario (melampaui batas minimal 5 *run* pada Panduan) |
| **Presisi *Searching*** | *Batch* **`200×` panggilan** per *run* lalu dibagi `200` agar tahan resolusi *clock* OS |
| **Kontrol JVM** | *Warm-up* (4× *sort* + 300× *search*), reset *array* tiap *run*, `volatile long blackhole` |
| **Verifikasi (`--verify`)** | **10/10 lulus** — `n(n-1)/2` eksak, *multiset* identik, *edge case* kosong / 1 elemen / semua sama / di luar rentang |

---

## 6. Hasil Eksperimen Sorting (24 Skenario)

<table>
  <tr>
    <td width="50%" align="center">
      <img src="charts/01_sorting_waktu_random.png" alt="Perbandingan Waktu Eksekusi Sorting" width="100%" /><br/>
      <sub><b>Gambar 4.</b> Waktu eksekusi <i>Random</i> dalam skala linear (ms) dan logaritmik (µs).</sub>
    </td>
    <td width="50%" align="center">
      <img src="charts/02_sorting_perbandingan_random.png" alt="Perbandingan Jumlah Perbandingan Sorting" width="100%" /><br/>
      <sub><b>Gambar 5.</b> Jumlah perbandingan elemen &amp; rasio penghematan <i>Shell Sort</i> (6,1× → 271,8×).</sub>
    </td>
  </tr>
</table>

<p align="center">
  <img src="charts/05_sorting_kondisi_asc_desc.png" alt="Pengaruh Kondisi Awal Data Sorting" width="95%" /><br/>
  <sub><b>Gambar 6.</b> Pengaruh kondisi awal <i>Random</i>, <i>Ascending</i>, dan <i>Descending</i>. Ketiga garis <i>Selection Sort</i> berhimpit di kanan karena perbandingannya selalu <code>n(n-1)/2</code>.</sub>
</p>

### Rasio Pertumbuhan Saat Ukuran Data Naik 10× (*Random*)

| Algoritma | Rentang `n` | Rasio Waktu | Rasio Perbandingan | Harapan Teori |
| :--- | :---: | :---: | :---: | :---: |
| **Selection Sort** | `100 → 1.000` | **99,53×** | **100,91×** | `≈ 100×` (`O(n²)`) |
| **Selection Sort** | `1.000 → 10.000` | 65,92×* | **100,09×** | `≈ 100×` (`O(n²)`) |
| **Shell Sort** | `100 → 1.000` | 40,12× | 14,94× | `< 100×` |
| **Shell Sort** | `1.000 → 10.000` | **14,37×** | **15,24×** | `< 100×` |

<sub><i>*Fluktuasi waktu disebabkan penjadwalan CPU dan JIT JVM; jumlah perbandingan tetap deterministik.</i></sub>

<details>
  <summary><b>Lihat Tabel Lengkap 24 Skenario Sorting (<code>results/sorting_summary.csv</code>)</b></summary>

| Algoritma | `n` | Kondisi | Rata-rata (ns) | Std. Dev. (ns) | Perbandingan | Swap / Shift | Valid |
| :--- | ---: | :---: | ---: | ---: | ---: | ---: | :---: |
| Selection Sort | 100 | Random | 7.100,0 | 1.885,3 | 4.950 | 92 swap | YA |
| Selection Sort | 100 | Ascending | 8.042,9 | 388,6 | 4.950 | 0 swap | YA |
| Selection Sort | 100 | Descending | 6.214,3 | 3.384,2 | 4.950 | 66 swap | YA |
| Selection Sort | 1.000 | Random | 706.685,7 | 44.618,1 | 499.500 | 971 swap | YA |
| Selection Sort | 1.000 | Ascending | 474.028,6 | 109.181,8 | 499.500 | 0 swap | YA |
| Selection Sort | 1.000 | Descending | 671.585,7 | 9.349,3 | 499.500 | 671 swap | YA |
| Selection Sort | 5.000 | Random | 14.147.342,9 | 1.087.712,1 | 12.497.500 | 4.866 swap | YA |
| Selection Sort | 5.000 | Ascending | 15.989.100,0 | 2.157.622,4 | 12.497.500 | 0 swap | YA |
| Selection Sort | 5.000 | Descending | 13.759.657,1 | 1.621.735,7 | 12.497.500 | 3.236 swap | YA |
| Selection Sort | 10.000 | Random | 46.583.728,6 | 12.377.686,9 | 49.995.000 | 9.719 swap | YA |
| Selection Sort | 10.000 | Ascending | 44.018.871,4 | 3.201.379,7 | 49.995.000 | 0 swap | YA |
| Selection Sort | 10.000 | Descending | 47.360.600,0 | 7.040.211,9 | 49.995.000 | 7.101 swap | YA |
| Shell Sort | 100 | Random | 1.542,9 | 503,9 | 808 | 348 shift | YA |
| Shell Sort | 100 | Ascending | 842,9 | 206,0 | 503 | 0 shift | YA |
| Shell Sort | 100 | Descending | 2.214,3 | 390,7 | 642 | 234 shift | YA |
| Shell Sort | 1.000 | Random | 61.900,0 | 13.669,8 | 12.070 | 4.556 shift | YA |
| Shell Sort | 1.000 | Ascending | 51.800,0 | 102.829,7 | 8.006 | 0 shift | YA |
| Shell Sort | 1.000 | Descending | 16.200,0 | 671,9 | 10.007 | 2.972 shift | YA |
| Shell Sort | 5.000 | Random | 384.342,9 | 11.425,5 | 82.172 | 29.522 shift | YA |
| Shell Sort | 5.000 | Ascending | 115.885,7 | 31.159,6 | 55.005 | 0 shift | YA |
| Shell Sort | 5.000 | Descending | 207.585,7 | 267.737,8 | 65.298 | 15.158 shift | YA |
| Shell Sort | 10.000 | Random | 889.657,1 | 70.551,9 | 183.923 | 68.618 shift | YA |
| Shell Sort | 10.000 | Ascending | 128.085,7 | 2.726,3 | 120.005 | 0 shift | YA |
| Shell Sort | 10.000 | Descending | 207.742,9 | 47.894,0 | 140.899 | 30.622 shift | YA |

</details>

---

## 7. Hasil Eksperimen Searching (32 Skenario)

<table>
  <tr>
    <td width="50%" align="center">
      <img src="charts/03_searching_waktu.png" alt="Perbandingan Waktu Eksekusi Searching" width="100%" /><br/>
      <sub><b>Gambar 7.</b> Waktu eksekusi (ns) untuk 4 posisi target pada data terurut identik.</sub>
    </td>
    <td width="50%" align="center">
      <img src="charts/04_searching_perbandingan.png" alt="Perbandingan Jumlah Perbandingan Searching" width="100%" /><br/>
      <sub><b>Gambar 8.</b> Jumlah perbandingan <i>Linear</i> (naik linear) vs <i>Interpolation</i> (2–6 perbandingan).</sub>
    </td>
  </tr>
</table>

### Uji Tambahan: *Linear Search* pada Data Acak vs Terurut (`n = 10.000`)

| Posisi Target | Target | Indeks (*Random*) | Cmp (*Random*) | Indeks (*Sorted*) | Cmp (*Sorted*) |
| :--- | :---: | :---: | ---: | :---: | ---: |
| **Awal** | `1990` | `9` | 10 | `0` | 1 |
| **Tengah** | `2008` | `13` | 14 | `4782` | 4.783 |
| **Akhir** | `2026` | `21` | 22 | `9721` | 9.722 |
| **Tidak ditemukan** | `2030` | `-1` | 10.000 | `-1` | 10.000 |

<sub><i>Sumber: <code>results/linear_random_vs_sorted.csv</code>. Tahun <code>2026</code> kebetulan sudah muncul di indeks <code>21</code> pada array acak—membuktikan kenapa perbandingan adil dengan Interpolation Search wajib memakai array terurut yang sama.</i></sub>

<details>
  <summary><b>Lihat Tabel Lengkap 32 Skenario Searching (<code>results/searching_summary.csv</code>)</b></summary>

| Algoritma | `n` | Posisi Target | Target | Indeks Temu | Indeks Pertama | Duplikat | Rata-rata (ns) | Std. Dev. (ns) | Perbandingan | Probe | Valid |
| :--- | ---: | :--- | :---: | :---: | :---: | ---: | ---: | ---: | ---: | :---: | :---: |
| Linear Search | 100 | Awal | `1990` | `0` | `0` | 3 | 216,2 | 44,4 | 1 | 0 | YA |
| Linear Search | 100 | Tengah | `2010` | `46` | `46` | 6 | 574,6 | 109,2 | 47 | 0 | YA |
| Linear Search | 100 | Akhir | `2026` | `96` | `96` | 4 | 1.273,9 | 733,4 | 97 | 0 | YA |
| Linear Search | 100 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 759,0 | 708,9 | 100 | 0 | YA |
| Interpolation Search | 100 | Awal | `1990` | `0` | `0` | 3 | 200,5 | 26,8 | 3 | 1 | YA |
| Interpolation Search | 100 | Tengah | `2010` | `49` | `46` | 6 | 208,4 | 7,7 | 6 | 2 | YA |
| Interpolation Search | 100 | Akhir | `2026` | `99` | `96` | 4 | 186,1 | 3,6 | 3 | 1 | YA |
| Interpolation Search | 100 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 174,5 | 4,2 | 2 | 0 | YA |
| Linear Search | 1.000 | Awal | `1990` | `0` | `0` | 28 | 111,3 | 5,3 | 1 | 0 | YA |
| Linear Search | 1.000 | Tengah | `2010` | `495` | `495` | 40 | 2.398,4 | 634,5 | 496 | 0 | YA |
| Linear Search | 1.000 | Akhir | `2026` | `973` | `973` | 27 | 1.796,6 | 2.029,9 | 974 | 0 | YA |
| Linear Search | 1.000 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 483,6 | 109,4 | 1.000 | 0 | YA |
| Interpolation Search | 1.000 | Awal | `1990` | `0` | `0` | 28 | 228,7 | 125,1 | 3 | 1 | YA |
| Interpolation Search | 1.000 | Tengah | `2010` | `527` | `495` | 40 | 200,0 | 7,7 | 6 | 2 | YA |
| Interpolation Search | 1.000 | Akhir | `2026` | `999` | `973` | 27 | 164,0 | 13,8 | 3 | 1 | YA |
| Interpolation Search | 1.000 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 164,4 | 3,7 | 2 | 0 | YA |
| Linear Search | 5.000 | Awal | `1990` | `0` | `0` | 134 | 122,1 | 2,0 | 1 | 0 | YA |
| Linear Search | 5.000 | Tengah | `2008` | `2365` | `2365` | 146 | 1.135,9 | 58,7 | 2.366 | 0 | YA |
| Linear Search | 5.000 | Akhir | `2026` | `4869` | `4869` | 131 | 2.229,1 | 55,6 | 4.870 | 0 | YA |
| Linear Search | 5.000 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 2.285,2 | 60,7 | 5.000 | 0 | YA |
| Interpolation Search | 5.000 | Awal | `1990` | `0` | `0` | 134 | 162,9 | 6,4 | 3 | 1 | YA |
| Interpolation Search | 5.000 | Tengah | `2008` | `2499` | `2365` | 146 | 172,5 | 25,7 | 3 | 1 | YA |
| Interpolation Search | 5.000 | Akhir | `2026` | `4999` | `4869` | 131 | 158,9 | 4,7 | 3 | 1 | YA |
| Interpolation Search | 5.000 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 158,6 | 5,9 | 2 | 0 | YA |
| Linear Search | 10.000 | Awal | `1990` | `0` | `0` | 272 | 156,4 | 3,9 | 1 | 0 | YA |
| Linear Search | 10.000 | Tengah | `2008` | `4782` | `4782` | 271 | 2.054,1 | 462,3 | 4.783 | 0 | YA |
| Linear Search | 10.000 | Akhir | `2026` | `9721` | `9721` | 279 | 2.640,4 | 484,5 | 9.722 | 0 | YA |
| Linear Search | 10.000 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 3.492,6 | 937,6 | 10.000 | 0 | YA |
| Interpolation Search | 10.000 | Awal | `1990` | `0` | `0` | 272 | 106,6 | 3,0 | 3 | 1 | YA |
| Interpolation Search | 10.000 | Tengah | `2008` | `4999` | `4782` | 271 | 105,9 | 2,7 | 3 | 1 | YA |
| Interpolation Search | 10.000 | Akhir | `2026` | `9999` | `9721` | 279 | 203,7 | 122,2 | 3 | 1 | YA |
| Interpolation Search | 10.000 | Tidak ditemukan | `2030` | `-1` | `-1` | 0 | 159,4 | 5,5 | 2 | 0 | YA |

</details>

---

## 8. Pembahasan Mendalam & Temuan Kunci

1. **Trade-off perbandingan vs tulis memori pada *sorting*:** di `n = 10.000` *Random*, *Shell Sort* **52,4× lebih cepat** (`0,89 ms` vs `46,58 ms`) dan menekan perbandingan **271,8×** (`183.923` vs `49.995.000`). *Selection Sort* hanya unggul pada jumlah *swap* (`9.719` vs `68.618` *shift* milik *Shell Sort*).
2. **Waktu *Selection Sort* nyaris konstan antar kondisi awal:** di `n = 10.000`, ketiganya berada di kisaran `44,02–47,36 ms` meski *swap* turun dari `9.719` menjadi `0`, karena biaya terbesar habis di `49.995.000` perbandingan.
3. ***Shell Sort* kondisi *Descending* lebih cepat daripada *Random*:** di `n = 10.000`, *Descending* (`207,7 µs`, `140.899` cmp, `30.622` *shift*) selesai **~4,3× lebih cepat** daripada *Random* (`889,7 µs`, `183.923` cmp, `68.618` *shift*), sebab *gap* pertama (`5.000`) langsung memindahkan blok besar mendekati posisi akhirnya.
4. **Posisi *Awal* (`1990`, indeks `0`):** secara algoritmik *Linear Search* tetap melakukan perbandingan paling sedikit (**`1` cmp** vs **`3` cmp** milik *Interpolation Search* karena cek batas dan rumus posisi). Perbedaan waktu skala ratusan nanodetik (`156,4 ns` vs `106,6 ns`) dipengaruhi *jitter* pengukuran mikro pada CPU.
5. **Efek duplikasi `279×` pada tahun `2026`:** *Linear Search* berhenti di kemunculan pertama (`indeks 9721`), sedangkan *Interpolation Search* langsung melompat ke `indeks 9999`. Jika sistem perpustakaan harus menampilkan seluruh buku terbitan `2026`, hasil *Interpolation Search* cukup diperluas ke kiri dan ke kanan sampai nilainya berubah.

---

## 9. Struktur Repositori

```text
tb-alpro-kel20-perpustakaan/
├── .github/
│   └── workflows/
│       └── ci.yml                       # Compile check & Main --verify otomatis (JDK 17)
├── src/                                 # Kode Java modular (komentar Bahasa Indonesia lengkap)
│   ├── DataGenerator.java               # Pembangkit 10.000 data Tahun Terbit (Random(42))
│   ├── DatasetHelper.java               # Slice, salin/balik array, cek multiset, statistik
│   ├── Metrics.java                     # SortResult, SearchResult & TimingStats
│   ├── SelectionSort.java               # Implementasi manual + trace per pass
│   ├── ShellSort.java                   # Gap n/2 -> 1 manual + trace per gap
│   ├── LinearSearch.java                # Pencarian berurutan + trace langkah
│   ├── InterpolationSearch.java         # Guard duplikat & cast long + trace probe
│   ├── BenchmarkRunner.java             # Warm-up, 24+32 skenario (7 run), ekspor CSV
│   └── Main.java                        # Menu interaktif (0-5) & flag CLI
├── online_runner/
│   └── Main.java                        # Versi gabungan 1 file siap tempel ke OnlineGDB
├── scripts/
│   ├── generate_charts.py               # Generator 6 grafik berwarna 300 DPI dari CSV
│   ├── run.ps1                          # Skrip compile & run Windows PowerShell
│   └── run.sh                           # Skrip compile & run Linux/macOS
├── data/
│   └── tahun_terbit_10000.csv           # Dataset 10.000 baris (Random(42))
├── results/
│   ├── dataset_stats.csv                # Ukuran, min, max, unik & target eksplisit
│   ├── distribusi_tahun_10000.csv       # Frekuensi 37 tahun (1990-2026)
│   ├── sorting_runs.csv                 # Log mentah 168 baris run sorting
│   ├── sorting_summary.csv              # Ringkasan 24 skenario sorting
│   ├── searching_runs.csv               # Log mentah 224 baris run searching
│   ├── searching_summary.csv            # Ringkasan 32 skenario searching
│   └── linear_random_vs_sorted.csv      # Uji tambahan Linear acak vs terurut
├── charts/                              # 6 grafik berwarna 300 DPI
├── docs/
│   ├── assets/                          # Banner README & 2 diagram arsitektur/alur
│   ├── Laporan_TB_Alpro_Kelompok20.docx # Laporan formal A4 (TNR, margin 4-4-3-3)
│   └── Laporan_TB_Alpro_Kelompok20.pdf  # Laporan PDF siap kumpul (30 halaman)
├── .gitignore
├── LICENSE                              # Lisensi MIT
└── README.md
```

---

## 10. Cara Menjalankan & Reproduksi Eksperimen

### Opsi A — OnlineGDB (1 Klik Langsung Run di Browser)
1. Buka tautan **[onlinegdb.com/0QxIC4G3Aq](https://onlinegdb.com/0QxIC4G3Aq)** — kode lengkap sudah terpasang dan siap langsung diklik **Run**.
2. *(Alternatif)* Jika ingin menjalankan salinan baru dari awal, buka [onlinegdb.com/online_java_compiler](https://www.onlinegdb.com/online_java_compiler), hapus kode bawaan, lalu salin seluruh isi [`online_runner/Main.java`](online_runner/Main.java).
3. Ketik menu `0–5` di konsol bawah *(jika dijalankan pada sandbox tanpa STDIN, program otomatis menjalankan ringkasan, verifikasi `10/10`, dan seluruh tabel benchmark)*.

### Opsi B — Terminal Lokal (Java JDK 17+)
```bash
git clone https://github.com/alkusuma05/tb-alpro-kel20-perpustakaan.git
cd tb-alpro-kel20-perpustakaan

javac -encoding UTF-8 -Xlint:all -d out src/*.java
java -cp out Main               # Menu interaktif (0-5)
java -cp out Main --verify      # Cek 10/10 validasi otomatis & edge case
java -cp out Main --benchmark   # Jalankan 24 + 32 skenario & tulis ulang CSV
```

<details>
  <summary><b>Opsi C — Skrip Bantu Otomatis (Windows PowerShell & Linux/macOS)</b></summary>

```powershell
# Windows PowerShell (otomatis mendeteksi JDK di PATH atau ~/.jdks/)
.\scripts\run.ps1
.\scripts\run.ps1 --verify
.\scripts\run.ps1 --benchmark
```

```bash
# Linux / macOS
chmod +x scripts/run.sh
./scripts/run.sh --benchmark
```

Untuk membuat ulang seluruh 6 grafik PNG 300 DPI dari CSV terbaru:
```bash
python scripts/generate_charts.py
```
</details>

---

## 11. Dokumen, Tautan & Pembagian Kontribusi

- **Repositori GitHub:** [github.com/alkusuma05/tb-alpro-kel20-perpustakaan](https://github.com/alkusuma05/tb-alpro-kel20-perpustakaan)
- **Laporan Resmi PDF (30 hal., A4 4-4-3-3):** [`docs/Laporan_TB_Alpro_Kelompok20.pdf`](docs/Laporan_TB_Alpro_Kelompok20.pdf)
- **Laporan DOCX (editable):** [`docs/Laporan_TB_Alpro_Kelompok20.docx`](docs/Laporan_TB_Alpro_Kelompok20.docx)
- **Link OnlineGDB (langsung Run):** [https://onlinegdb.com/0QxIC4G3Aq](https://onlinegdb.com/0QxIC4G3Aq)
- **Link Video Demonstrasi (≤ 5 menit):** `[ISI LINK YOUTUBE / GOOGLE DRIVE]`

| Anggota | NIM | Tanggung Jawab Utama |
| :--- | :---: | :--- |
| **Anabela Salmaa Naifah** | `202510370110295` | `DataGenerator`, `DatasetHelper`, statistik distribusi 37 tahun, Bab I–II laporan |
| **Fajar Aisyah Al Kusuma** | `202510370110236` | `SelectionSort`, `ShellSort`, `BenchmarkRunner`, ekspor CSV, GitHub & CI |
| **Muhammad Razya Saleh** | `202510370110298` | `LinearSearch`, `InterpolationSearch`, `Metrics`, `Main`, pembuatan grafik, Bab IV–V |

*(Seluruh anggota memahami keseluruhan alur kode, metrik pengujian, dan analisis kompleksitas.)*

---

## 12. Keterbatasan, Rencana Pengembangan & Referensi

### Keterbatasan
- Pengukuran skala mikro pada sistem operasi desktop dipengaruhi *jitter* penjadwalan CPU, optimasi JIT, dan perpindahan *thread* antar *core* performa/efisiensi.
- Dataset uji dibangkitkan seragam buatan hingga `10.000` elemen; data perpustakaan nyata sering menumpuk pada tahun terbit terbaru (*skewed*).

### Rencana Pengembangan
- Membandingkan urutan *gap* **Knuth** (`3k + 1`) dan **Ciura** pada *Shell Sort* untuk menekan perbandingan kondisi *Random*.
- Menguji degradasi *Interpolation Search* vs *Binary Search* pada dataset *skewed*.
- Memperluas atribut menjadi objek `Buku` lengkap (judul, pengarang, ISBN, tahun) beserta penelusuran kiri-kanan untuk menampilkan seluruh buku tahun duplikat.

### Referensi & Lisensi
1. Tim Dosen Algoritma dan Pemrograman. (2026). *Panduan Tugas Besar: Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching*. Universitas Muhammadiyah Malang.
2. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 1 (Iterative Sorting), Modul 2 (Insertion & Shell Sort), dan Modul 4 (Linear, Binary, Interpolation Search)*. Informatics Laboratory, Universitas Muhammadiyah Malang.
3. Hayatin, N. (2026). *Slide Perkuliahan W4 & W5 Algoritma dan Pemrograman*. Universitas Muhammadiyah Malang.
4. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.). MIT Press.
5. Proyek ini dirilis di bawah lisensi **[MIT License](LICENSE)**.
