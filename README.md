# Penjadwal Belajar Menjelang ETS/EAS — Kelompok 11 FP ASD

Program Java console yang membuat jadwal belajar harian untuk mahasiswa SI ITS semester 2 dan 3.
Semua struktur data dibuat sendiri dengan array biasa.
Dari Java hanya dipakai `Scanner` untuk membaca input.

## Cara menjalankan di Visual Studio Code
1. Pastikan **Java (JDK)** sudah terpasang. Cek di terminal: `java -version`.
2. Di VS Code, pasang extension **Extension Pack for Java** (dari Microsoft) lewat menu Extensions.
3. **File → Open Folder…** lalu pilih folder `PenjadwalBelajar` ini.
4. Buka `Main.java`, lalu klik **Run** (muncul di atas `public static void main`) atau tekan **F5**.
5. Program berjalan di panel **Terminal** di bagian bawah VS Code. Ketik jawaban di sana.

Alternatif lewat terminal (di dalam folder ini):
```
javac *.java
java Main
```

## Contoh pemakaian
```
Ketik START untuk melanjutkan: START
Pilihan: 2
Nomor mata kuliah             : 6 7 10
Jenis ujian (ETS/EAS)         : EAS
Sisa hari menuju ujian        : 11 7 9
Tingkat kesulitan (1-5)       : 3 5 4
Data sudah benar? (y/n)       : y
```
Catatan: sisa hari = berapa hari lagi ujiannya (minimal 1, artinya ujian besok). Jadwal ditampilkan sebagai Hari ke-1 (hari ini), Hari ke-2, dan seterusnya. Program tidak memakai tanggal sama sekali.

## Isi file
| File | Isi | Algoritma |
|---|---|---|
| `Main.java` | Layar pembuka, menu, tutorial, input, validasi, tampilan jadwal | – |
| `DataMatkul.java` | **Dataset** 11 matkul + materi ETS/EAS (back end) | – |
| `MataKuliah.java` | Data satu matkul + rumus skor prioritas | – |
| `Materi.java` | Satu materi + daftar prasyaratnya (titik graph) | – |
| `MergeSort.java` | Urutkan matkul dari skor terbesar | **Merge Sort** |
| `GrafPrasyarat.java` | Graph prasyarat + urutan belajar | **Graph + Topological Sort** (versi Take One, tanpa antrian) |
| `Penjadwal.java` | Bagi materi ke hari secara bergiliran (standar 2/hari, naik jika mepet) | – |
| `HariBelajar.java` | Jadwal satu hari (hari ke-berapa + materinya) | – |

## Mengubah dataset
Semua data ada di `DataMatkul.java`. Cukup edit daftar materi di dalam `berurutan(...)`.
Urutan yang ditulis = urutan prasyarat (materi ke-n butuh materi ke-(n−1)).
Pengecualian: EAS **ASD, SBD, RO, dan Statprob** prasyaratnya **bercabang** dan ditulis langsung dengan `new Materi(nama, prasyarat)`.
Gambar graph-nya ada di folder `Graph_Bercabang` (SBD, RO, Statprob) dan `Submission_FPData` (ASD).
- ASD: Introduction → Sorting dan Searching, lalu Graph and Tree butuh keduanya.
- SBD: 2 titik awal (Aljabar Relasional, SQL DDL); SQL DML butuh keduanya.
- RO: Solusi Model membuka 3 cabang (Transportasi, Penugasan, Integer).
- Statprob: Distribusi Sampling butuh 3 materi; SEM butuh Uji Validitas dan Hypothesis Testing 2 Sample.

Perubahan dataset setelah laporan Graph and Data Plan: "Final Project Sistem Basis Data" (EAS SBD) dan
"Pre-Midterm Review" (ETS ASD) dihapus karena bukan materi yang dipelajari.
MPT tidak punya materi EAS, jadi ditandai `*` di tabel dan hanya bisa dipilih untuk ETS.
