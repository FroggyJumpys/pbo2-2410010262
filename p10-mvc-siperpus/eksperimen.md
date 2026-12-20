Eksperimen P10

1. Tabel buku tampil kosong dan label status menampilkan `Menampilkan 0 buku`. Hanya kelas `AplikasiBuku` yang perlu diubah, karena `PanelBuku`, `JendelaBuku`, `BukuController`, dan `BukuDao` tidak bergantung pada cara data awal diisi.

2. Muncul dialog kesalahan dengan pesan kode `PBO-001` sudah dipakai buku lain. Setelah pesan ditutup, dialog Tambah Buku dibuka kembali dengan seluruh isian sebelumnya tetap terisi sehingga pengguna tidak perlu mengetik ulang.

3. `PanelBuku` harus mengimpor `BukuDao` dan menyimpan referensinya. Hal ini melanggar pola MVC karena view seharusnya hanya menampilkan data dan menerima input, bukan mengakses data secara langsung melalui DAO.

4. Kelas `BukuDaoMemori` langsung gagal dikompilasi, begitu juga implementasi `BukuDao` lain nantinya. Setiap kelas yang mengimplementasikan interface `BukuDao` wajib menyediakan isi untuk semua method yang ada pada kontrak interface tersebut.

5. Kelas yang perlu diubah untuk memberi aksi adalah `BukuController`, serta menambahkan getter `getCetakButton()` di `PanelBuku` agar controller bisa memasang listener. Logika aksi tidak diletakkan di `PanelBuku` karena dalam pola MVC penanganan event bisnis adalah tanggung jawab controller, bukan view.
