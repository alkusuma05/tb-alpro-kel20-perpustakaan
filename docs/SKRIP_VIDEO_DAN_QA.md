# Skrip Produksi Video Demonstrasi (Target 04:40) & Bank Q&A

**Panduan Tugas Besar hal. 6 membatasi durasi video maksimal 5 menit (`05:00`).**  
Naskah di bawah ini dirancang untuk durasi **04:40** (ruang aman 20 detik), berisi **427 kata** dialog (±3,7 menit bicara santai pada **115–120 kata/menit**, ditambah ±40–60 detik jeda klik menu, transisi tab, dan tahan tampilan grafik), dengan seluruh 6 poin wajib demonstrasi tercakup serta pembagian bicara merata untuk ketiga anggota **Kelompok 20 — Kelas E**.

---

## 1. Rundown & Pembagian Waktu Anggota

| Segmen | Timecode | Durasi | Pembicara | Fokus Wajib Panduan |
|---|---|---:|---|---|
| 1. Pembukaan & Identitas | `00:00–00:30` | 30 dtk | **Anabela** | Judul, kelompok, pembagian peran |
| 2. Studi Kasus & Pembangkitan Data | `00:30–01:15` | 45 dtk | **Anabela** | Studi kasus Perpustakaan, `DataGenerator`, 37 tahun unik |
| 3. Implementasi & Demo Sorting | `01:15–02:20` | 65 dtk | **Fajar** | `SelectionSort`, `ShellSort`, trace kecil & counter |
| 4. Implementasi & Demo Searching | `02:20–03:25` | 65 dtk | **Razya** | `LinearSearch`, `InterpolationSearch`, guard duplikat, `2030` |
| 5. Benchmark, Repo GitHub & 4 Grafik | `03:25–04:15` | 50 dtk | **Fajar** | `System.nanoTime()`, 7 run, tabel CSV & grafik utama |
| 6. Kesimpulan & Penutup | `04:15–04:40` | 25 dtk | **Razya** | Inti hasil & rekomendasi + tautan GitHub/OnlineGDB |

**Total durasi bicara:** Anabela **75 dtk** (`01:15`), Fajar **115 dtk** (`01:55`), Razya **90 dtk** (`01:30`) → **04:40 (280 detik)**.

---

## 2. Naskah Produksi Lengkap (Kolom demi Kolom)

