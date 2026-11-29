# Pertemuan PBO P010 Class Diagram dan MVC

## Eksperimen Praktikum 6
1\. Saat aplikasi dibuka, tabel buku tidak menampilkan data dan status berubah menjadi "Menampilkan 0 buku". Tombol Ubah dan Hapus juga tidak bisa digunakan. Kelas yang perlu diubah hanya AplikasiBuku.

2\. Saat menambahkan buku dengan kode PBO-001, muncul pesan bahwa kode tersebut sudah digunakan. Setelah menekan OK, dialog tambah buku muncul kembali dan data yang sebelumnya diisi masih tersimpan.

3\. PanelBuku perlu mengimpor BukuDao jika pemanggilan dao.hapus dipindahkan ke sana. Menurut saya, cara ini kurang sesuai dengan pola MVC karena view seharusnya hanya mengurus tampilan dan menerima aksi pengguna. Untuk pengelolaan data tetap menjadi tugas controller melalui DAO.

4\. Kelas yang mengalami error saat dikompilasi adalah BukuDaoMemori. Hal ini karena ada method baru, yaitu stokHabis(), yang belum dibuat di dalam kelas tersebut. Sementara itu, controller dan view tidak perlu diubah karena keduanya hanya menggunakan interface BukuDao.

5\. Agar tombol Cetak bisa digunakan, BukuController perlu ditambahkan listener dan fungsi untuk menjalankan perintah cetak. PanelBuku tidak perlu mengatur proses tersebut karena tugasnya hanya menampilkan komponen, sedangkan aksi dari tombol ditangani oleh controller.

## Deklarasi Penggunaan AI
Saya menggunakan AI (ChatGPT) untuk membantu mengarahkan pengerjaan praktikum sesuai langkah-langkah pada modul dan menjelaskan materi pola MVC agar saya lebih mudah memahami materi yang dipelajari.