# P13 - Exception Handling dan Unit Test (SiPerpus)

Mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), Pertemuan 13.
Nama: M. Ridho Fadillah (2410010166)

Proyek Maven `p13-exception-junit` (package `id.ac.uniska.pbo2.siperpus`): aturan peminjaman buku dengan custom exception, logging, dan unit test JUnit 5 memakai DAO di memori (tanpa MySQL).

## Isi Proyek

| Paket | Isi |
|---|---|
| `model` | `Buku`, `Anggota`, `Peminjaman` |
| `dao`, `dao.memori` | `BukuDao`, `AnggotaDao`, `PeminjamanDao` dan implementasi memorinya |
| `service` | `PeminjamanService` (`pinjam`, `kembalikan`, `perpanjang`, `hitungDenda`) dan `AturanPeminjamanException` (checked) |
| `util` | `Validator` |
| (akar) | `DemoPeminjaman` untuk melihat exception dan log |
| test | `ValidatorTest` (17), `PeminjamanServiceTest` (12), `PerpanjanganTest` (4) |

## Method `perpanjang` (Latihan Mandiri)

`PeminjamanService.perpanjang(int peminjamanId, LocalDate tanggal)` menambah jatuh tempo 7 hari dan melempar `AturanPeminjamanException` dengan pesan jelas jika:

| Kondisi | Pesan |
|---|---|
| Peminjaman tidak ditemukan | Data peminjaman tidak ditemukan. |
| Sudah dikembalikan | Peminjaman ini sudah selesai sehingga tidak dapat diperpanjang. |
| Sudah pernah diperpanjang (selisih tanggal pinjam dan jatuh tempo lebih dari 7 hari) | Peminjaman ini sudah pernah diperpanjang. Perpanjangan hanya boleh satu kali. |
| Tanggal sudah melewati jatuh tempo | Peminjaman sudah melewati jatuh tempo (tanggal) sehingga tidak dapat diperpanjang. Kembalikan buku terlebih dahulu. |

File `PerpanjanganTest.java` tidak diubah sama sekali.

## Hasil Test

![Panel Test Results: 33 test lulus](img/test-results.png)

## Catatan Hasil Eksperimen Praktikum 6

Tiap eksperimen dijalankan satu per satu, lalu kodenya dikembalikan.

**1. `DENDA_PER_HARI` diubah menjadi 2000**
3 test gagal: `kembaliTerlambatDikenaiDenda` (`expected: <3000> but was: <6000>`) dan dua baris `hitungDendaSesuaiHariTerlambat` (kembali 1 hari, `expected: <1000> but was: <2000>`; kembali 5 hari, `expected: <5000> but was: <10000>`). Test mengunci aturan denda Rp1.000 per hari, jadi perubahan tarif langsung ketahuan. Test yang denda-nya 0 tetap lulus karena 0 x 2000 = 0.

**2. `Math.max(0, hariTerlambat) * DENDA_PER_HARI` diganti `hariTerlambat * DENDA_PER_HARI`**
1 test gagal: `hitungDendaSesuaiHariTerlambat` pada baris -2 (kembali 2 hari sebelum jatuh tempo), `expected: <0> but was: <-2000>`. Tanpa `Math.max`, kembali lebih awal menghasilkan denda negatif. Artinya test sudah menjaga batas bawah denda (tidak boleh minus).

**3. Pemeriksaan `sudahKembali()` di `kembalikan` dijadikan komentar**
1 test gagal: `kembalikanDuaKaliDitolak`, `Expected AturanPeminjamanException to be thrown, but nothing was thrown.` Pengembalian kedua tidak lagi ditolak, sehingga stok juga bisa bertambah dua kali. Test ini melindungi aturan satu peminjaman hanya boleh dikembalikan sekali.

**4. Anotasi `@BeforeEach` dihapus dari `PeminjamanServiceTest`**
8 test gagal dengan `NullPointerException` (misalnya `because "this.anggota" is null`), karena `siapkanData()` tidak dijalankan sehingga `service`, `bukuDao`, `buku`, dan `anggota` masih `null`. Hanya `hitungDendaSesuaiHariTerlambat` yang tetap lulus karena tidak memakai data itu. `@BeforeEach` memastikan setiap test mulai dari data yang sama.

## Deklarasi Penggunaan AI

Saya memakai Claude (Anthropic) untuk memandu langkah praktikum dan menyusun kerangka readme. Saya menjalankan Test dan mengambil screenshot hasilnya sendiri di NetBeans.
