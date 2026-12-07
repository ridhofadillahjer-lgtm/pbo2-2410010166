# P11 - Akses Database dengan JDBC

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 11.
Nama: M. Ridho Fadillah (2410010166)

Proyek Maven `p11-jdbc-dasar` (package `id.ac.uniska.pbo2.p11`) yang menghubungkan aplikasi Java ke MySQL (database `pbo2_perpustakaan`) lewat JDBC.

## Isi Proyek

| File | Keterangan |
|---|---|
| `KoneksiDatabase.java` | Konfigurasi koneksi terpusat, dibaca dari `config.properties` |
| `UjiKoneksi.java` | Menguji koneksi ke MySQL |
| `CrudBukuKonsol.java` | CRUD tabel `buku` dengan `PreparedStatement` dan try-with-resources |
| `DemoSqlInjection.java` | Membandingkan login dengan penggabungan String vs `PreparedStatement` |
| `CrudAnggotaKonsol.java` | Latihan mandiri: CRUD tabel `anggota` (tambah, tampilkanSemua, cariNama, ubahEmail, hapusNpm) |
| `config.example.properties` | Contoh konfigurasi (masuk GitHub) |
| `.gitignore` | Mengecualikan `config.properties` dan `target/` |

`config.properties` (berisi kredensial asli) tidak ikut di-commit.

## Cara Menjalankan

1. Start MySQL di Laragon, lalu jalankan skrip `pbo2_perpustakaan.sql` lewat HeidiSQL.
2. Salin `config.example.properties` menjadi `config.properties`, sesuaikan user dan kata sandi.
3. Run File pada `UjiKoneksi.java` (cek koneksi), lalu `CrudBukuKonsol.java` atau `CrudAnggotaKonsol.java`.

## Tangkapan Layar Keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](img/keluaran-crud-anggota.png)

**Catatan: kenapa anggota 2410010001 tidak bisa dihapus?** Anggota itu (Siti Rahmah, id 1) masih punya riwayat di tabel `peminjaman` yang mengacu ke `anggota.id` lewat foreign key `fk_peminjaman_anggota`. MySQL menolak `DELETE` pada baris induk yang masih dipakai baris anak, supaya data peminjaman tidak jadi yatim (mengacu ke anggota yang sudah tidak ada). Agar bisa dihapus, data peminjaman anggota itu harus dihapus dulu.

## Jawaban Eksperimen Praktikum 6

**1. Klik Stop di Laragon, lalu jalankan `UjiKoneksi`. Pesan apa yang muncul?**
Muncul `Koneksi gagal: Communications link failure`, lalu keterangan bahwa paket terakhir terkirim 0 milidetik lalu dan driver belum menerima paket dari server. Artinya MySQL sedang mati jadi tidak ada yang menjawab. Program tidak crash karena `SQLException` ditangkap di `catch` pada `UjiKoneksi`, jadi pesannya cuma dicetak.

**2. Ganti nama `config.properties` jadi `config.txt`, lalu jalankan `UjiKoneksi`. Exception apa dan dari method mana?**
`IllegalStateException` dengan pesan "File config.properties tidak ditemukan...". Dilempar dari method `bacaKonfigurasi()` di `KoneksiDatabase`, yang dipanggil oleh `KoneksiDatabase.buka()` dari `UjiKoneksi.main`. Karena bukan `SQLException`, exception ini lolos dari `catch` dan program berhenti dengan stack trace.

**3. Di `CrudBukuKonsol`, ubah kode `PBO-101` jadi `PBO-001`. Kenapa INSERT ditolak? Constraint apa yang bekerja?**
Kode `PBO-001` sudah dipakai buku lain, padahal kolom `kode` di tabel `buku` dibuat `UNIQUE`. Jadi constraint **UNIQUE** yang bekerja, dan MySQL menolak dengan error `Duplicate entry 'PBO-001'` (`SQLIntegrityConstraintViolationException`). Program berhenti di `tambah(...)` sehingga data tidak masuk.

**4. Di `cariJudul`, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?**
Tanda tanya (`?`) di query `LIKE ?` tidak punya nilai, jadi `executeQuery()` melempar `SQLException` dengan pesan `No value specified for parameter 1`. Pencarian gagal dan program berhenti.

## Deklarasi Penggunaan AI

`SESUAIKAN BILA PERLU` Saya memakai Claude (Anthropic) untuk membantu menyiapkan kode proyek (termasuk `CrudAnggotaKonsol`) berdasarkan modul, serta menyusun jawaban eksperimen di README ini. Kata sandi dan kredensial database tidak saya bagikan ke layanan AI. Seluruh kode saya jalankan dan uji sendiri di NetBeans dengan MySQL Laragon.