| Timecode | Pembicara | Visual / Aksi Layar | Naskah Dialog (Lisan Natural) | Overlay / Catatan Editing |
|---|---|---|---|---|
| `00:00–00:30` | **Anabela** | Tampilkan slide judul sederhana (Judul TB, Logo UMM, Kelompok 20 Kelas E, 3 nama & NIM), lalu geser sebentar ke halaman depan repositori GitHub `tb-alpro-kel20-perpustakaan`. | *"Assalamu'alaikum warahmatullahi wabarakatuh. Kami Kelompok 20 kelas E Informatika UMM: Anabela, Fajar, dan Razya. Video ini mendemonstrasikan tugas besar Algoritma dan Pemrograman tentang perbandingan Selection Sort, Shell Sort, Linear Search, dan Interpolation Search pada data tahun terbit buku perpustakaan."* | Lower-third: nama & NIM saat disebut. Backsound tipis (opsional, volume ≤ 8%) lalu *fade out*. |
| `00:30–01:15` | **Anabela** | Buka `src/DataGenerator.java` (sorot `STUDI_KASUS_DEFAULT = 2`, `1990`, `2026`, `SEED_DEFAULT = 42L`). Pindah ke terminal, jalankan `.\scripts\run.ps1` lalu pilih menu **`1`** (ringkasan dataset & distribusi). Selipkan 3 detik gambar `charts/06_distribusi_tahun_terbit.png`. | *"Studi kasus kami Perpustakaan kode dua, atribut tahun terbit 1990 sampai 2026. Data dibangkitkan sepuluh ribu elemen array satu dimensi dengan Random 42 agar hasilnya selalu sama. Di menu satu tampil dua puluh data awal, minimum 1990, dan maksimum 2026. Rentang ini cuma punya 37 tahun unik—rata-rata 270 data per tahun—dengan sebaran cukup rata. Lanjut ke sorting oleh Fajar."* | Sorot kotak merah tipis di baris `nilaiMinimum = 1990; nilaiMaksimum = 2026;`. Teks kecil di sudut: *"37 tahun unik | rata-rata 270,3 buku/tahun"*. |
| `01:15–01:50` | **Fajar** | Buka `src/SelectionSort.java` (sorot loop `j`, `comparisons++`, dan `if (minIdx != i)`). Lanjut buka `src/ShellSort.java` (sorot `for (int gap = n / 2; ...)` dan blok `while (j >= gap)` dengan `comparisons++` sebelum `if`). | *"Terima kasih, Anabela. Semua algoritma ditulis manual tanpa Arrays dot sort. Selection Sort mencari nilai terkecil lalu menukar hanya bila indeks berubah, jadi swap maksimal n minus satu, tapi perbandingan tetap n kali n minus satu bagi dua. Shell Sort memakai gap n per dua sampai satu; pengecekan batas dipisah dari perbandingan supaya saat data sudah urut, perbandingan gagal tetap terhitung."* | Split label singkat: *"Selection: O(n²) tetap"* dan *"Shell: gap n/2 → 1"*. Zoom 125% ke blok `while` ShellSort. |
| `01:50–02:20` | **Fajar** | Pindah ke terminal yang sudah terbuka di menu `Main.java`. Tekan **`2`** (demo trace kecil). Sorot sebentar hasil `Selection Sort` (`28 cmp, 3 swap`) dan `Shell Sort` (`28 cmp, 15 shift`, gap `4 → 2 → 1`). | *"Di menu dua untuk sampel delapan tahun terbit, Selection Sort menyelesaikan tujuh pass dengan 28 perbandingan dan 3 swap. Shell Sort mengurutkan bertahap lewat gap empat, dua, lalu satu, dengan 28 perbandingan dan 15 shift. Berikutnya searching dijelaskan Razya."* | Zoom output terminal ke bagian `Hasil akhir` masing-masing trace. |
| `02:20–02:55` | **Razya** | Buka `src/LinearSearch.java` (sorot loop dari indeks `0`). Pindah ke `src/InterpolationSearch.java` (sorot `if (arr[low] == arr[high])` dan rumus `pos` dengan cast `(long)`). | *"Lanjut ke searching. Linear Search memindai dari indeks nol tanpa syarat data urut. Interpolation Search wajib data ascending dan menebak posisi dari proporsi nilai. Karena cuma ada 37 tahun unik, kami pasang guard arr low sama dengan arr high supaya tidak bagi nol, plus casting long anti overflow. Cek batas bawah dan atas juga dihitung sebagai perbandingan."* | Sorot baris guard `arr[low] == arr[high]` dan rumus `pos` dengan kotak highlight kuning tipis. |
| `02:55–03:25` | **Razya** | Jalankan menu **`3`** di terminal dengan input ukuran **`10000`**, lalu uji pertama target **`2026`** (tunjuk output `Linear idx=9721` vs `Interpolation idx=9999` + catatan duplikasi `279×`). Jalankan singkat target **`2030`** (keduanya `TIDAK DITEMUKAN`). | *"Kita uji sepuluh ribu data terurut di menu tiga. Untuk 2026, Linear berhenti di indeks pertama 9721 dengan 9.722 perbandingan, sedangkan Interpolation langsung kena indeks 9999 dalam satu probe, tiga perbandingan. Keduanya valid karena 2026 muncul 279 kali. Untuk 2030 yang tidak ada, Linear mengecek sepuluh ribu elemen; Interpolation berhenti di dua cek batas. Lanjut ke hasil oleh Fajar."* | Cut cepat 1 detik saat mengetik input supaya ritme tetap padat. Overlay teks: *"2026 muncul 279× → Lin: 9721 | Int: 9999"*. |
| `03:25–04:15` | **Fajar** | Tampilkan sebentar `src/BenchmarkRunner.java` (baris `PENGULANGAN_SORTING = 7`, `BATCH_SEARCHING = 200`, `System.nanoTime()`), lalu tampilkan file `results/sorting_summary.csv` & `searching_summary.csv` di GitHub (4 detik) dan buka bergantian `charts/01_sorting_waktu_random.png`, `02_sorting_perbandingan_random.png`, `03_searching_waktu.png`, `04_searching_perbandingan.png`, plus sekilas `05_sorting_kondisi_asc_desc.png`. | *"Pengukuran memakai System nanoTime tanpa waktu cetak, warm-up JVM, tujuh pengulangan, dan batch 200 panggilan untuk searching. Semua skenario dan CSV-nya tersimpan di repositori GitHub kami. Pada sepuluh ribu data acak, Shell Sort 52,4 kali lebih cepat—0,89 milidetik dibanding 46,58 milidetik—dengan perbandingan 271,8 kali lebih sedikit. Uniknya, Shell Sort data terbalik justru lebih cepat dari acak. Untuk searching, Interpolation unggul jauh di posisi tengah, akhir, dan tidak ditemukan; Linear tetap paling sedikit perbandingan di indeks nol."* | Transisi *cross-dissolve* halus antar grafik (~6–7 detik per grafik agar angka sumbu sempat terbaca). Teks sorotan: *"n=10.000: 46,58 ms vs 0,89 ms (52,4×)"*. |
| `04:15–04:40` | **Razya** | Tampilkan kembali slide penutup berisi 3 poin kesimpulan singkat + alamat repo GitHub + nama ketiga anggota. | *"Kesimpulannya, untuk koleksi ribuan buku, pilih Shell Sort sebagai sorting in-place, dan Interpolation Search untuk pencarian berulang pada data seragam dengan guard duplikasi. Kode, CSV, grafik, laporan, dan tautan OnlineGDB ada di GitHub kami. Terima kasih, wassalamu'alaikum warahmatullahi wabarakatuh."* | Tampilkan teks jelas: `github.com/alkusuma05/tb-alpro-kel20-perpustakaan`. Tahan 2 detik sebelum fade ke hitam. |

