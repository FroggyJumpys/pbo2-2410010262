package id.ac.uniska.pbo2.siperpus.model;

/** Rekap jumlah peminjaman dan total denda untuk satu judul buku. */
public record RekapBuku(String kode, String judul, int jumlah, long totalDenda) {
}
