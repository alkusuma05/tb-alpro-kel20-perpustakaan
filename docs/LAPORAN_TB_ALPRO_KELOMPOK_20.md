# LAPORAN TUGAS BESAR ALGORITMA DAN PEMROGRAMAN

## Implementasi dan Analisis Perbandingan Algoritma *Selection Sort*, *Shell Sort*, *Linear Search*, dan *Interpolation Search* pada Studi Kasus Data Tahun Terbit Buku Perpustakaan

*(Kelompok 20 — Kelas E)*

---

**Disusun untuk Memenuhi Tugas Besar Mata Kuliah Algoritma dan Pemrograman**  
**Dosen Pengampu:** Nur Hayatin, S.ST., M.Kom., Ph.D.

`[Tempat Logo Universitas Muhammadiyah Malang]`

**Disusun oleh:**

| No | Nama Lengkap | NIM | Kelas |
|---:|---|---|---|
| 1 | Anabela Salmaa Naifah | 202510370110295 | E |
| 2 | Fajar Aisyah Al Kusuma | 202510370110236 | E |
| 3 | Muhammad Razya Saleh | 202510370110298 | E |

**Program Studi Informatika**  
**Fakultas Teknik**  
**Universitas Muhammadiyah Malang**  
**2026 / 2027**

---

## Kata Pengantar

Puji syukur ke hadirat Allah SWT atas rahmat dan kemudahan yang diberikan sehingga kelompok kami dapat menyelesaikan Tugas Besar mata kuliah Algoritma dan Pemrograman ini tepat waktu. Laporan ini disusun untuk mendokumentasikan proses perancangan, implementasi program Java, pengujian eksperimen, serta analisis kinerja dua algoritma pengurutan (*Selection Sort* dan *Shell Sort*) dan dua algoritma pencarian (*Linear Search* dan *Interpolation Search*) pada studi kasus data **Tahun Terbit buku perpustakaan**.

Penyusunan laporan dan kode program mengacu pada Panduan Tugas Besar, Modul 1, Modul 2, Modul 4, serta materi perkuliahan W4 dan W5 di Program Studi Informatika Universitas Muhammadiyah Malang. Kami mengucapkan terima kasih kepada Ibu Nur Hayatin, S.ST., M.Kom., Ph.D. selaku dosen pengampu serta tim asisten laboratorium atas arahan dan bahan ajar yang menjadi acuan utama pengerjaan tugas ini.

Kami menyadari masih ada ruang perbaikan, baik dari sisi variasi distribusi dataset maupun skala pengujian. Oleh karena itu, kritik dan saran yang membangun sangat kami harapkan untuk pembelajaran pada materi algoritma selanjutnya.

Malang, Desember 2026  
**Kelompok 20 — Kelas E**

---

## Daftar Isi

