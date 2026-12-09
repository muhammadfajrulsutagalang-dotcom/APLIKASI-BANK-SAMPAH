// Menu untuk admin
public class MenuAdmin {

    // MENU ADMIN
    static void menuAdmin() {

        int pilihan;

        do {
            Tampilan.bersihkanLayar();
            Tampilan.menu("MENU ADMIN", new String[] {
                "[1] Data Nasabah",
                "[2] Jenis dan Harga Sampah",
                "[3] Transaksi Setoran",
                "[4] Katalog Produk",
                "[5] Laporan Transaksi",
                "[6] Statistik",
                "[7] Status dan Kategori",
                "[8] Cari dan Saring Data",
                "[0] Keluar"
            });

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    Nasabah.menuDataNasabah();
                    break;

                case 2:
                    Transaksi.menuHargaSampah();
                    break;

                case 3:
                    Transaksi.transaksiSetoran();
                    Tampilan.jeda();
                    break;

                case 4:
                    Produk.menuKatalogAdmin();
                    break;

                case 5:
                    Transaksi.laporanTransaksi();
                    Tampilan.jeda();
                    break;

                case 6:
                    Statistik.statistik();
                    Tampilan.jeda();
                    break;

                case 7:
                    Kategori.tampilStatus();
                    Tampilan.jeda();
                    break;

                case 8:
                    Pencarian.menuCariSaring();
                    break;

                case 0:
                    break;

                default:
                    Tampilan.gagal("Pilihan tidak tersedia!");
                    Tampilan.jeda();
            }

        } while (pilihan != 0);
    }
}
