# Praktikum PBO 2 Pertemuan 11: Akses Database dengan JDBC

## Tangkapan Layar
Keluaran CrudAnggotaKonsol:

![Keluaran CrudAnggotaKonsol](srenshoot/Screenshot-Keluaran-CrudAnggotaKonsol.png)

Jawaban kenapa MYSQL menolak? Karena anggota tersebut masih memiliki data peminjaman. Hal ini terjadi karena kolom anggota_id pada tabel peminjaman terhubung dengan tabel anggota melalui foreign key, sehingga anggota tidak bisa dihapus selama data peminjamannya masih ada.

## Eksperimen Praktikum 6
1\. Saat MySQL dihentikan di Laragon dan UjiKoneksi dijalankan, muncul pesan Communications link failure. Ini karena MySQL tidak aktif, jadi program gagal terhubung ke database. Error ditangkap oleh catch SQLException.

2\. Saat config.properties diubah menjadi config.txt, muncul IllegalStateException karena file konfigurasi tidak ditemukan. Error berasal dari method bacaKonfigurasi() di class KoneksiDatabase, sehingga program berhenti.

3\. Saat kode PBO-101 diubah menjadi PBO-001, INSERT gagal karena kode tersebut sudah dipakai buku "Core Java Fundamentals". Kolom kode memiliki aturan UNIQUE, jadi kode buku tidak boleh sama.

4\. Jika baris ps.setString(1, "%" + kata + "%") dihapus, muncul SQLException karena tanda tanya (?) pada query belum diberi nilai. Akibatnya, pencarian gagal dan proses penghapusan tidak bisa dilanjutkan. Buku PBO-101 masih tersimpan di database.

## Deklarasi AI
Saya menggunakan AI (Claude) untuk membantu memahami materi praktikum, serta memberikan arahan dalam pengerjaan tugas mandiri dan pembuatan kode CRUDAnggotaKonsol.