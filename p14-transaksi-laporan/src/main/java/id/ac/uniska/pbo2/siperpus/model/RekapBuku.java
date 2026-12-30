package id.ac.uniska.pbo2.siperpus.model;

/** Ringkasan satu buku pada laporan rekap: jumlah peminjaman dan total denda. */
public record RekapBuku(String kode, String judul, int jumlah, long totalDenda) {
}
