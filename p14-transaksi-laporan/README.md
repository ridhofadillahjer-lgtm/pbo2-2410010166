# p14-transaksi-laporan (SiPerpus)

| | |
|---|---|
| Nama | M. Ridho Fadillah |
| NPM | 2410010166 |
| Kelas | 5B |
| Mata Kuliah | Pemrograman Berbasis Objek 2 (TIF1508) |
| Dosen | M. Edya Rosadi |
| Pertemuan | 14: Transaksi, Laporan, dan Uji Kegunaan |

## Deskripsi
Aplikasi perpustakaan berbasis Java Swing dan MySQL dengan halaman Buku, Anggota, Peminjaman, dan Laporan.

## Fitur
- Peminjaman dan pengembalian buku beserta perhitungan denda
- Laporan daftar peminjaman dengan penyaring tanggal dan status
- Rekap peminjaman per buku
- Ekspor CSV (Tugas 1) dan cetak laporan (Tugas 2)

## Cara Menjalankan
1. Nyalakan MySQL di Laragon.
2. Jalankan `pbo2_perpustakaan.sql`.
3. Buka proyek di NetBeans, lalu jalankan `AplikasiSiPerpus`.

## Jawaban Eksperimen Praktikum 6

### 1. `IS NULL` diganti `= NULL`
Tabel buku yang belum dikembalikan menjadi **kosong** (0 buku), tanpa pesan error. Dalam SQL, perbandingan `= NULL` tidak pernah bernilai benar, sehingga tidak ada baris yang lolos. Untuk memeriksa nilai kosong harus memakai `IS NULL`. Kode sudah dikembalikan seperti semula.

### 2. Anggota meminjam sampai empat kali
Peminjaman pertama sampai ketiga berhasil, sedangkan yang keempat ditolak dengan pesan: **"[salin pesan yang muncul]"**. Pesan dihasilkan oleh kelas `PeminjamanService` lewat `AturanPeminjamanException`, lalu `PeminjamanController` menampilkannya melalui `PanelPeminjaman`.

### 3. Pengembalian setelah jatuh tempo
Denda dihitung saat buku dikembalikan, dan stok bertambah. Stok di tab Buku langsung berubah tanpa menekan tombol karena event `stateChanged` pada `halamanTab` di `JendelaUtama` menjalankan `bukuController::segarkan` setiap tab dibuka, sehingga data dibaca ulang dari database.

## Jawaban Eksperimen Tugas 2

### 1. Status Terlambat (01/09/2026 sampai 30/09/2026)
Hasilnya dapat berbeda di hari lain karena status Terlambat dibandingkan dengan **tanggal hari ini**: buku belum kembali dan `jatuh_tempo` sebelum hari ini. Pada data contoh:

| Anggota | Kode Buku | Jatuh Tempo | Mulai terlambat |
|---|---|---|---|
| Nur Aisyah | PBO-001 | 12/09/2026 | 13/09/2026 |
| Ahmad Fauzi | HCI-001 | 18/09/2026 | 19/09/2026 |
| Rizky Pratama | PBO-002 | 22/09/2026 | 23/09/2026 |
| Budi Santoso | BD-001 | 02/10/2026 | 03/10/2026 |

Jika diuji pada 15/09/2026 hanya Nur Aisyah yang terlambat, sedangkan pada akhir Desember 2026 keempatnya terlambat (selama belum dikembalikan).

### 2. Kolom Denda di Excel
Dapat dijumlahkan dengan `SUM`, karena denda disimpan sebagai angka (`Long`) di TableModel dan diekspor tanpa "Rp" maupun titik pemisah ribuan. Pada data contoh September 2026 (8 transaksi), totalnya 6000.

### 3. Cetak ke Microsoft Print to PDF
PDF memuat judul `SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026` dan nomor halaman `Halaman 1` di bagian bawah.

## Hasil Test
43 test dijalankan, 0 gagal, 0 error.

| Kelas Test | Jumlah |
|---|---|
| PeminjamanServiceTest | 12 |
| PerpanjanganTest | 4 |
| EksporCsvTest | 3 |
| FormatTest | 7 |
| ValidatorTest | 17 |
| **Total** | **43** |

Modul menyebut 39 test. Selisih 4 sama dengan jumlah test di `PerpanjanganTest`.

![Test Results](screenshot/test-results.png)

## Tangkapan Layar Aplikasi
![Peminjaman](screenshot/peminjaman.png)
![Laporan](screenshot/laporan.png)

## Deklarasi Penggunaan AI
Saya menggunakan **Claude (Anthropic)** untuk:
-Mengcoding dan mencari kesalahannya. 
-Membantu Desain. 
-Memandu berdasarkan arahan modul agar lebih paham.
Penyusunan form, penerapan kode, dan pengujian aplikasi saya lakukan sendiri.