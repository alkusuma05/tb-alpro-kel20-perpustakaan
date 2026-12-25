# Panduan Unggah ke GitHub & Rekomendasi Riwayat Commit

Repositori ini dirancang siap unggah langsung dari folder `tb-alpro-kel20-perpustakaan/` (tanpa membawa file PDF modul perkuliahan berukuran besar).

## 1. Buat Repositori Baru di GitHub
- **Nama repositori:** `tb-alpro-kel20-perpustakaan`
- **Deskripsi:** `Implementasi dan perbandingan Selection Sort, Shell Sort, Linear Search, dan Interpolation Search (Java) pada studi kasus Tahun Terbit buku perpustakaan - Kelompok 20 Kelas E.`
- **Visibilitas:** Public (agar dosen/asisten bisa membuka tautan langsung dari spreadsheet)
- Jangan centang *Add a README*, *.gitignore*, atau *license* karena ketiganya sudah tersedia di folder lokal.

## 2. Langkah Push dari PowerShell

```powershell
cd "d:\Tugas Besar Algoritma Pemograman\tb-alpro-kel20-perpustakaan"

git init -b main
git add .
git status   # pastikan folder out/ dan file .class tidak ikut masuk
git commit -m "chore: inisialisasi repositori tugas besar kelompok 20"
git remote add origin https://github.com/<USERNAME_GITHUB>/tb-alpro-kel20-perpustakaan.git
git push -u origin main
```

Setelah push selesai:
1. Ganti placeholder `[ISI LINK COLAB SETELAH DIUNGGAH]` di `README.md` dengan tautan Google Colab langsung:
   `https://colab.research.google.com/github/<USERNAME_GITHUB>/tb-alpro-kel20-perpustakaan/blob/main/notebooks/TB_Alpro_Kelompok20_Perpustakaan.ipynb`
2. Ganti placeholder `[ISI LINK GOOGLE DRIVE]` dan `[ISI LINK YOUTUBE / GOOGLE DRIVE]` di `README.md` setelah laporan PDF & video demo selesai diunggah.
3. Buka tab **Actions** di GitHub untuk memastikan workflow `Java Compile & Verify` berstatus hijau.

## 3. Contoh Riwayat Commit Bertahap (Selaras Jadwal Minggu 1–3)

Jika ingin commit terpisah per tahap pengembangan (lebih rapi daripada 1 commit besar):

```text
Minggu 1:
- feat(data): tambahkan DataGenerator studi kasus perpustakaan dan DatasetHelper
- chore: tambahkan struktur folder repositori, .gitignore, dan LICENSE

Minggu 2:
- feat(sort): implementasi manual SelectionSort dan ShellSort beserta mode trace
- feat(search): implementasi LinearSearch dan InterpolationSearch aman duplikat
- feat(bench): tambahkan Metrics, BenchmarkRunner, dan menu interaktif Main
- test(bench): tambahkan hasil benchmark CSV dan verifikasi otomatis 10/10

Minggu 3:
- feat(viz): tambahkan generate_charts.py dan 6 grafik perbandingan 300 DPI
- docs(colab): tambahkan notebook interaktif Google Colab 34 sel
- docs: tambahkan laporan lengkap, matriks penilaian 100%, skrip video, dan README
- ci: tambahkan compile check dan verifikasi otomatis JDK 17 di GitHub Actions
```

## 4. Checklist Sebelum Link Dimasukkan ke Spreadsheet Kelas
- [ ] Repositori berstatus **Public** dan bisa dibuka di mode *Incognito*.
- [ ] Keenam grafik di `README.md` tampil normal (tidak broken image).
- [ ] Link Google Colab, link Laporan PDF, dan link Video Demo (≤ 5 menit) semuanya sudah aktif dan diberi akses **Anyone with the link can view**.
- [ ] Nama dan NIM ketiga anggota di `README.md`, Cover Laporan, dan Notebook sudah benar.
