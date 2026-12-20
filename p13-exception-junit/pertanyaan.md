Pertanyaan Refleksi P13

1. `AturanPeminjamanException` dibuat checked karena pelanggaran aturan bisnis seperti stok habis atau batas pinjam adalah kondisi wajar yang wajib ditangani pemanggil, misalnya dengan memberi tahu pengguna. `DataAksesException` dibuat unchecked karena kegagalan teknis database jarang dapat diperbaiki di setiap titik pemanggilan.

2. Pesan untuk pengguna ditulis dengan bahasa yang mudah dipahami tanpa detail teknis, misalnya stok buku sedang habis. Catatan log dari `java.util.logging` berisi informasi teknis untuk pelacakan seperti ID peminjaman, NPM, kode buku, atau detail error guna membantu programmer melakukan debugging.

3. Agar pengujian berjalan cepat, terisolasi, dapat diulang dengan data awal yang sama, dan tidak bergantung pada server MySQL. `PeminjamanService` hanya bergantung pada interface DAO sehingga dapat diuji memakai DAO di memori.

4. Test yang gagal adalah `hitungDendaSesuaiHariTerlambat[1]` dengan hasil diharapkan `0` tetapi aktual `-2000`. Kegagalan itu berarti pengembalian 2 hari sebelum jatuh tempo menghasilkan denda negatif karena tidak ada batas minimal nol dari `Math.max(0, hariTerlambat)`.

5. Test berperan sebagai spesifikasi kebutuhan yang jelas sebelum kode ditulis dan mencegah salah paham terhadap aturan bisnis. Selain itu, programmer langsung mendapat kepastian apakah implementasi sudah benar dan menjaga fitur lama tidak rusak saat kode diubah.