---

## 3. Catatan Teknis Produksi Agar Video Terlihat Rapi & Natural

### Persiapan Sebelum Menekan *Record*
1. **Resolusi & frame rate:** rekam `1920×1080` (`1080p`), `30 fps`, format `.mp4` (H.264) memakai OBS Studio, Loom, atau Zoom share-screen.
2. **Keterbacaan kode & terminal:** perbesar font VS Code/IDE dan PowerShell ke **`16–18 pt`**, matikan minimap/sidebar yang tidak dipakai, tutup notifikasi Windows (*Focus Assist / Do Not Disturb*).
3. **Siapkan tab berurutan sebelum mulai** (supaya tidak buang waktu mencari file di tengah rekaman):
   - Tab 1: Slide Pembuka & Penutup (2 slide saja, warna `#1F4E79` & `#C55A11` senada grafik)
   - Tab 2: Browser — halaman Repositori GitHub `alkusuma05/tb-alpro-kel20-perpustakaan`
   - Tab 3: Editor — `DataGenerator.java`, `SelectionSort.java`, `ShellSort.java`, `LinearSearch.java`, `InterpolationSearch.java`, `BenchmarkRunner.java`
   - Tab 4: Terminal PowerShell sudah di folder `tb-alpro-kel20-perpustakaan`, siap menjalankan `.\scripts\run.ps1` (dan sudah pernah di-compile supaya langsung muncul menu!)
   - Tab 5: Folder `charts/` terbuka di image viewer berurutan `01` → `06`
4. **Kualitas audio:** pakai mikrofon earphone/headset di ruangan tenang; jarak 10–15 cm dari mulut; lakukan tes rekam 10 detik.
5. **Satu kali *dry run* dengan stopwatch:** pastikan total waktu jatuh di `04:25–04:50`. Kalau lewat `04:55`, potong jeda ketik di segmen `02:55` dan ringkas contoh trace di `01:50`.
6. **Penamaan file video:** `Video_Demo_TB_Alpro_Kelompok20_Perpustakaan.mp4`. Jika diunggah ke YouTube, set **Unlisted** (atau Google Drive: *Anyone with the link can view*).

### Opsi Cadangan Bila Harus Demo Langsung (Tanpa Video)
Cukup jalankan `.\scripts\run.ps1`:
- Menu `1` → bukti dataset `10.000`, min `1990`, max `2026`, `37` nilai unik
- Menu `2` → trace `n = 8` (per pass, per gap, per probe)
- Menu `3` → uji interaktif ukuran pilihan & target dari dosen
- Menu `5` → bukti `10/10` verifikasi otomatis lulus

---

## 4. Bank 10 Pertanyaan Antisipasi Dosen Penguji & Jawaban Tajam

1. **Mengapa jumlah perbandingan Selection Sort selalu persis `n(n-1)/2` baik di data Random, Ascending, maupun Descending?**  
   *Jawaban:* Karena loop dalam selalu berjalan dari `j = i + 1` sampai `n - 1` tanpa mekanisme berhenti lebih awal. Pengecekan `if (minIdx != i)` hanya menghilangkan *swap* kosong (jadi `0` swap saat Ascending), tetapi tidak mengurangi jumlah perbandingan (`4.950`, `499.500`, `12.497.500`, `49.995.000`).

2. **Kenapa pada `ShellSort.java` kondisi `while (j >= gap)` dipisah dari `if (arr[j - gap] > temp)`?**  
   *Jawaban:* Supaya perbandingan yang bernilai *false* tetap terhitung satu kali. Kalau `comparisons++` ditaruh di dalam badan `while (j >= gap && arr[j - gap] > temp)`, maka pada kondisi *Ascending* jumlah perbandingan akan salah tercatat `0` padahal sebenarnya tetap terjadi `120.005` perbandingan pada `n = 10.000`.

