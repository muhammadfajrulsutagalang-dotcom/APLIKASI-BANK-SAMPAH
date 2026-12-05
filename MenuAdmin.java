// Menu untuk admin
public class MenuAdmin {

    // MENU ADMIN
    static void menuAdmin() {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("            MENU ADMIN");
            System.out.println("==================================");
            System.out.println("1. Data Nasabah");
            System.out.println("2. Jenis dan Harga Sampah");
            System.out.println("3. Transaksi Setoran");
            System.out.println("4. Katalog Produk");
            System.out.println("5. Laporan Transaksi");
            System.out.println("6. Statistik");
            System.out.println("7. Status dan Kategori");
            System.out.println("8. Cari dan Saring Data");
            System.out.println("0. Keluar");
            System.out.println("==================================");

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
                    break;

                case 4:
                    Produk.menuKatalogAdmin();
                    break;

                case 5:
                    Transaksi.laporanTransaksi();
                    break;

                case 6:
                    Statistik.statistik();
                    break;

                case 7:
                    Kategori.tampilStatus();
                    break;

                case 8:
                    Pencarian.menuCariSaring();
                    break;

                case 0:
                    System.out.println("Kembali ke menu utama.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }
}