- [Kata Pengantar](#kata-pengantar)
- [Daftar Tabel](#daftar-tabel)
- [Daftar Gambar](#daftar-gambar)
- [BAB I Pendahuluan](#bab-i-pendahuluan)
  - [1.1 Latar Belakang](#11-latar-belakang)
  - [1.2 Rumusan Masalah](#12-rumusan-masalah)
  - [1.3 Tujuan](#13-tujuan)
  - [1.4 Batasan Masalah](#14-batasan-masalah)
  - [1.5 Sistematika Penulisan](#15-sistematika-penulisan)
- [BAB II Tinjauan Pustaka](#bab-ii-tinjauan-pustaka)
  - [2.1 Konsep Dasar Sorting, Searching, dan Notasi Big-O](#21-konsep-dasar-sorting-searching-dan-notasi-big-o)
  - [2.2 Studi Kasus Perpustakaan dan Karakter Data Tahun Terbit](#22-studi-kasus-perpustakaan-dan-karakter-data-tahun-terbit)
  - [2.3 Selection Sort](#23-selection-sort)
  - [2.4 Shell Sort](#24-shell-sort)
  - [2.5 Linear Search](#25-linear-search)
  - [2.6 Interpolation Search](#26-interpolation-search)
  - [2.7 Perbandingan Teoretis Keempat Algoritma](#27-perbandingan-teoretis-keempat-algoritma)
- [BAB III Metodologi dan Perancangan Sistem](#bab-iii-metodologi-dan-perancangan-sistem)
  - [3.1 Lingkungan Pengembangan](#31-lingkungan-pengembangan)
  - [3.2 Pembangkitan dan Pembagian Dataset](#32-pembangkitan-dan-pembagian-dataset)
  - [3.3 Arsitektur Kode Java Modular](#33-arsitektur-kode-java-modular)
  - [3.4 Pseudocode dan Alur Logika Algoritma](#34-pseudocode-dan-alur-logika-algoritma)
  - [3.5 Skenario Eksperimen](#35-skenario-eksperimen)
  - [3.6 Metode Pengukuran Kinerja dan Validasi](#36-metode-pengukuran-kinerja-dan-validasi)
- [BAB IV Implementasi, Hasil Eksperimen, dan Pembahasan](#bab-iv-implementasi-hasil-eksperimen-dan-pembahasan)
  - [4.1 Ringkasan Implementasi Program](#41-ringkasan-implementasi-program)
  - [4.2 Verifikasi Dataset dan Kebenaran Program](#42-verifikasi-dataset-dan-kebenaran-program)
  - [4.3 Hasil Eksperimen Sorting](#43-hasil-eksperimen-sorting)
  - [4.4 Hasil Eksperimen Searching](#44-hasil-eksperimen-searching)
  - [4.5 Grafik Perbandingan](#45-grafik-perbandingan)
  - [4.6 Analisis Kompleksitas Aktual vs Teoretis](#46-analisis-kompleksitas-aktual-vs-teoretis)
  - [4.7 Pembahasan Hasil dan Temuan Domain Perpustakaan](#47-pembahasan-hasil-dan-temuan-domain-perpustakaan)
  - [4.8 Keterbatasan Eksperimen](#48-keterbatasan-eksperimen)
- [BAB V Penutup](#bab-v-penutup)
  - [5.1 Kesimpulan](#51-kesimpulan)
  - [5.2 Saran](#52-saran)
- [Daftar Pustaka](#daftar-pustaka)
- [Lampiran](#lampiran)

---

## Daftar Tabel

- Tabel 2.1 — Ringkasan kompleksitas waktu, ruang, dan sifat keempat algoritma
- Tabel 3.1 — Spesifikasi lingkungan pengujian
- Tabel 3.2 — Statistik subset data dan nilai target eksplisit
- Tabel 3.3 — Matriks skenario pengujian sorting (24 skenario)
- Tabel 3.4 — Matriks skenario pengujian searching (32 skenario)
- Tabel 4.1 — Hasil trace demo kecil (`n = 8`)
- Tabel 4.2 — Hasil eksperimen sorting seluruh skenario (24 baris, rata-rata 7 run)
- Tabel 4.3 — Hasil eksperimen searching seluruh skenario (32 baris, rata-rata 7 run × batch 200)
- Tabel 4.4 — Rasio pertumbuhan kinerja saat ukuran data naik 10×
- Tabel 4.5 — Uji tambahan Linear Search pada data acak vs terurut (`n = 10.000`)

## Daftar Gambar

- Gambar 3.1 — Diagram hubungan antar kelas Java
- Gambar 3.2 — Flowchart ringkas proses benchmark
- Gambar 4.1 — Perbandingan waktu eksekusi sorting (kondisi Random)
- Gambar 4.2 — Perbandingan jumlah perbandingan sorting dan rasio penghematan (Random)
- Gambar 4.3 — Perbandingan waktu eksekusi searching untuk empat kondisi target
- Gambar 4.4 — Perbandingan jumlah perbandingan searching untuk empat kondisi target
- Gambar 4.5 — Pengaruh kondisi awal Random, Ascending, dan Descending pada sorting
- Gambar 4.6 — Distribusi frekuensi 37 tahun terbit pada 10.000 data (`Random(42)`)

---

## BAB I Pendahuluan

### 1.1 Latar Belakang

Pengelolaan katalog perpustakaan sering melibatkan operasi pengurutan (*sorting*) dan pencarian (*searching*) pada atribut numerik seperti tahun terbit buku. Ketika jumlah koleksi masih puluhan judul, perbedaan antar algoritma hampir tidak terasa. Namun begitu koleksi tumbuh ke ribuan hingga puluhan ribu entri, pemilihan algoritma mulai menentukan seberapa banyak operasi perbandingan yang harus dijalankan dan seberapa lama pengguna menunggu hasil.

Pada mata kuliah Algoritma dan Pemrograman, setiap kelompok memperoleh satu studi kasus dan dua pasang algoritma melalui pengacakan. Kelompok 20 menerima studi kasus **Perpustakaan** dengan atribut **Tahun Terbit** (`1990–2026`), pasangan sorting **Selection Sort** dan **Shell Sort**, serta pasangan searching **Linear Search** dan **Interpolation Search**.

Keempat algoritma tersebut menarik untuk diuji berdampingan karena karakteristiknya kontras. *Selection Sort* selalu memindai sisa array tanpa peduli apakah data sudah urut atau belum, sedangkan *Shell Sort* mengurutkan elemen berjauhan terlebih dahulu lewat *gap* sehingga jauh lebih responsif pada keterurutan parsial. Di sisi pencarian, *Linear Search* bisa langsung berjalan tanpa prasyarat data terurut, sedangkan *Interpolation Search* menebak posisi target memakai rumus proporsi nilai sehingga sangat efektif bila data terurut dan tersebar merata. Rentang tahun terbit `1990–2026` juga memunculkan satu ciri khas penting: hanya terdapat **37 nilai bilangan bulat unik** pada 10.000 baris data, sehingga tingkat duplikasinya sangat tinggi.

### 1.2 Rumusan Masalah

1. Bagaimana mengimplementasikan *Selection Sort*, *Shell Sort*, *Linear Search*, dan *Interpolation Search* secara manual pada array satu dimensi `int[]` di Java agar bebas dari kesalahan batas, *overflow*, maupun pembagian nol akibat duplikasi tahun terbit?
2. Bagaimana perbandingan waktu eksekusi, jumlah perbandingan, dan operasi pertukaran/pergeseran (*swap*/*shift*) antara *Selection Sort* dan *Shell Sort* pada ukuran `100`, `1.000`, `5.000`, dan `10.000` dengan kondisi awal *Random*, *Ascending*, dan *Descending*?
3. Bagaimana perbandingan waktu eksekusi dan jumlah perbandingan antara *Linear Search* dan *Interpolation Search* pada empat posisi target (*Awal*, *Tengah*, *Akhir*, dan *Tidak ditemukan*) beserta pengaruh duplikasi tahun terbit terhadap indeks yang dikembalikan?
4. Sejauh mana hasil pengukuran aktual selaras dengan analisis kompleksitas teoretis (Big-O) waktu dan ruang pada modul perkuliahan?

### 1.3 Tujuan

1. Menghasilkan program Java modular yang menjalankan pembangkitan dataset, keempat algoritma secara manual, mode trace kecil, validasi otomatis, dan ekspor CSV hasil pengujian.
2. Mengukur dan membandingkan kinerja *Selection Sort* vs *Shell Sort* serta *Linear Search* vs *Interpolation Search* secara konsisten memakai `System.nanoTime()`, *warm-up* JVM, dan minimal lima pengulangan.
3. Menyajikan tabel lengkap dan minimal empat grafik perbandingan agar perbedaan pola pertumbuhan tiap algoritma terlihat jelas.
4. Menganalisis kesesuaian hasil empiris terhadap kompleksitas Big-O serta memberi rekomendasi algoritma yang paling masuk akal untuk kebutuhan katalog perpustakaan.

### 1.4 Batasan Masalah

- Bahasa pemrograman yang digunakan adalah **Java** tanpa memanggil `Arrays.sort()`, `Collections.sort()`, atau `Arrays.binarySearch()` pada algoritma yang diuji.
- Data disimpan dalam array satu dimensi `int[]` yang dibangkitkan oleh `DataGenerator.java` sesuai Panduan Tugas Besar (`studiKasus = 2`, `10.000` elemen, rentang `1990–2026`, `Random(42)`).
- Ukuran data uji terdiri dari awalan array utama sepanjang `100`, `1.000`, `5.000`, dan `10.000`.
- Algoritma sorting yang diimplementasikan dibatasi pada *Selection Sort* dan *Shell Sort* (urutan *gap* standar `n/2, n/4, ..., 1`, pengurutan utama *ascending*).
- Algoritma searching yang diimplementasikan dibatasi pada *Linear Search* dan *Interpolation Search* dengan array terurut *ascending* dan target yang identik saat dibandingkan.
- Pengujian berfokus pada atribut numerik tunggal (`Tahun Terbit`), belum mencakup objek buku lengkap (judul, pengarang, ISBN) maupun penyimpanan basis data.

### 1.5 Sistematika Penulisan

Laporan ini dibagi menjadi lima bab: **BAB I** memaparkan latar belakang, rumusan masalah, tujuan, dan batasan; **BAB II** merangkum teori dasar dari Modul 1, 2, 4, serta slide W4 dan W5; **BAB III** menjelaskan lingkungan uji, arsitektur kode, skenario, dan prosedur pengukuran; **BAB IV** menyajikan tabel, grafik, analisis kompleksitas, dan pembahasan hasil; sedangkan **BAB V** menutup laporan dengan kesimpulan dan saran.

---

## BAB II Tinjauan Pustaka

### 2.1 Konsep Dasar Sorting, Searching, dan Notasi Big-O

*Sorting* adalah proses menyusun ulang elemen data ke dalam urutan tertentu, misalnya menaik (*ascending*) atau menurun (*descending*). Data yang terurut mempermudah pembacaan laporan dan menjadi syarat wajib bagi beberapa algoritma pencarian cepat. *Searching* adalah proses menemukan posisi (*indeks*) suatu nilai target di dalam sekumpulan data atau menyatakan bahwa nilai tersebut tidak ada.

Untuk membandingkan efisiensi algoritma tanpa bergantung pada kecepatan prosesor tertentu, digunakan notasi **Big-O** yang menggambarkan laju pertumbuhan jumlah langkah (*time complexity*) maupun memori tambahan (*space complexity*) ketika ukuran masukan `n` membesar. Tiga kasus yang umum dianalisis adalah:
- **Best case:** masukan paling menguntungkan sehingga langkah paling sedikit.
- **Average case:** gambaran umum pada masukan acak atau tipikal.
- **Worst case:** masukan paling memberatkan yang menjadi batas atas beban komputasi.

Dua properti tambahan yang juga relevan pada data tahun terbit adalah **in-place** (memori tambahan konstan `O(1)` tanpa array bantu sebesar `n`) dan **stabilitas** (kemampuan mempertahankan urutan relatif dua data yang nilainya sama).

### 2.2 Studi Kasus Perpustakaan dan Karakter Data Tahun Terbit

Pada Panduan Tugas Besar halaman 3, studi kasus nomor `2` (**Perpustakaan**) diwakili atribut numerik **Tahun Terbit** dengan rentang `1990–2026`. Karena dibangkitkan secara acak seragam (*uniform*) oleh `java.util.Random(42)`, jumlah nilai bilangan bulat yang mungkin hanya:

`2026 - 1990 + 1 = 37` nilai unik.

Pada `n = 10.000`, rata-rata setiap tahun muncul `10.000 / 37 ≈ 270,3` kali. Dua konsekuensi langsung dari karakter ini adalah:
1. **Stabilitas penting jika record punya atribut lain.** Karena *Selection Sort* dan *Shell Sort* sama-sama **tidak stabil**, dua buku berbeda yang terbit tahun 2020 bisa bertukar urutan relatif setelah pengurutan.
2. **Duplikasi dan rentang datar memengaruhi *Interpolation Search*.** Pada saat batas `low` dan `high` menyempit ke satu tahun yang sama (`arr[low] == arr[high]`), penyebut rumus interpolasi menjadi `0` sehingga wajib dijaga agar tidak memicu *ArithmeticException*.

### 2.3 Selection Sort

Mengacu pada Modul 1 halaman 10–13 dan slide W4 halaman 20–30, *Selection Sort* mengurutkan array dengan membagi data menjadi bagian terurut (kiri) dan belum terurut (kanan). Di setiap iterasi luar `i`, algoritma menganggap `minIdx = i`, lalu memindai seluruh `j = i + 1` sampai `n - 1` untuk mencari elemen terkecil. Setelah pemindaian selesai, elemen di `i` ditukar dengan elemen di `minIdx`.

Pada implementasi kelompok kami, pertukaran hanya dijalankan bila `minIdx != i` sesuai langkah algoritma pada slide W4 halaman 28. Perbaikan kecil ini mencegah *swap* sia-sia (misalnya menjadi `0` swap pada data yang sudah urut), namun tidak mengubah jumlah perbandingan elemen. Pada `n` elemen, total perbandingan selalu:

`(n - 1) + (n - 2) + ... + 1 = n(n - 1) / 2`

sehingga *best case*, *average case*, dan *worst case* sama-sama `O(n²)`. Memori tambahan yang dipakai hanya variabel indeks dan `temp` (`O(1)`). Kelebihannya terletak pada kesederhanaan kode dan jumlah penulisan memori (*swap*) yang paling banyak `n - 1` kali; kekurangannya adalah waktu yang cepat membengkak ketika `n` membesar.

### 2.4 Shell Sort

Mengacu pada Modul 2 halaman 9–13 dan slide W5 halaman 12–23, *Shell Sort* merupakan pengembangan *Insertion Sort*. Alih-alih langsung membandingkan elemen bersebelahan (jarak `1`), algoritma memakai jarak (*gap*) besar terlebih dahulu—pada urutan standar Shell dimulai dari `gap = n / 2`, lalu dibagi dua (`n/4, n/8, ..., 1`). Pada setiap tahap *gap*, elemen-elemen berjarak `gap` diurutkan dengan *gapped insertion sort*.

Saat `gap` menyusut menjadi `1`, data sudah hampir terurut sehingga putaran akhir *Insertion Sort* hanya membutuhkan sedikit pergeseran (*shift*). Sesuai Modul 2 halaman 12 dan slide W5 halaman 20, kompleksitas waktu *Shell Sort* tercatat `O(n log n)` pada kasus terbaik (data sudah urut), bergantung pada urutan *gap* pada kasus rata-rata, dan `O(n²)` pada kasus terburuk dengan ruang tambahan `O(1)`. Sebagai catatan literatur tambahan, urutan *gap* asli Shell (`n/2`) diketahui memiliki batas terburuk `Θ(n²)` karena *gap* yang genap berulang baru mencampur posisi genap-ganjil pada tahap `gap = 1`; sementara *gap* lain (seperti Knuth atau Ciura) dapat meningkatkan kinerja rata-rata lebih lanjut. Seperti *Selection Sort*, *Shell Sort* juga bersifat tidak stabil.

### 2.5 Linear Search

Mengacu pada Modul 4 halaman 4–7, *Linear Search* memeriksa elemen array satu per satu dari indeks `0` sampai menemukan `target` atau mencapai indeks terakhir `n - 1`. Algoritma ini tidak membutuhkan array terurut dan dapat bekerja untuk tipe data apa pun.

Jika target berada di indeks `0`, pencarian selesai dalam satu langkah (`O(1)`, *best case*). Jika target berada di tengah secara rata-rata, sekitar `n/2` elemen diperiksa (`O(n)`, *average case*). Bila target berada di ujung akhir atau tidak ada sama sekali, seluruh `n` elemen harus dicek (`O(n)`, *worst case*). Kompleksitas ruangnya `O(1)`. Pada data duplikat, pemindaian dari kiri selalu mengembalikan indeks kemunculan pertama.

### 2.6 Interpolation Search

Mengacu pada Modul 4 halaman 13–16, *Interpolation Search* memperkirakan lokasi target pada array **terurut ascending** berdasarkan seberapa dekat nilai target dengan nilai batas bawah (`arr[low]`) dan batas atas (`arr[high]`). Rumus posisi *probe*-nya adalah:

`pos = low + ((target - arr[low]) * (high - low)) / (arr[high] - arr[low])`

Cara kerjanya mirip saat seseorang membuka buku telepon: mencari nama berawalan "Z" langsung dibuka mendekati bagian belakang, bukan di tengah. Jika tebakan pertama langsung tepat, kompleksitasnya `O(1)` (*best case*). Untuk data terurut yang tersebar **seragam**, rata-ratanya sangat rendah yakni `O(log log n)`. Sebaliknya, jika sebaran data sangat miring atau mengelompok ekstrem, perkiraan *probe* meleset terus sehingga kinerja dapat merosot ke `O(n)` (*worst case*). Memori tambahan versi iteratif adalah `O(1)`.

### 2.7 Perbandingan Teoretis Keempat Algoritma

Tabel 2.1 merangkum karakteristik utama keempat algoritma sesuai Modul 1, Modul 2, Modul 4, serta slide W4 dan W5.

| Algoritma | Kategori | Prasyarat Urut | Best Case | Average Case | Worst Case | Space | Stabil | Catatan Utama |
|---|---|---|---|---|---|---|---|---|
| Selection Sort | Sorting | Tidak | `O(n²)` | `O(n²)` | `O(n²)` | `O(1)` | Tidak | Perbandingan tetap `n(n-1)/2`; maks. `n-1` swap |
| Shell Sort (`gap=n/2`) | Sorting | Tidak | `O(n log n)` | Bergantung gap | `O(n²)` | `O(1)` | Tidak | Jauh lebih cepat dari Selection pada data sedang–besar |
| Linear Search | Searching | Tidak | `O(1)` | `O(n)` | `O(n)` | `O(1)` | — | Sederhana; selalu mengembalikan kemunculan pertama |
| Interpolation Search | Searching | Ya (asc.) | `O(1)` | `O(log log n)`* | `O(n)` | `O(1)` | — | Sangat cepat pada sebaran seragam; perlu guard bagi-nol |

*\*Kompleksitas rata-rata `O(log log n)` berlaku pada data terurut dengan distribusi seragam (Modul 4, hal. 15).*

Sebagai konteks tambahan dari slide W5 halaman 23, *Bubble Sort* dan *Insertion Sort* (tidak diimplementasikan di sini) sama-sama stabil namun tetap berbatas `O(n²)` pada kasus acak/terbalik; sementara untuk skala ratusan ribu hingga jutaan data di produksi, algoritma *divide-and-conquer* seperti *Merge Sort* atau *Quick Sort* (`O(n log n)`) umumnya menggantikan sorting iteratif.

---

## BAB III Metodologi dan Perancangan Sistem

### 3.1 Lingkungan Pengembangan

Seluruh program Java dikompilasi dan diukur pada satu mesin lokal yang sama agar tidak tercampur variasi perangkat keras antar anggota. Notebook Google Colab juga disediakan sebagai lingkungan reproduksi kedua.

**Tabel 3.1 — Spesifikasi lingkungan pengujian**

| Komponen | Spesifikasi |
|---|---|
| Prosesor | 12th Gen Intel(R) Core(TM) i5-1235U (10 core, 12 logical processors) |
| Memori (RAM) | 7,7 GB |
| Sistem Operasi | Microsoft Windows 11 Home Single Language (versi 10.0.26300) |
| JDK | OpenJDK 25.0.2 (`javac -encoding UTF-8 -Xlint:all`) |
| Visualisasi Grafik | Python 3.14.3, Matplotlib 3.11.2 (PNG 300 DPI) |
| Repositori & Notebook | GitHub modular (`src/`, `results/`, `charts/`) + Google Colab (`.ipynb`) |

### 3.2 Pembangkitan dan Pembagian Dataset

Dataset dibangkitkan memakai kelas `DataGenerator.java` yang mempertahankan struktur `switch-case` kasus `1–6` sesuai Panduan Tugas Besar halaman 3–4, dengan nilai tetap `STUDI_KASUS_DEFAULT = 2` (Perpustakaan), `JUMLAH_DATA_DEFAULT = 10000`, `nilaiMinimum = 1990`, `nilaiMaksimum = 2026`, dan `new Random(42L)`.

Subset pengujian diambil dari **awalan** array utama (`data[0..n-1]`) untuk `n = 100`, `1.000`, `5.000`, dan `10.000`. Target searching ditetapkan eksplisit dari masing-masing array terurut `ascending` agar identik untuk kedua algoritma:
- **Awal:** `sorted[0]`
- **Tengah:** `sorted[n / 2]`
- **Akhir:** `sorted[n - 1]`
- **Tidak ditemukan:** `2030` (sengaja berada di luar rentang `1990–2026`)

**Tabel 3.2 — Statistik subset data dan nilai target eksplisit (`results/dataset_stats.csv`)**

| Ukuran (`n`) | Min | Max | Nilai Unik | Target Awal | Target Tengah | Target Akhir | Target Tidak Ada | Duplikat Tahun Akhir (`2026`) |
|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| 100 | 1990 | 2026 | 32 | 1990 | 2010 | 2026 | 2030 | 4 |
| 1.000 | 1990 | 2026 | 37 | 1990 | 2010 | 2026 | 2030 | 27 |
| 5.000 | 1990 | 2026 | 37 | 1990 | 2008 | 2026 | 2030 | 131 |
| 10.000 | 1990 | 2026 | 37 | 1990 | 2008 | 2026 | 2030 | 279 |

Pada `n = 100`, baru 32 dari 37 tahun yang muncul; mulai `n = 1.000` ke atas, seluruh 37 tahun terwakili.

### 3.3 Arsitektur Kode Java Modular

Berbeda dari pendekatan satu file tunggal di IDE daring, proyek dipisahkan menjadi sembilan kelas di folder `src/` agar tiap tanggung jawab mudah dibaca, diuji, dan diperlihatkan saat demonstrasi.

```mermaid
flowchart TD
    Main["Main.java (Menu 0-5 & CLI flags)"] --> DG["DataGenerator.java (Seed 42, 1990-2026)"]
    Main --> BR["BenchmarkRunner.java (Warm-up, 7 run, CSV)"]
    Main --> DH["DatasetHelper.java (Slice, Clone, Validasi)"]
    BR --> Sel["SelectionSort.java"]
    BR --> Shl["ShellSort.java"]
    BR --> Lin["LinearSearch.java"]
    BR --> Intp["InterpolationSearch.java"]
    BR --> DH
    Sel --> M["Metrics.java (SortResult / SearchResult / TimingStats)"]
    Shl --> M
    Lin --> M
    Intp --> M
```

*Gambar 3.1 — Diagram hubungan antar kelas Java pada `tb-alpro-kel20-perpustakaan/src/`.*

Ringkasan peran tiap file: `DataGenerator` membangkitkan dataset dan mengekspor `tahun_terbit_10000.csv`; `DatasetHelper` menyalin/memotong array, membalik urutan untuk kondisi *Descending*, memvalidasi keterurutan serta kesamaan multiset; `Metrics` menyediakan struktur data hasil yang seragam; empat kelas algoritma menampung implementasi manual plus versi *trace*; `BenchmarkRunner` mengelola seluruh 56 skenario dan menulis CSV; sedangkan `Main` menjadi pintu masuk menu interaktif (`0–5`) dan flag otomatis (`--generate`, `--verify`, `--benchmark`).

### 3.4 Pseudocode dan Alur Logika Algoritma

#### a. Selection Sort (Ascending)
```text
SelectionSortAscending(arr):
    n = panjang(arr)
    comparisons = 0; swaps = 0
    untuk i = 0 sampai n - 2:
        minIdx = i
        untuk j = i + 1 sampai n - 1:
            comparisons = comparisons + 1
            jika arr[j] < arr[minIdx]:
                minIdx = j
        jika minIdx != i:
            tukar arr[i] dengan arr[minIdx]
            swaps = swaps + 1
```

#### b. Shell Sort (Ascending, gap `n/2`)
```text
ShellSortAscending(arr):
    n = panjang(arr)
    comparisons = 0; shifts = 0
    gap = n / 2
    selama gap > 0:
        untuk i = gap sampai n - 1:
            temp = arr[i]; j = i
            selama j >= gap:
                comparisons = comparisons + 1
                jika arr[j - gap] > temp:
                    arr[j] = arr[j - gap]
                    shifts = shifts + 1
                    j = j - gap
                selainnya:
                    berhenti loop
            arr[j] = temp
        gap = gap / 2
```
Pemisahan kondisi `j >= gap` dan `arr[j - gap] > temp` sengaja dilakukan supaya perbandingan yang bernilai *false* (misalnya pada data sudah *ascending*) tetap terhitung satu kali.

#### c. Linear Search
```text
LinearSearch(arr, target):
    comparisons = 0
    untuk i = 0 sampai panjang(arr) - 1:
        comparisons = comparisons + 1
        jika arr[i] == target:
            kembalikan i
    kembalikan -1
```

#### d. Interpolation Search (Aman Duplikat & Overflow)
```text
InterpolationSearch(arr, target):
    low = 0; high = panjang(arr) - 1
    comparisons = 0; probes = 0
    selama low <= high:
        comparisons = comparisons + 1
        jika target < arr[low]: kembalikan -1
        comparisons = comparisons + 1
        jika target > arr[high]: kembalikan -1
        jika arr[low] == arr[high]:
            comparisons = comparisons + 1
            jika arr[low] == target: kembalikan low
            kembalikan -1
        pos = low + ((long)(target - arr[low]) * (high - low)) / (arr[high] - arr[low])
        jika pos < low atau pos > high: kembalikan -1
        probes = probes + 1
        comparisons = comparisons + 1
        jika arr[pos] == target: kembalikan pos
        jika arr[pos] < target: low = pos + 1
        selainnya: high = pos - 1
    kembalikan -1
```

### 3.5 Skenario Eksperimen

**Tabel 3.3 — Matriks skenario pengujian sorting (24 skenario)**

| Ukuran (`n`) | Random | Ascending | Descending |
|---:|---|---|---|
| 100 | Selection & Shell (7 run) | Selection & Shell (7 run) | Selection & Shell (7 run) |
| 1.000 | Selection & Shell (7 run) | Selection & Shell (7 run) | Selection & Shell (7 run) |
| 5.000 | Selection & Shell (7 run) | Selection & Shell (7 run) | Selection & Shell (7 run) |
| 10.000 | Selection & Shell (7 run) | Selection & Shell (7 run) | Selection & Shell (7 run) |

**Tabel 3.4 — Matriks skenario pengujian searching (32 skenario, data terurut ascending identik)**

| Ukuran (`n`) | Target Awal | Target Tengah | Target Akhir | Tidak Ditemukan (`2030`) |
|---:|---|---|---|---|
| 100 | Linear & Interp. | Linear & Interp. | Linear & Interp. | Linear & Interp. |
| 1.000 | Linear & Interp. | Linear & Interp. | Linear & Interp. | Linear & Interp. |
| 5.000 | Linear & Interp. | Linear & Interp. | Linear & Interp. | Linear & Interp. |
| 10.000 | Linear & Interp. | Linear & Interp. | Linear & Interp. | Linear & Interp. |

Sebagai pelengkap di luar 32 skenario wajib, `BenchmarkRunner` juga menyimpan `results/linear_random_vs_sorted.csv` untuk membandingkan posisi temu dan jumlah perbandingan *Linear Search* pada array acak dibanding array terurut.

### 3.6 Metode Pengukuran Kinerja dan Validasi

```mermaid
flowchart LR
    A["Generate Data (10.000, seed 42)"] --> B["Warm-up JVM"]
    B --> C["Salin Array Awal (reset)"]
    C --> D["Start System.nanoTime()"]
    D --> E["Eksekusi Algoritma (tanpa I/O)"]
    E --> F["Stop System.nanoTime() + Blackhole"]
    F --> G["Validasi isSorted / Multiset / Indeks"]
    G --> H["Ulangi 7 Run -> Rata-rata & CSV"]
```

*Gambar 3.2 — Alur pengukuran kinerja yang bebas pencetakan layar dan I/O file.*

Beberapa aturan pengukuran diterapkan untuk menjaga konsistensi:
1. **Timer terisolasi:** `System.nanoTime()` hanya mengapit pemanggilan inti algoritma; proses penyalinan array, pencetakan layar, dan penulisan CSV berada di luar timer.
2. **Warm-up JVM:** sebelum pencatatan resmi, kedua algoritma sorting dijalankan 4 kali pada `n = 1.000` dan kedua algoritma searching 300 kali supaya *Just-In-Time (JIT) compiler* sudah mengoptimalkan loop utama.
3. **7 pengulangan & batch searching:** Panduan mensyaratkan minimal 5 pengulangan. Kami memakai **7 pengulangan**. Khusus *searching*, satu panggilan tunggal bisa selesai sekitar `100 ns` sehingga rentan pembulatan resolusi jam sistem operasi. Karena itu, tiap satu run menjalankan **batch 200 panggilan identik** lalu total waktu dibagi `200`.
4. **Reset array & blackhole:** sebelum tiap pengulangan sorting, array selalu disalin ulang dari kondisi awal. Hasil eksekusi ditambahkan ke variabel `volatile long blackhole` agar JIT tidak menghapus loop yang hasilnya tidak dicetak.
5. **Definisi penghitung perbandingan konsisten:**
   - Sorting: setiap perbandingan dua elemen array (baik diikuti *swap*/*shift* maupun tidak). Nilai `swap` (Selection) dan `shift` (Shell) dicatat pada kolom terpisah.
   - Searching: setiap pengecekan elemen array terhadap `target`. Pada *Interpolation Search*, pengecekan batas `target < arr[low]` dan `target > arr[high]` dihitung sebagai perbandingan agar kasus target di luar rentang tidak dilaporkan `0` perbandingan, sementara jumlah lompatan rumus dicatat terpisah pada kolom `jumlah_probe`.

---

## BAB IV Implementasi, Hasil Eksperimen, dan Pembahasan

### 4.1 Ringkasan Implementasi Program

Kode lengkap kesembilan kelas berada di folder `src/` repositori GitHub dan di notebook Google Colab. Dua potongan inti berikut menunjukkan mekanisme yang paling menentukan akurasi penghitung dan keamanan data duplikat.

Potongan `ShellSort.sortAscending` (`src/ShellSort.java`):
```java
for (int gap = n / 2; gap > 0; gap /= 2) {
    for (int i = gap; i < n; i++) {
        int temp = arr[i];
        int j = i;
        while (j >= gap) {
            comparisons++;
            if (arr[j - gap] > temp) {
                arr[j] = arr[j - gap];
                shifts++;
                j -= gap;
            } else {
                break;
            }
        }
        arr[j] = temp;
    }
}
```

Potongan guard duplikasi & anti-*overflow* pada `InterpolationSearch.search` (`src/InterpolationSearch.java`):
```java
if (arr[low] == arr[high]) {
    comparisons++;
    if (arr[low] == target) {
        foundIndex = low;
    }
    break;
}
int pos = low + (int) (((long) (target - arr[low]) * (high - low))
        / (arr[high] - arr[low]));
```

Penggunaan `(long)` mencegah *integer overflow* saat perkalian `(target - arr[low]) * (high - low)` pada kasus dataset bernilai besar di luar studi kasus ini, sedangkan pengecekan `arr[low] == arr[high]` memastikan tidak pernah terjadi pembagian nol saat subarray berisi tahun terbit yang seragam.

### 4.2 Verifikasi Dataset dan Kebenaran Program

Keluaran `DataGenerator` untuk `studiKasus = 2` (`Random(42)`, `10.000` elemen) menghasilkan:
- **20 data pertama:** `2004 2004 1992 2000 2001 1998 2001 2004 2010 1990 2017 2011 2014 2008 2001 1999 2020 2004 2018 1991`
- **Nilai minimum aktual:** `1990`
- **Nilai maksimum aktual:** `2026`
- **Jumlah nilai unik:** `37` (terendah tahun `1996` sebanyak `233` buku; tertinggi tahun `2024` sebanyak `327` buku; rata-rata `270,3` buku/tahun).

Kompilasi dengan `javac -encoding UTF-8 -Xlint:all` menghasilkan **0 error dan 0 warning**. Seluruh **10/10 pengujian otomatis** pada `Main --verify` lulus:
- *Selection Sort* selalu tepat `4.950`, `499.500`, `12.497.500`, dan `49.995.000` perbandingan (`n(n-1)/2`).
- Hasil *Shell Sort* identik elemen per elemen dengan hasil *Selection Sort* di keempat ukuran.
- Pengujian *edge case* searching (array kosong, 1 elemen, seluruh elemen sama `{2010, 2010, 2010, 2010, 2010}`, dan target di luar rentang `1985` / `2030`) seluruhnya cocok antara *Linear* dan *Interpolation Search*.

**Tabel 4.1 — Ringkasan demo trace array kecil (menu `[2]`, data awal `[2019, 1998, 2025, 2004, 2012, 1991, 2021, 2008]`)**

| Algoritma | Parameter / Tahap | Output Utama | Perbandingan | Operasi Sekunder / Probe |
|---|---|---|---:|---|
| Selection Sort | 7 pass | `[1991, 1998, 2004, 2008, 2012, 2019, 2021, 2025]` | 28 | 3 swap |
| Shell Sort | Gap `4 → 2 → 1` | `[1991, 1998, 2004, 2008, 2012, 2019, 2021, 2025]` | 28 (`4+8+16`) | 15 shift (`3+2+10`) |
| Linear Search | Target `2021` | Ditemukan di indeks `6` | 7 | — |
| Interpolation Search | Target `2021` | Ditemukan di indeks `6` | 3 | 1 probe |
| Interpolation Search | Target `2030` | Tidak ditemukan (`-1`) | 2 | 0 probe |

### 4.3 Hasil Eksperimen Sorting

**Tabel 4.2 — Hasil eksperimen sorting seluruh 24 skenario (`results/sorting_summary.csv`, rata-rata 7 run)**

| Algoritma | Ukuran (`n`) | Kondisi | Rata-rata Waktu (ns) | Std. Dev. (ns) | Perbandingan | Swap / Shift | Valid |
|---|---:|---|---:|---:|---:|---:|---|
| Selection Sort | 100 | Random | 51.842,9 | 40.502,1 | 4.950 | 92 swap | YA |
| Selection Sort | 100 | Ascending | 3.985,7 | 418,9 | 4.950 | 0 swap | YA |
| Selection Sort | 100 | Descending | 4.842,9 | 2.562,3 | 4.950 | 66 swap | YA |
| Selection Sort | 1.000 | Random | 339.742,9 | 9.549,1 | 499.500 | 971 swap | YA |
| Selection Sort | 1.000 | Ascending | 313.400,0 | 11.530,3 | 499.500 | 0 swap | YA |
| Selection Sort | 1.000 | Descending | 429.428,6 | 118.936,9 | 499.500 | 671 swap | YA |
| Selection Sort | 5.000 | Random | 8.572.457,1 | 641.137,4 | 12.497.500 | 4.866 swap | YA |
| Selection Sort | 5.000 | Ascending | 7.962.714,3 | 691.276,7 | 12.497.500 | 0 swap | YA |
| Selection Sort | 5.000 | Descending | 8.420.242,9 | 596.900,0 | 12.497.500 | 3.236 swap | YA |
| Selection Sort | 10.000 | Random | 35.832.600,0 | 2.032.762,9 | 49.995.000 | 9.719 swap | YA |
| Selection Sort | 10.000 | Ascending | 36.213.600,0 | 1.457.515,6 | 49.995.000 | 0 swap | YA |
| Selection Sort | 10.000 | Descending | 36.047.414,3 | 1.173.782,0 | 49.995.000 | 7.101 swap | YA |
| Shell Sort | 100 | Random | 1.200,0 | 466,0 | 808 | 348 shift | YA |
| Shell Sort | 100 | Ascending | 1.342,9 | 72,8 | 503 | 0 shift | YA |
| Shell Sort | 100 | Descending | 2.114,3 | 269,5 | 642 | 234 shift | YA |
| Shell Sort | 1.000 | Random | 51.814,3 | 17.982,1 | 12.070 | 4.556 shift | YA |
| Shell Sort | 1.000 | Ascending | 6.442,9 | 49,5 | 8.006 | 0 shift | YA |
| Shell Sort | 1.000 | Descending | 18.600,0 | 8.285,4 | 10.007 | 2.972 shift | YA |
| Shell Sort | 5.000 | Random | 300.842,9 | 7.203,7 | 82.172 | 29.522 shift | YA |
| Shell Sort | 5.000 | Ascending | 74.928,6 | 27.420,2 | 55.005 | 0 shift | YA |
| Shell Sort | 5.000 | Descending | 127.700,0 | 130,9 | 65.298 | 15.158 shift | YA |
| Shell Sort | 10.000 | Random | 710.657,1 | 64.562,3 | 183.923 | 68.618 shift | YA |
| Shell Sort | 10.000 | Ascending | 97.371,4 | 5.093,6 | 120.005 | 0 shift | YA |
| Shell Sort | 10.000 | Descending | 236.685,7 | 66.338,4 | 140.899 | 30.622 shift | YA |

*Catatan konversi waktu: `1 ms = 1.000 µs = 1.000.000 ns`. Jadi `35.832.600,0 ns ≈ 35,83 ms` dan `710.657,1 ns ≈ 0,71 ms`.*

### 4.4 Hasil Eksperimen Searching

**Tabel 4.3 — Hasil eksperimen searching seluruh 32 skenario (`results/searching_summary.csv`, rata-rata 7 run × batch 200)**

| Algoritma | `n` | Posisi Target | Target | Indeks Temu | Indeks Pertama | Duplikat | Rata-rata (ns) | Std. Dev. (ns) | Perbandingan | Probe | Valid |
|---|---:|---|---:|---:|---:|---:|---:|---:|---:|---:|---|
| Linear Search | 100 | Awal | 1990 | 0 | 0 | 3 | 125,1 | 47,0 | 1 | 0 | YA |
| Linear Search | 100 | Tengah | 2010 | 46 | 46 | 6 | 279,6 | 33,9 | 47 | 0 | YA |
| Linear Search | 100 | Akhir | 2026 | 96 | 96 | 4 | 426,4 | 31,8 | 97 | 0 | YA |
| Linear Search | 100 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 492,5 | 135,6 | 100 | 0 | YA |
| Interpolation Search | 100 | Awal | 1990 | 0 | 0 | 3 | 111,3 | 15,6 | 3 | 1 | YA |
| Interpolation Search | 100 | Tengah | 2010 | 49 | 46 | 6 | 111,8 | 1,9 | 6 | 2 | YA |
| Interpolation Search | 100 | Akhir | 2026 | 99 | 96 | 4 | 107,7 | 8,0 | 3 | 1 | YA |
| Interpolation Search | 100 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 106,9 | 15,2 | 2 | 0 | YA |
| Linear Search | 1.000 | Awal | 1990 | 0 | 0 | 28 | 96,0 | 1,7 | 1 | 0 | YA |
| Linear Search | 1.000 | Tengah | 2010 | 495 | 495 | 40 | 187,3 | 5,5 | 496 | 0 | YA |
| Linear Search | 1.000 | Akhir | 2026 | 973 | 973 | 27 | 277,0 | 20,5 | 974 | 0 | YA |
| Linear Search | 1.000 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 4.089,1 | 1.297,5 | 1.000 | 0 | YA |
| Interpolation Search | 1.000 | Awal | 1990 | 0 | 0 | 28 | 116,6 | 32,8 | 3 | 1 | YA |
| Interpolation Search | 1.000 | Tengah | 2010 | 527 | 495 | 40 | 129,6 | 43,5 | 6 | 2 | YA |
| Interpolation Search | 1.000 | Akhir | 2026 | 999 | 973 | 27 | 103,4 | 1,6 | 3 | 1 | YA |
| Interpolation Search | 1.000 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 100,7 | 1,4 | 2 | 0 | YA |
| Linear Search | 5.000 | Awal | 1990 | 0 | 0 | 134 | 99,4 | 1,1 | 1 | 0 | YA |
| Linear Search | 5.000 | Tengah | 2008 | 2365 | 2365 | 146 | 707,6 | 454,1 | 2.366 | 0 | YA |
| Linear Search | 5.000 | Akhir | 2026 | 4869 | 4869 | 131 | 1.365,5 | 357,4 | 4.870 | 0 | YA |
| Linear Search | 5.000 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 998,9 | 19,3 | 5.000 | 0 | YA |
| Interpolation Search | 5.000 | Awal | 1990 | 0 | 0 | 134 | 146,4 | 11,6 | 3 | 1 | YA |
| Interpolation Search | 5.000 | Tengah | 2008 | 2499 | 2365 | 146 | 97,4 | 2,1 | 3 | 1 | YA |
| Interpolation Search | 5.000 | Akhir | 2026 | 4999 | 4869 | 131 | 97,1 | 1,3 | 3 | 1 | YA |
| Interpolation Search | 5.000 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 95,9 | 1,1 | 2 | 0 | YA |
| Linear Search | 10.000 | Awal | 1990 | 0 | 0 | 272 | 97,2 | 2,2 | 1 | 0 | YA |
| Linear Search | 10.000 | Tengah | 2008 | 4782 | 4782 | 271 | 1.633,4 | 542,2 | 4.783 | 0 | YA |
| Linear Search | 10.000 | Akhir | 2026 | 9721 | 9721 | 279 | 1.897,3 | 71,3 | 9.722 | 0 | YA |
| Linear Search | 10.000 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 2.147,9 | 608,2 | 10.000 | 0 | YA |
| Interpolation Search | 10.000 | Awal | 1990 | 0 | 0 | 272 | 136,8 | 5,2 | 3 | 1 | YA |
| Interpolation Search | 10.000 | Tengah | 2008 | 4999 | 4782 | 271 | 140,4 | 10,2 | 3 | 1 | YA |
| Interpolation Search | 10.000 | Akhir | 2026 | 9999 | 9721 | 279 | 135,4 | 3,5 | 3 | 1 | YA |
| Interpolation Search | 10.000 | Tidak ditemukan | 2030 | -1 | -1 | 0 | 132,9 | 3,5 | 2 | 0 | YA |

### 4.5 Grafik Perbandingan

#### 1. Waktu Eksekusi Sorting (Grafik Wajib #1)
![Waktu Eksekusi Sorting Random](../charts/01_sorting_waktu_random.png)  
*Gambar 4.1 — Panel kiri (skala linear ms) menunjukkan selisih absolut di `n = 10.000` (`35,83 ms` vs `0,71 ms`). Panel kanan (skala log µs) memperlihatkan tren pertumbuhan kedua kurva pada ukuran kecil.*

#### 2. Jumlah Perbandingan Sorting (Grafik Wajib #2)
![Jumlah Perbandingan Sorting Random](../charts/02_sorting_perbandingan_random.png)  
*Gambar 4.2 — Selisih perbandingan melebar drastis seiring naiknya `n`: dari `6,1×` di `n = 100` menjadi `271,8×` di `n = 10.000`.*

#### 3. Waktu Eksekusi Searching (Grafik Wajib #3)
![Waktu Eksekusi Searching](../charts/03_searching_waktu.png)  
*Gambar 4.3 — Pada target Tengah, Akhir, dan Tidak ditemukan, waktu Linear Search naik linear mengikuti `n`, sedangkan Interpolation Search nyaris datar di kisaran `96–146 ns`.*

#### 4. Jumlah Perbandingan Searching (Grafik Wajib #4)
![Jumlah Perbandingan Searching](../charts/04_searching_perbandingan.png)  
*Gambar 4.4 — Pada target Awal, Linear Search selalu `1` perbandingan (di bawah Interpolation Search yang butuh `3`). Untuk tiga posisi lainnya, kurva Linear Search menanjak lurus sementara Interpolation Search bertahan di `2–6` perbandingan.*

#### 5. Grafik Pendukung — Kondisi Awal Sorting & Distribusi Data
![Pengaruh Kondisi Awal Sorting](../charts/05_sorting_kondisi_asc_desc.png)  
*Gambar 4.5 — Ketiga garis jumlah perbandingan Selection Sort saling berhimpit karena perbandingannya selalu `n(n-1)/2`. Di sisi Shell Sort, kurva Descending berada di bawah Random pada `n ≥ 1.000`.*

![Distribusi Frekuensi Tahun Terbit](../charts/06_distribusi_tahun_terbit.png)  
*Gambar 4.6 — Sebaran 37 tahun terbit pada 10.000 data mendekati seragam (`233` sampai `327` buku per tahun, rata-rata `270,3`).*

### 4.6 Analisis Kompleksitas Aktual vs Teoretis

Uji kewajaran paling langsung terhadap Big-O adalah mengukur rasio pertumbuhan saat input naik `10×`.

**Tabel 4.4 — Rasio pertumbuhan kinerja saat ukuran data naik 10× (kondisi Random)**

| Algoritma | Rentang Kenaikan `n` | Rasio Waktu | Rasio Perbandingan | Harapan Teori |
|---|---|---:|---:|---|
| Selection Sort | `100 → 1.000` | 6,55×* | **100,91×** | `≈ 100×` (`O(n²)`) |
| Selection Sort | `1.000 → 10.000` | **105,47×** | **100,09×** | `≈ 100×` (`O(n²)`) |
| Shell Sort | `100 → 1.000` | 43,18× | 14,94× | Di bawah `100×` |
| Shell Sort | `1.000 → 10.000` | **13,72×** | **15,24×** | Di bawah `100×` |

*\*Rasio waktu `100 → 1.000` Selection Sort tampak kecil (`6,55×`) karena angka `n = 100 Random` (`51.842,9 ns`) mengalami lonjakan jitter awal pada beberapa run (`14.600–133.900 ns`), padahal jumlah perbandingannya tetap eksak `100,91×`.*

Pada `1.000 → 10.000`, angka aktual *Selection Sort* (`105,47×` waktu, `100,09×` perbandingan) cocok hampir persis dengan sifat kuadratik `O(n²)`. Sementara itu, *Shell Sort* tumbuh jauh lebih landai (`13,72×` waktu, `15,24×` perbandingan)—masih sedikit di atas laju `n log n` (`10 × 4/3 ≈ 13,33×`), namun sangat jauh di bawah `O(n²)`.

Pada sisi searching untuk `n = 10.000`:
- *Linear Search* naik lurus mengikuti indeks temu (`1 → 4.783 → 9.722 → 10.000` perbandingan), sesuai `O(1)` di *best case* dan `O(n)` di *average*/*worst case*.
- *Interpolation Search* pada `Tengah`, `Akhir`, dan `Tidak ditemukan` tetap berada di `2–3` perbandingan (`0–1` probe), membuktikan efisiensi `O(1)` hingga `O(log log n)` saat distribusi seragam.

### 4.7 Pembahasan Hasil dan Temuan Domain Perpustakaan

1. **Selisih kecepatan sorting dan trade-off penulisan memori.** Pada `n = 10.000` kondisi Random, *Shell Sort* selesai **50,4× lebih cepat** (`0,71 ms` vs `35,83 ms`) dan menekan perbandingan **271,8× lebih rendah** (`183.923` vs `49.995.000`). Walau demikian, *Selection Sort* hanya melakukan `9.719` *swap* (kurang dari `n`), jauh di bawah `68.618` *shift* milik *Shell Sort*. Untuk RAM modern selisih ini kecil, tetapi pada media penyimpanan dengan biaya tulis sangat mahal (*flash*/EEPROM tertentu), sifat minim-tulis *Selection Sort* tetap relevan.
2. **Mengapa waktu Selection Sort hampir sama di Random, Ascending, dan Descending?** Pada `n = 10.000`, ketiga kondisi menghasilkan waktu `35,83 ms`, `36,21 ms`, dan `36,05 ms` meskipun jumlah swap turun dari `9.719` menjadi `7.101` lalu `0`. Artinya hampir seluruh biaya waktu habis di `49.995.000` operasi perbandingan dalam loop dalam, bukan di pertukaran elemen.
3. **Temuan menarik: Shell Sort `Descending` lebih cepat daripada `Random`.** Pada `n = 10.000`, *Shell Sort* Descending membutuhkan `140.899` perbandingan (`30.622` shift, `236,7 µs`), sekitar **3× lebih cepat** dibanding Random (`183.923` perbandingan, `68.618` shift, `710,7 µs`). Ini terjadi karena saat tahap pertama `gap = 5.000`, satu kali pertukaran langsung memindahkan separuh besar elemen dari ujung kanan ke kiri sehingga banyak inversi lenyap sekaligus. Kondisi *Descending* juga menyisakan log per run yang terbagi dua (`272–292 µs` pada run 1–5 dan `132 µs` pada run 6–7), wajar terjadi akibat penjadwalan *thread* pada core performa/efisiensi Intel i5-1235U dan optimasi JIT lanjutan.
4. **Kapan Linear Search mengalahkan Interpolation Search?** Pada `n = 10.000` target `Awal` (`1990`), *Linear Search* lebih cepat (`97,2 ns`, `1` perbandingan) dibanding *Interpolation Search* (`136,8 ns`, `3` perbandingan, `1` probe) karena langsung cocok di indeks `0` tanpa perlu menghitung pembagian interpolasi. Selain itu, uji pelengkap di `results/linear_random_vs_sorted.csv` menunjukkan:

**Tabel 4.5 — Uji tambahan Linear Search: array acak vs terurut (`n = 10.000`)**

| Target | Posisi Target | Indeks (Random) | Perbandingan (Random) | Indeks (Sorted) | Perbandingan (Sorted) |
|---|---|---:|---:|---:|---:|
| 1990 | Awal | 9 | 10 | 0 | 1 |
| 2008 | Tengah | 13 | 14 | 4782 | 4.783 |
| 2026 | Akhir | 21 | 22 | 9721 | 9.722 |
| 2030 | Tidak ditemukan | -1 | 10.000 | -1 | 10.000 |

Data `2026` di array acak kebetulan sudah muncul di indeks `21`. Ini menjelaskan dua hal sekaligus: (a) bila hanya perlu satu kali pencarian di data yang belum diurutkan, *Linear Search* tidak perlu membayar biaya sorting `0,71 ms` di awal; dan (b) membandingkan *Linear Search* pada array acak dengan *Interpolation Search* pada array terurut tidaklah adil, sehingga benchmark utama wajib memakai array terurut yang sama.
5. **Dampak duplikasi 37 tahun unik.** Di `n = 10.000`, tahun `2026` muncul `279×`. *Linear Search* selalu mengembalikan kemunculan pertama (`indeks 9721`), sedangkan *Interpolation Search* langsung melompat ke `indeks 9999`. Untuk target `Tengah` (`2008`), *Linear Search* berhenti di `4782` sementara *Interpolation Search* mendarat di `4999`. Keduanya sama-sama valid karena menunjuk nilai tahun yang dicari; namun apabila sistem perpustakaan diminta menampilkan **seluruh** judul buku terbitan `2026`, maka setelah *Interpolation Search* menemukan satu indeks, program perlu menyusuri ke kiri dan ke kanan sampai nilai tahun berbeda.
6. **Rekomendasi untuk sistem katalog perpustakaan.** Untuk pengurutan koleksi skala ribuan–puluhan ribu, gunakan **Shell Sort** (bukan Selection Sort) sebagai opsi iteratif *in-place*. Untuk pencarian berulang pada data terurut yang tersebar cukup merata, gunakan **Interpolation Search** (dengan guard `arr[low] == arr[high]` dan `(long)` cast); pada `n = 10.000`, *Interpolation Search* unggul `11,63×` (Tengah), `14,02×` (Akhir), dan `16,17×` (Tidak ditemukan). Bila data belum terurut dan pencarian hanya dilakukan sekali, *Linear Search* lebih praktis.

### 4.8 Keterbatasan Eksperimen

- **Noise mikro pada waktu kecil:** terlihat dari lonjakan `Selection Sort n = 100 Random` (`std = 40.502,1 ns`) dan `Linear Search n = 1.000 Tidak ditemukan` (`4.089,1 ns`, `std = 1.297,5 ns`). Hal ini lazim pada JVM di sistem operasi desktop multitasking (JIT tiering, perpindahan P-core/E-core, proses latar Windows). Karena itu jumlah perbandingan tetap dipakai berdampingan sebagai metrik deterministik utama.
- **Ukuran maksimum `10.000` dan distribusi seragam buatan:** data perpustakaan di dunia nyata sering menumpuk pada dekade terbaru (*skewed*), bukan seragam sempurna. Kondisi miring seperti itu berpotensi menurunkan performa *Interpolation Search* mendekati `O(n)`.
- **Atribut tunggal `int[]`:** pengujian belum mengukur dampak referensi objek `Buku` lengkap serta kebutuhan stabilitas pengurutan.

---

## BAB V Penutup

### 5.1 Kesimpulan

1. Keempat algoritma (*Selection Sort*, *Shell Sort*, *Linear Search*, dan *Interpolation Search*) berhasil diimplementasikan secara manual pada Java modular tanpa fungsi sort/search bawaan, lulus kompilasi `-Xlint:all`, dan lulus **10/10** pengujian verifikasi otomatis. Guard `arr[low] == arr[high]` dan casting `(long)` terbukti mengamankan *Interpolation Search* dari pembagian nol pada dataset dengan 37 nilai unik.
2. Pada `n = 10.000` kondisi Random, **Shell Sort lebih cepat 50,4×** (`710.657,1 ns` / `0,71 ms` vs `35.832.600,0 ns` / `35,83 ms`) dan menekan perbandingan **271,8× lebih rendah** (`183.923` vs `49.995.000`). *Selection Sort* selalu melakukan tepat `n(n-1)/2` perbandingan di semua kondisi awal dan hanya unggul pada jumlah *swap* (`≤ n - 1`). Pada *Shell Sort*, kondisi `Ascending` (`97,4 µs`) paling cepat dan `Descending` (`236,7 µs`) justru lebih cepat dibanding `Random` (`710,7 µs`).
3. Pada `n = 10.000` data terurut, **Interpolation Search** unggul jauh atas *Linear Search* pada target `Tengah` (`140,4 ns`, `3` cmp vs `1.633,4 ns`, `4.783` cmp — **11,63×** lebih cepat), `Akhir` (`135,4 ns`, `3` cmp vs `1.897,3 ns`, `9.722` cmp — **14,02×**), dan `Tidak ditemukan` (`132,9 ns`, `2` cmp vs `2.147,9 ns`, `10.000` cmp — **16,17×**). *Linear Search* sedikit lebih unggul hanya pada posisi `Awal` (`97,2 ns`, `1` cmp vs `136,8 ns`, `3` cmp). Akibat duplikasi tinggi (`2026` muncul `279×`), *Linear Search* berhenti di indeks pertama (`9721`), sedangkan *Interpolation Search* mendarat di indeks `9999`.
4. Hasil aktual selaras dengan teori Big-O pada modul: kenaikan input `1.000 → 10.000` menaikkan perbandingan *Selection Sort* `100,09×` dan waktunya `105,47×` (`O(n²)`), sementara *Shell Sort* hanya naik `15,24×` perbandingan dan `13,72×` waktu. Pada searching, *Linear Search* tumbuh lurus mengikuti `n` (`O(n)`), sedangkan *Interpolation Search* tetap datar pada `2–3` perbandingan (`O(1)`–`O(log log n)` untuk sebaran seragam).

### 5.2 Saran

1. Membandingkan urutan *gap* lain pada *Shell Sort* (misalnya Knuth `3k + 1` atau Ciura) untuk melihat seberapa besar pengaruh *gap* terhadap kondisi *Random* dan *Descending*.
2. Menguji *Interpolation Search* terhadap *Binary Search* pada dataset yang sengaja dibuat miring (*skewed*, mis. 80% buku terbitan 2018–2026) guna membuktikan degradasi `O(n)` secara empiris.
3. Mengembangkan struktur data menjadi array objek `Buku` (judul, pengarang, tahun, ISBN) serta menambahkan ekstensi pemindaian kiri-kanan setelah *Interpolation Search* agar seluruh buku pada tahun duplikat dapat ditampilkan.
4. Untuk katalog skala ratusan ribu hingga jutaan entri, menggunakan algoritma `O(n log n)` yang stabil (seperti *Merge Sort*) atau pengindeksan basis data.

---

## Daftar Pustaka

1. Tim Dosen Algoritma dan Pemrograman. (2026). *Panduan Tugas Besar: Implementasi dan Analisis Perbandingan Algoritma Sorting dan Searching*. Program Studi Informatika, Universitas Muhammadiyah Malang.
2. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 1 — Iterative Sorting (Bubble & Selection Sort)*. Informatics Laboratory, Universitas Muhammadiyah Malang.
3. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 2 — Insertion Sort & Shell Sort*. Informatics Laboratory, Universitas Muhammadiyah Malang.
4. Hayatin, N., Al Ayubi, M. I., & Ibrahim, M. A. (2026). *Modul 4 — Linear Search, Binary Search, Interpolation Search*. Informatics Laboratory, Universitas Muhammadiyah Malang.
5. Hayatin, N. (2026). *Slide Perkuliahan W4: Bubble & Selection Sort*. Program Studi Informatika, Universitas Muhammadiyah Malang.
6. Hayatin, N. (2026). *Slide Perkuliahan W5: Insertion & Shell Sort*. Program Studi Informatika, Universitas Muhammadiyah Malang.
7. Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to Algorithms* (4th ed.). MIT Press.

---

## Lampiran

### Lampiran A — Tautan Proyek & Luaran
- **Repositori GitHub:** `[ISI LINK REPOSITORI GITHUB]` (`tb-alpro-kel20-perpustakaan`)
- **Google Colab Notebook:** `[ISI LINK COLAB]` (`notebooks/TB_Alpro_Kelompok20_Perpustakaan.ipynb`)
- **Video Demonstrasi (≤ 5 menit):** `[ISI LINK YOUTUBE / GOOGLE DRIVE]`

### Lampiran B — Daftar File Source Code & Data
- Kode Java: `src/DataGenerator.java`, `src/DatasetHelper.java`, `src/Metrics.java`, `src/SelectionSort.java`, `src/ShellSort.java`, `src/LinearSearch.java`, `src/InterpolationSearch.java`, `src/BenchmarkRunner.java`, `src/Main.java`.
- Dataset: `data/tahun_terbit_10000.csv` (10.000 baris).
- Log mentah & ringkasan: `results/sorting_runs.csv` (168 baris run), `results/searching_runs.csv` (224 baris run), `results/sorting_summary.csv`, `results/searching_summary.csv`, `results/dataset_stats.csv`, `results/distribusi_tahun_10000.csv`, `results/linear_random_vs_sorted.csv`.
- Grafik: `charts/01_sorting_waktu_random.png` sampai `charts/06_distribusi_tahun_terbit.png`.

### Lampiran C — Cuplikan Data Mentah 7 Run (`n = 10.000`, `results/sorting_runs.csv`)

| Algoritma | Kondisi | Run 1 (ns) | Run 2 (ns) | Run 3 (ns) | Run 4 (ns) | Run 5 (ns) | Run 6 (ns) | Run 7 (ns) |
|---|---|---:|---:|---:|---:|---:|---:|---:|
| Selection Sort | Random | 35.114.500 | 32.372.700 | 35.690.000 | 34.332.400 | 36.393.200 | 38.367.200 | 38.558.200 |
| Selection Sort | Ascending | 37.791.300 | 36.430.700 | 37.862.300 | 36.875.900 | 36.379.500 | 34.192.000 | 33.963.500 |
| Selection Sort | Descending | 37.304.100 | 35.451.000 | 37.069.500 | 36.863.600 | 33.685.700 | 35.525.400 | 36.432.600 |
| Shell Sort | Random | 659.400 | 772.000 | 706.600 | 724.800 | 628.400 | 825.000 | 658.400 |
| Shell Sort | Ascending | 98.700 | 94.300 | 94.200 | 96.800 | 94.200 | 94.200 | 109.200 |
| Shell Sort | Descending | 273.500 | 292.200 | 272.500 | 281.600 | 272.400 | 132.600 | 132.000 |

### Lampiran D — Pembagian Tugas Anggota Kelompok 20
- **Anabela Salmaa Naifah (`202510370110295`):** `DataGenerator`, `DatasetHelper`, statistik distribusi 37 tahun, BAB I–II, pembukaan & demo dataset pada video.
- **Fajar Aisyah Al Kusuma (`202510370110236`):** `SelectionSort`, `ShellSort`, `BenchmarkRunner`, penataan GitHub & Colab, eksekusi benchmark CSV, demo sorting & tabel hasil pada video.
- **Muhammad Razya Saleh (`202510370110298`):** `LinearSearch`, `InterpolationSearch`, `Metrics`, `Main`, pembuatan 6 grafik, BAB IV–V & lampiran, demo searching & kesimpulan pada video.

### Lampiran E & F — Matriks Penilaian 100% dan Bank Q&A Demo
Disimpan terpisah agar rapi dan mudah dicetak saat latihan presentasi:
- Matriks rubrik 100%: [`docs/MATRIKS_PENILAIAN_100.md`](MATRIKS_PENILAIAN_100.md)
- Skrip video demonstrasi (≤ 5 menit) & bank 10 pertanyaan Q&A: [`docs/SKRIP_VIDEO_DAN_QA.md`](SKRIP_VIDEO_DAN_QA.md)
