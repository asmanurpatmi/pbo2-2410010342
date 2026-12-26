# Praktikum PBO 2 Pertemuan 14: Transaksi, Laporan, dan Uji Kegunaan

## Hasil Test

Tangkapan layar panel Test Results: 43 test lulus, tanpa gagal dan tanpa error.

![Hasil test P14: 43 test lulus](screenshot/test-results-lulus.png)

Modul menyebut 39 test, sedangkan hasil di komputer saya 43. Selisihnya 4 test, yaitu `PerpanjanganTest` untuk method `perpanjang` dari P13 yang tidak ada di proyek acuan modul (43 - 4 = 39).

Rincian: `PeminjamanServiceTest` 12, `PerpanjanganTest` 4, `ValidatorTest` 17, `FormatTest` 7, dan `EksporCsvTest` 3.

## Eksperimen Praktikum 6
1\. Pada bagian `LaporanDaoJdbc.peminjamanAktif`, `IS NULL` diganti menjadi `= NULL`. Setelah dijalankan, tabel "Buku yang Belum Dikembalikan" di halaman Peminjaman menjadi kosong, padahal masih ada empat buku yang belum dikembalikan. Hal ini terjadi karena SQL tidak bisa menggunakan tanda `=` untuk membandingkan nilai NULL. Untuk kondisi tersebut harus menggunakan `IS NULL`. Setelah percobaan, kode dikembalikan seperti semula.

2\. Peminjaman dilakukan kepada anggota yang sama sampai empat kali. Siti Rahmah berhasil meminjam tiga buku, yaitu BD-001, GIT-001, dan HCI-001. Namun, saat mencoba meminjam buku keempat, muncul peringatan bahwa Siti Rahmah sudah meminjam 3 buku dan harus mengembalikan salah satunya terlebih dahulu. Peringatan ini berasal dari `PeminjamanService` melalui `AturanPeminjamanException`, kemudian ditampilkan oleh `PeminjamanController` di `PanelPeminjaman`.

3\. Buku Core Java Fundamentals milik Nur Aisyah yang jatuh tempo pada 12/09/2026 dikembalikan pada 26/12/2026. Denda yang dikenakan sebesar Rp105.000 karena terlambat selama 105 hari dengan denda Rp1.000 per hari. Setelah pengembalian, stok PBO-001 bertambah dari 2 menjadi 3. Saat tab Buku dibuka, stok langsung berubah tanpa perlu menekan tombol apa pun. Hal ini karena `JendelaUtama` otomatis memuat ulang data setiap kali tab dibuka melalui `halamanTabStateChanged`, yang memanggil `BukuController.segarkan`. Penambahan stok sendiri dilakukan oleh `PeminjamanService.kembalikan` saat proses pengembalian.

## Eksperimen Tugas 2
1\. Laporan dibuat dengan rentang tanggal 01/09/2026 sampai 30/09/2026 dan status Terlambat. Hasilnya terdapat 3 transaksi atas nama Ahmad Fauzi, Rizky Pratama, dan Budi Santoso, dengan total denda Rp0. Nur Aisyah sudah tidak muncul karena bukunya telah dikembalikan pada percobaan sebelumnya. Hasil laporan bisa berbeda jika dijalankan pada hari lain karena status Terlambat ditentukan berdasarkan perbandingan tanggal jatuh tempo dengan tanggal saat ini (`LocalDate.now()`), bukan berdasarkan status yang tersimpan di database.

2\. Laporan diekspor ke CSV, kemudian dibuka menggunakan Excel. Pada kolom Denda, nilainya tampil sebagai angka biasa, seperti 3000 dan 105000, bukan dalam format rupiah seperti Rp3.000. Saat menggunakan rumus `=SUM` pada kolom tersebut, hasilnya adalah 111000. Artinya, data denda tetap terbaca sebagai angka dan bisa dijumlahkan di Excel. Format rupiah hanya digunakan saat menampilkan data pada tabel melalui `RupiahRenderer`.

3\. Laporan dicetak menggunakan Microsoft Print to PDF. Hasil PDF menampilkan judul "SiPerpus, Daftar Peminjaman" beserta rentang tanggal di bagian atas dan nomor halaman "Halaman 1" di bagian bawah. Namun, saat menggunakan ukuran kertas portrait, bagian kanan judul terpotong karena tabel diperkecil agar muat pada halaman, sedangkan judul tidak ikut menyesuaikan ukurannya. Setelah menggunakan ukuran landscape, judul dapat tampil dengan utuh.

## Deklarasi Penggunaan AI
Saya memakai Claude untuk membantu menjelaskan isi proyek p14-transaksi-laporan berdasarkan modul P14, serta untuk merapikan kalimat pada catatan eksperimen.