Eksperimen Praktikum 6

1. Muncul pesan `Koneksi gagal: Communications link failure` karena aplikasi tidak dapat terhubung ke server MySQL di `localhost:3306`. Pengujian ini dilakukan dengan simulasi port tertutup agar layanan MySQL lokal tetap berjalan.

2. Terjadi `IllegalStateException` dengan pesan file `config.properties` tidak ditemukan dan instruksi menyalin `config.example.properties` menjadi `config.properties`. Exception dilempar dari `KoneksiDatabase.bacaKonfigurasi()` dan tidak tertangkap di `UjiKoneksi` karena blok `catch` hanya menangkap `SQLException`.

3. Perintah `INSERT` ditolak dengan `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`. Constraint yang bekerja adalah `UNIQUE` pada kolom `kode` di tabel `buku` karena kode `PBO-001` sudah ada.

4. Terjadi `SQLException: No value specified for parameter 1` saat `ps.executeQuery()` dijalankan. Hal ini terjadi karena placeholder `?` pertama pada query belum diberi nilai.

Latihan Mandiri

MySQL menolak menghapus anggota `2410010001` (Siti Rahmah) dengan pesan `Cannot delete or update a parent row: a foreign key constraint fails`. Penolakan terjadi karena anggota tersebut masih dirujuk oleh tabel `peminjaman`, sehingga constraint foreign key `fk_peminjaman_anggota` mencegah penghapusan untuk menjaga integritas data.
