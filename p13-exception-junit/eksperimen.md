Eksperimen Praktikum 6

Pengujian dijalankan pada `PeminjamanServiceTest` sebanyak 12 test dengan `mvn test -Dtest=PeminjamanServiceTest`, lalu kode dikembalikan seperti semula setelah tiap eksperimen.

1. Ketika `DENDA_PER_HARI` diubah menjadi `2000`, hasil pengujian mencatat 3 kegagalan yaitu `hitungDendaSesuaiHariTerlambat[3]` (diharapkan `1000`, aktual `2000`), `hitungDendaSesuaiHariTerlambat[4]` (diharapkan `5000`, aktual `10000`), dan `kembaliTerlambatDikenaiDenda` (diharapkan `3000`, aktual `6000`). Hal ini terjadi karena tarif denda menjadi dua kali lipat dari aturan Rp1.000 per hari.

2. Ketika `Math.max(0, hariTerlambat) * DENDA_PER_HARI` diganti menjadi `hariTerlambat * DENDA_PER_HARI`, 1 test gagal yaitu `hitungDendaSesuaiHariTerlambat[1]` untuk selisih `-2` hari dengan pesan diharapkan `0` tetapi aktual `-2000`. Pengembalian lebih cepat dari jatuh tempo menghasilkan denda negatif karena tidak dibatasi minimal `0`.

3. Ketika pemeriksaan `sudahKembali()` pada `kembalikan()` dijadikan komentar, 1 test gagal yaitu `kembalikanDuaKaliDitolak` karena `AturanPeminjamanException` tidak dilempar. Tanpa pemeriksaan tersebut, buku yang sudah selesai dipinjam bisa dikembalikan dua kali sehingga stok ikut bertambah dua kali.

4. Ketika anotasi `@BeforeEach` dihapus pada `PeminjamanServiceTest`, hanya 4 test `hitungDendaSesuaiHariTerlambat` yang lulus karena method tersebut bersifat static. Delapan test lainnya gagal atau error akibat `NullPointerException`, yaitu `pinjamDitolakJikaAnggotaTidakAda`, `pinjamDitolakJikaMencapaiBatas`, `pinjamDitolakJikaStokHabis`, `pinjamMengurangiStokDanMenetapkanJatuhTempo`, `kembaliTepatWaktu`, `kembaliTerlambatDikenaiDenda`, `kembalikanDuaKaliDitolak`, dan `tanggalKembaliSebelumPinjamDitolak`, karena `siapkanData()` tidak dijalankan sebelum tiap test.