3. **Kenapa waktu eksekusi *Shell Sort* pada kondisi `Descending` (`207,7 µs`) justru lebih cepat dibanding `Random` (`889,7 µs`)?**  
   *Jawaban:* Pada urutan *gap* `n/2`, tahap pertama (`gap = 5.000`) langsung menukar blok besar separuh kanan dengan separuh kiri sehingga sebagian besar inversi langsung berkurang drastis. Hasil perbandingannya turun dari `183.923` (Random) menjadi `140.899` (Descending) dan *shift*-nya turun lebih dari separuh (`68.618` → `30.622`).

4. **Mengapa di `InterpolationSearch.java` ada pengecekan `if (arr[low] == arr[high])`?**  
   *Jawaban:* Karena penyebut rumus interpolasi adalah `arr[high] - arr[low]`. Data tahun terbit hanya punya `37` nilai unik pada `10.000` baris, sehingga rentang pencarian sangat mungkin berisi tahun yang sama persis. Tanpa guard tersebut, program bisa terkena `ArithmeticException: / by zero`.

5. **Untuk apa casting `(long)` pada rumus posisi *Interpolation Search*?**  
   *Jawaban:* Mencegah *integer overflow* saat menghitung `(target - arr[low]) * (high - low)`. Meski untuk rentang tahun `1990–2026` selisihnya kecil (`36`), casting `(long)` membuat fungsi tetap aman bila dipakai ulang pada dataset bernilai jutaan seperti harga tiket atau harga produk.

6. **Kenapa untuk target `2026` di `n = 10.000`, Linear Search mengembalikan indeks `9721` sedangkan Interpolation Search mengembalikan `9999`?**  
   *Jawaban:* Tahun `2026` muncul `279` kali (mulai indeks `9721` sampai `9999`). Linear Search berjalan dari indeks `0` sehingga berhenti di kemunculan pertama (`9721`), sedangkan rumus interpolasi langsung melompat ke `high` (`9999`). Keduanya benar karena nilainya sama-sama `2026`. Jika aplikasi perlu semua buku tahun `2026`, setelah ditemukan tinggal diperluas ke kiri dan kanan selama nilainya masih `2026`.

7. **Kenapa saat dibandingkan dengan *Interpolation Search*, *Linear Search* juga diuji pada array terurut bukan array acak?**  
   *Jawaban:* Agar perbandingan adil (*apples-to-apples*) dengan posisi dan nilai target yang sama persis. Kalau *Linear* diuji pada array acak, angka `2026` kebetulan sudah muncul di indeks `21` (hanya `22` perbandingan), padahal itu murni faktor kebetulan urutan acak. Kami tetap mencatat hasil acak vs terurut di `linear_random_vs_sorted.csv` sebagai pembanding tambahan.

8. **Bagaimana perilaku *Linear Search* dibanding *Interpolation Search* pada target `Awal` (`1990`)?**  
   *Jawaban:* Pada indeks `0`, *Linear Search* langsung cocok di perbandingan pertama (`1` perbandingan) tanpa operasi aritmetika tambahan, sementara *Interpolation Search* tetap mengecek batas bawah/atas lalu menjalankan rumus `pos` (`3` perbandingan total). Walau waktu skala nanodetik bisa sedikit berfluktuasi karena *jitter* CPU (`156,4 ns` vs `106,6 ns`), secara jumlah operasi *Linear Search* paling efisien di indeks `0`.

9. **Untuk apa *warm-up* JVM, `volatile blackhole`, dan *batch* `200×` pada pengukuran *searching*?**  
   *Jawaban:* *Warm-up* memastikan kompilasi JIT tidak mengotori run pertama; `volatile blackhole` mencegah JIT menghapus loop yang hasilnya tidak dicetak; dan *batch* `200×` membuat waktu total cukup besar dibanding resolusi jam sistem operasi (sehingga satu panggilan ~`100 ns` tetap terukur konsisten).

10. **Bagaimana kinerja *Interpolation Search* jika data perpustakaan di dunia nyata tidak seragam (misalnya 80% buku terbitan 2018–2026)?**  
    *Jawaban:* Seperti dijelaskan di Modul 4 halaman 15–16, perkiraan posisi interpolasi akan sering meleset pada data miring (*skewed*), sehingga jumlah *probe* membengkak dan kompleksitasnya bisa turun mendekati `O(n)`. Dalam kondisi data miring, *Binary Search* lebih stabil karena selalu membagi ruang pencarian menjadi dua (`O(log n)`).
