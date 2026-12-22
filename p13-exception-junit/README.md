# Praktikum PBO 2 Pertemuan 13: Exception Handling dan Unit Test

## Tangkapan Layar Hasil Test
Hasil akhir setelah semua eksperimen dikembalikan: 33 test lulus.

![Tangkapan layar panel Test Results yang menunjukkan 33 test lulus](screnshoot/test-results-33-lulus.png)

![Tangkapan layar panel Output yang menunjukkan Tests run 33, Failures 0, dan BUILD SUCCESS](screnshoot/output-maven-build-success.png)

## Eksperimen Praktikum 6
1\. DENDA_PER_HARI diubah dari 1000 jadi 2000. Ada 3 test yang gagal. Pertama, hitungDendaSesuaiHariTerlambat untuk data "1, 1000" (harusnya 1000 tapi keluar 2000). Kedua, data "5, 5000" (harusnya 5000 tapi keluar 10000). Ketiga, kembaliTerlambatDikenaiDenda (harusnya 3000 tapi keluar 6000). Jadi test ini menjaga besar denda per hari. Kalau tarif diubah tanpa mengubah test, langsung ketahuan.

2\. Math.max(0, hariTerlambat) dihapus. Ada 1 test yang gagal, yaitu hitungDendaSesuaiHariTerlambat untuk data "-2, 0" (harusnya 0 tapi keluar -2000). Jadi kalau buku dikembalikan sebelum jatuh tempo, dendanya malah minus, padahal seharusnya tidak ada denda sama sekali.

3\. Pemeriksaan sudahKembali() di method kembalikan dijadikan komentar. Ada 1 test yang gagal, yaitu kembalikanDuaKaliDitolak, dengan pesan "Expected AturanPeminjamanException to be thrown, but nothing was thrown". Tanpa pemeriksaan itu, buku yang sama bisa dikembalikan berkali-kali dan stoknya ikut bertambah terus.

4\.@BeforeEach di PeminjamanServiceTest dijadikan komentar. Ada 8 test di PeminjamanServiceTest yang bermasalah (1 failure dan 7 error), sedangkan 25 test lain tetap lulus. Penyebabnya NullPointerException, karena bukuDao, anggota, dan buku tidak pernah dibuat sehingga isinya null. Satu test, pinjamDitolakJikaAnggotaTidakAda, tercatat gagal karena yang keluar NullPointerException, bukan AturanPeminjamanException yang diharapkan. Jadi @BeforeEach gunanya menyiapkan data awal yang baru untuk setiap test.

## Deklarasi Penggunaan AI
Saya memakai Claude untuk membantu memperbaiki kesalahan pada proyek p13-exception-junit, misalnya error saat build dan test, serta untuk memahami exception, logging, dan unit test JUnit, serta merapikan kalimat pada catatan eksperimen.