# Praktikum PBO 2 Pertemuan 12: Integrasi GUI dan Database dengan DAO

## Eksperimen Praktikum 6

1\. Buku PBO-101 yang saya tambahkan masih ada setelah aplikasi ditutup dan dijalankan lagi. Di Pertemuan 10 datanya hilang karena hanya disimpan di List (memori). Sekarang datanya tersimpan di tabel buku di MySQL, jadi tidak ikut hilang.

2\. Penghapusan buku PBO-001 ditolak dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." Penolakan itu datang dari MySQL, karena foreign key fk_peminjaman_buku di tabel peminjaman masih merujuk ke buku tersebut. Pesan yang tampil berasal dari BukuDaoJdbc.hapus(), yang menangkap SQLIntegrityConstraintViolationException lalu membungkusnya menjadi DataAksesException dengan pesan yang mudah dipahami.

3\. Muncul dialog "Data buku gagal dibaca." dengan detail Communications link failure, tetapi aplikasi tidak berhenti. Setelah MySQL dinyalakan lagi, tombol Cari kembali berfungsi normal.

4\. Judul GIT-001 langsung berubah menjadi "Pro Git Edisi 2" tanpa menutup aplikasi. Hal ini terjadi karena setiap tombol Cari ditekan, muatData() menjalankan SELECT baru ke database, sehingga yang tampil selalu data terbaru. Setelah percobaan, judulnya saya kembalikan menjadi "Pro Git".

5\. Aplikasi tetap berjalan walaupun MySQL mati dan menampilkan 5 buku contoh. Data tersebut berasal dari List di memori, jadi tidak memerlukan koneksi database. Yang diubah hanya satu baris di AplikasiBuku, sedangkan view dan controller tidak diubah. Setelah percobaan, baris itu saya kembalikan ke BukuDaoJdbc.