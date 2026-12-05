// Menu untuk nasabah
public class MenuNasabah {

    // MENU NASABAH
    static void menuNasabah(int index) {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("          MENU NASABAH");
            System.out.println("==================================");
            System.out.println("Selamat datang, " + Data.namaNasabah[index]);
            System.out.println("1. Profil Saya");
            System.out.println("2. Informasi Sampah");
            System.out.println("3. Saldo Tabungan");
            System.out.println("4. Riwayat Setoran");
            System.out.println("5. Katalog Produk");
            System.out.println("6. Informasi Operasional");
            System.out.println("0. Keluar");
            System.out.println("==================================");

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    profilNasabah(index);
                    break;

                case 2:
                    Transaksi.tampilHargaSampah();
                    break;

                case 3:
                    tampilSaldo(index);
                    break;

                case 4:
                    riwayatNasabah(index);
                    break;

                case 5:
                    Produk.tampilProduk();
                    break;

                case 6:
                    informasiOperasional();
                    break;

                case 0:
                    System.out.println("Anda telah keluar dari akun nasabah.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // PROFIL NASABAH
    static void profilNasabah(int index) {

        System.out.println("\n========== PROFIL SAYA ==========");
        System.out.println("ID Nasabah : " + Data.idNasabah[index]);
        System.out.println("Nama       : " + Data.namaNasabah[index]);
        System.out.println("Telepon    : " + Data.teleponNasabah[index]);
        System.out.println("Alamat     : " + Data.alamatNasabah[index]);
    }

    // SALDO NASABAH
    static void tampilSaldo(int index) {

        double totalBerat = Statistik.totalBeratNasabah(index);

        System.out.println("\n========== SALDO TABUNGAN ==========");
        System.out.println("Nama Nasabah : " + Data.namaNasabah[index]);
        System.out.println("Saldo Anda   : " + Utilitas.formatRupiah(Data.saldoNasabah[index]));
        System.out.println("Kategori     : " + Kategori.tentukanKategori(totalBerat));
        Kategori.tampilTargetKategori(totalBerat);
    }

    // RIWAYAT SETORAN NASABAH
    static void riwayatNasabah(int index) {

        System.out.println("\n========== RIWAYAT SETORAN ==========");

        boolean ditemukan = false;
        double totalBerat = 0;
        double totalNilai = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {

            if (Data.idNasabahTransaksi[i].equalsIgnoreCase(Data.idNasabah[index])) {

                ditemukan = true;

                System.out.println("----------------------------------");
                System.out.println("Tanggal      : " + Data.tanggalTransaksi[i]);
                System.out.println("Jenis Sampah : " + Data.jenisTransaksi[i]);
                System.out.println("Berat        : " + Utilitas.formatBerat(Data.beratTransaksi[i]));
                System.out.println("Nilai        : "
                        + Utilitas.formatRupiah(Data.nilaiTransaksi[i]));

                totalBerat += Data.beratTransaksi[i];
                totalNilai += Data.nilaiTransaksi[i];
            }
        }

        if (ditemukan) {
            System.out.println("----------------------------------");
            System.out.println("Total Berat Setoran : " + Utilitas.formatBerat(totalBerat));
            System.out.println("Total Nilai Setoran : "
                    + Utilitas.formatRupiah(totalNilai));
        } else {
            System.out.println("Anda belum memiliki riwayat setoran.");
        }
    }

    // INFORMASI OPERASIONAL
    static void informasiOperasional() {

        System.out.println("\n========== INFORMASI OPERASIONAL ==========");
        System.out.println("Nama       : Bank Sampah");
        System.out.println("Hari       : Senin - Sabtu");
        System.out.println("Jam Buka   : 08.00 - 16.00 WIB");
        System.out.println("Hari Libur : Minggu dan tanggal merah");
        System.out.println("Alamat     : Yogyakarta");
    }
}
