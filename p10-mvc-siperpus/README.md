# P10 - Class Diagram dan Struktur Proyek MVC (SiPerpus)

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 10.
Nama: M. Ridho Fadillah (2410010166)

Aplikasi data buku dengan pola MVC dan DAO di memori. Jalankan lewat `AplikasiBuku.java` (Run File).

## Struktur Paket

| Paket | Isi | Peran |
|---|---|---|
| `model` | `Buku` | Data |
| `dao` | `BukuDao` | Kontrak akses data |
| `dao.memori` | `BukuDaoMemori` | Penyimpanan di memori + data contoh |
| `view` | `PanelBuku`, `DialogBuku`, `JendelaBuku` (+ `.form`), `BukuTableModel` | Tampilan Swing dari GUI Builder |
| `controller` | `BukuController` | Penghubung view dan DAO |
| (akar) | `AplikasiBuku` | Merakit model, view, controller |

## Jawaban Eksperimen Praktikum 6

**1. Ganti `BukuDaoMemori.denganContoh()` jadi `new BukuDaoMemori()`. Apa yang tampil, kelas mana yang diubah?**
Tabel kosong dan status "Menampilkan 0 buku", karena DAO dibuat tanpa data contoh. Yang diubah cuma `AplikasiBuku` (satu baris). `BukuController`, `PanelBuku`, dan `BukuDao` tidak perlu disentuh karena controller hanya kenal interface `BukuDao`, bukan isi datanya.

**2. Tambah buku berkode `PBO-001`. Apa isi dialog yang muncul lagi setelah pesan kesalahan?**
Muncul pesan "Kode PBO-001 sudah dipakai buku lain.", lalu dialog terbuka lagi dengan **isian sebelumnya masih terisi** (kode, judul, penulis, tahun, stok), jadi tidak perlu ngetik ulang. Ini karena `BukuController.tambah()` memakai loop `while (true)` dan mengirim `isian` terakhir ke `view.tampilkanDialog(...)`. Loop berhenti kalau kode belum dipakai (`dao.cariKode(...) == null`) atau pengguna menekan Batal (hasil `null`).

**3. Pindahkan `dao.hapus` ke `PanelBuku`. Kelas apa yang harus diimpor `PanelBuku`, dan kenapa melanggar MVC?**
`PanelBuku` harus mengimpor `BukuDao` dari paket `dao` (dan butuh objek DAO-nya). Ini melanggar MVC karena view jadi tahu dan mengurus akses data, padahal view cuma boleh menyusun komponen dan menampilkan data. Aturannya view tidak memanggil DAO langsung, itu tugas controller. Akibatnya view jadi terikat ke penyimpanan data dan susah diubah atau dipakai ulang.

**4. Tambah `List<Buku> stokHabis();` pada `BukuDao`. Kelas mana yang gagal dikompilasi, dan kenapa?**
`BukuDaoMemori` yang langsung error, karena dia `implements BukuDao` tapi belum meng-override `stokHabis()`, padahal semua method interface wajib diimplementasikan. `BukuController` dan view tidak error karena mereka hanya memakai interface dan tidak memanggil method baru itu. Kalau nanti ada `BukuDaoJdbc`, kelas itu juga wajib mengimplementasikannya.

**5. Tambah tombol Cetak di tab Design `PanelBuku` tanpa event. Kelas mana yang diubah agar tombol bekerja, dan kenapa bukan `PanelBuku`?**
Yang diubah `BukuController`: pasang listener `addActionListener` ke tombol Cetak, sama seperti tombol Tambah, Ubah, dan Hapus. `PanelBuku` hanya perlu tambahan getter `getCetakButton()`. Aksi cetak tidak ditaruh di `PanelBuku` karena view tugasnya cuma tampilan, sedangkan logika aksi (ambil data dari DAO, proses, lalu update view) ada di controller.

## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk memandu langkah praktikum (penempatan kelas dan paket, penyusunan form di GUI Builder, serta perbaikan error build) dan membantu menyusun jawaban eksperimen di README ini berdasarkan kode proyek. Seluruh aplikasi saya bangun dan jalankan sendiri di NetBeans.
