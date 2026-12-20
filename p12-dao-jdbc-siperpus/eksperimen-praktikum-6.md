Eksperimen Praktikum 6

1. Buku yang ditambahkan tetap muncul saat aplikasi dibuka kembali karena data disimpan di tabel `buku` pada database MySQL. Hal ini berbeda dengan Pertemuan 10 yang memakai `BukuDaoMemori` berbasis `ArrayList` sehingga data hilang saat aplikasi ditutup.

2. Penghapusan ditolak karena buku `PBO-001` masih dirujuk oleh tabel `peminjaman` melalui constraint foreign key `fk_peminjaman_buku`. Pesan berasal dari blok `catch (SQLIntegrityConstraintViolationException e)` di `BukuDaoJdbc.hapus()`, dibungkus dalam `DataAksesException`, lalu ditampilkan oleh `BukuController.jalankan()`.

3. Muncul dialog kesalahan berjudul Tidak Dapat Diproses berisi pesan data buku gagal dibaca disertai detail `Communications link failure`. Aplikasi tidak berhenti karena exception tersebut ditangkap di `BukuController.jalankan()`.

4. Judul pada tabel langsung berubah menjadi `Pro Git Edisi 2` karena setiap kali `muatData()` dipanggil, `BukuDaoJdbc` menjalankan query `SELECT` langsung ke MySQL. Aplikasi tidak membaca data lama dari cache memori.

5. Ya, aplikasi tetap berjalan normal saat MySQL mati karena `BukuDaoMemori` hanya memakai `ArrayList` di memori dan tidak membuka koneksi ke database. `BukuController`, view, dan model tidak perlu diubah.
