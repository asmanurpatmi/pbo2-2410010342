package id.ac.uniska.pbo2.siperpus.model;

/** Satu baris rekap per buku: berapa kali dipinjam dan total dendanya. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
