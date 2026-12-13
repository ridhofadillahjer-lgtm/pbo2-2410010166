# P12 - Integrasi GUI dan Database dengan DAO (SiPerpus)

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 12.
Nama: M. Ridho Fadillah (2410010166)

Aplikasi data buku SiPerpus dengan pola MVC. Penyimpanan diganti dari memori (P10) ke MySQL lewat `BukuDaoJdbc`, tanpa mengubah view dan controller. Database: `pbo2_perpustakaan` (dari P11).

## Perubahan dari Pertemuan 10

| File | Perubahan |
|---|---|
| `config/Database.java` | Baru: satu-satunya tempat membuka koneksi, kredensial dibaca dari `config.properties` |
| `dao/DataAksesException.java` | Baru: pembungkus `SQLException` (unchecked) |
| `dao/jdbc/BukuDaoJdbc.java` | Baru: implementasi `BukuDao` dengan JDBC dan `PreparedStatement` |
| `controller/BukuController.java` | Setiap aksi dibungkus `jalankan()` supaya kegagalan database jadi pesan |
| `AplikasiBuku.java` | `BukuDaoMemori.denganContoh()` jadi `new BukuDaoJdbc()` |
| `Buku`, `BukuDao`, `PanelBuku`, `DialogBuku`, `JendelaBuku` (+ `.form`), `BukuTableModel` | Tidak berubah |

`config.properties` (kredensial asli) tidak ikut di-commit.

## Cara Menjalankan

1. Start MySQL di Laragon, pastikan database `pbo2_perpustakaan` sudah ada (skrip P11).
2. Salin `config.example.properties` menjadi `config.properties`, sesuaikan user dan kata sandi.
3. Run File pada `AplikasiBuku.java`.

## Jawaban Eksperimen Praktikum 6

**1. Tambah satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan P10.**
Bukunya tetap ada karena tersimpan di tabel `buku` MySQL. Di P10 datanya cuma di `List` memori, jadi hilang saat aplikasi ditutup dan kembali ke 5 data contoh.

**2. Pilih PBO-001 lalu Hapus. Kenapa ditolak, dan dari mana pesannya?**
PBO-001 sudah punya riwayat di tabel `peminjaman` (foreign key `fk_peminjaman_buku`), jadi MySQL melempar `SQLIntegrityConstraintViolationException`. Pesannya dari `BukuDaoJdbc.hapus()`, yang membungkusnya jadi `DataAksesException` ("Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman."). Lalu `jalankan()` di controller menangkapnya dan menampilkannya lewat `view.tampilkanKesalahan()`.

**3. Stop Laragon, lalu klik Cari. Pesan apa yang muncul?**
Muncul dialog "Data buku gagal dibaca." dengan detail `Communications link failure`. Aplikasi tidak crash karena `SQLException` dibungkus jadi `DataAksesException` dan ditangkap di `jalankan()`.

**4. UPDATE judul GIT-001 lewat HeidiSQL, lalu klik Cari. Kenapa tabel langsung berubah?**
Karena Cari memanggil `muatData()` yang menjalankan SELECT baru ke MySQL. Aplikasi tidak menyimpan salinan data, jadi perubahan dari luar langsung terbaca.

**5. Ganti jadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih jalan saat MySQL mati?**
Masih jalan, karena datanya di memori dan tidak mengakses database. Cuma satu baris di `AplikasiBuku` yang berubah, controller dan view tidak disentuh karena hanya mengenal interface `BukuDao`.

## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk memandu langkah praktikum berdasarkan modul, serta menyusun jawaban eksperimen di README ini. Kata sandi dan kredensial database tidak saya bagikan ke layanan AI. Seluruh aplikasi saya jalankan dan uji sendiri di NetBeans dengan MySQL Laragon.
