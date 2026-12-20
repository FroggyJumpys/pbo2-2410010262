Eksperimen Praktikum 6

1. Tabel buku yang belum dikembalikan menjadi kosong karena di dalam SQL perbandingan `= NULL` tidak pernah bernilai benar. Setelah pengamatan selesai, query dikembalikan lagi ke `IS NULL`.

2. Pada percobaan keempat muncul peringatan bahwa anggota sudah meminjam 3 buku dan harus mengembalikan salah satu buku terlebih dahulu. Pesan tersebut dilempar oleh `PeminjamanService.pinjam()` melalui `AturanPeminjamanException`, lalu ditampilkan `PeminjamanController` memakai dialog peringatan.

3. Stok buku langsung bertambah tanpa menekan tombol apa pun karena `JendelaUtama.halamanTabStateChanged()` memanggil `bukuController::segarkan` setiap kali tab dipilih. Data buku otomatis dibaca ulang dari database.

Eksperimen Tugas 2

1. Hasilnya bergantung pada tanggal hari ini (`LocalDate.now()`) sebagai tanggal acuan untuk membandingkan jatuh tempo. Jika dicoba pada hari yang berbeda, jumlah peminjaman yang berstatus terlambat dapat berubah.

2. Ya, kolom Denda dapat dijumlahkan dengan rumus `SUM` di Excel karena `TableModel` menyimpan nilainya sebagai angka `Long`, bukan teks `Rp3.000`. Pemisah titik koma dan penanda UTF-8 juga membuat kolom terpisah rapi pada Excel pengaturan Indonesia.

3. Hasil PDF menampilkan seluruh kolom tabel yang disesuaikan lebar halaman (`FIT_WIDTH`), judul header berisi nama aplikasi beserta jenis laporan dan rentang tanggal, serta nomor halaman di bagian bawah.

Pertanyaan Refleksi:

1. Karena pengguna membutuhkan informasi yang mudah dibaca seperti NPM, nama anggota, kode, dan judul buku yang tersimpan di tabel `anggota` dan `buku`. Tabel `peminjaman` hanya menyimpan angka ID foreign key saja.

2. Agar nilainya bisa diurutkan sebagai angka dan langsung dihitung di Excel misalnya dengan rumus `SUM` setelah diekspor ke CSV. Pemformatan menjadi teks rupiah cukup dilakukan oleh `RupiahRenderer` pada tampilan tabel.

3. Hasil uji kegunaan menjadi bias karena tidak lagi mengukur kemudahan aplikasi bagi pengguna baru. Masalah desain atau penamaan tombol yang membingungkan jadi tidak terungkap.

4. Agar kedua perubahan bersifat atomik, artinya sama-sama berhasil atau sama-sama dibatalkan (rollback) jika terjadi kegagalan. Hal ini mencegah data tidak konsisten seperti peminjaman tercatat tetapi stok buku tidak berkurang.
