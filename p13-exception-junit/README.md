# Praktikum PBO 2 Pertemuan 13: Exception Handling dan Unit Test

Nama  : Asma Nur Patmi
NPM   : 2410010342
Proyek: p13-exception-junit (package id.ac.uniska.pbo2.siperpus)

## Cara menjalankan
1. Buka proyek di NetBeans, lalu Clean and Build (perlu internet agar JUnit terunduh).
2. Klik kanan proyek, pilih Test. Hasil yang benar: 33 test lulus.
3. Demo exception dan log: Run File DemoPeminjaman.java.

## Latihan Mandiri: Perpanjangan
Method perpanjang(int peminjamanId, LocalDate tanggal) ada di PeminjamanService. Aturannya:
1. Data peminjaman harus ada, kalau tidak ada ditolak.
2. Peminjaman yang sudah dikembalikan ditolak.
3. Kalau tanggal perpanjangan sudah lewat jatuh tempo, ditolak.
4. Kalau selisih tanggal pinjam dan jatuh tempo sudah lebih dari 7 hari, berarti sudah pernah
   diperpanjang, jadi ditolak.
5. Kalau lolos semua, jatuh tempo ditambah 7 hari dan disimpan lewat DAO.
Setiap penolakan melempar AturanPeminjamanException dengan pesan yang jelas.

## Eksperimen Praktikum 6
(Isi angka dan nama test sesuai yang benar-benar muncul di Test Results komputer saya.)

1. DENDA_PER_HARI diubah menjadi 2000.
   Test yang gagal: kembaliTerlambatDikenaiDenda (harapan 3000, hasil 6000) dan dua baris
   hitungDendaSesuaiHariTerlambat, yaitu "1, 1000" dan "5, 5000". Artinya test menjaga nilai denda
   per hari, jadi kalau tarifnya berubah tanpa test ikut diubah, ketahuan.

2. Math.max(0, hariTerlambat) dihapus.
   Test yang gagal: hitungDendaSesuaiHariTerlambat baris "-2, 0" (harapan 0, hasil -2000). Artinya
   anggota yang mengembalikan lebih awal malah mendapat denda negatif, padahal seharusnya tidak ada denda.

3. Pemeriksaan sudahKembali() di kembalikan dijadikan komentar.
   Test yang gagal: kembalikanDuaKaliDitolak, karena pengembalian kedua tidak melempar exception.
   Artinya buku yang sama bisa dikembalikan berkali-kali dan stoknya ikut bertambah terus.

4. @BeforeEach di PeminjamanServiceTest dihapus.
   Test yang gagal: 8 test di PeminjamanServiceTest dengan NullPointerException, karena bukuDao,
   service, dan data lain tidak pernah dibuat. Test hitungDenda tetap lulus karena hanya memanggil
   method static. Artinya @BeforeEach yang menyiapkan data awal untuk setiap test.

## Deklarasi Penggunaan AI
Saya memakai Claude untuk membantu menyusun proyek p13-exception-junit berdasarkan modul P13, termasuk
method perpanjang, dan untuk memahami exception, logging, serta unit test JUnit. Test dan eksperimen
saya jalankan sendiri di komputer saya.
