// Menu untuk nasabah
public class MenuNasabah {

    // MENU NASABAH
    static void menuNasabah(int index) {

        int pilihan;

        do {
            Tampilan.bersihkanLayar();
            Tampilan.menu("MENU NASABAH - " + Data.namaNasabah[index], new String[] {
                "[1] Profil Saya",
                "[2] Informasi Sampah",
                "[3] Saldo Tabungan",
                "[4] Riwayat Setoran",
                "[5] Katalog Produk",
                "[6] Informasi Operasional",
                "[0] Keluar"
            });

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    profilNasabah(index);
                    Tampilan.jeda();
                    break;

                case 2:
                    Transaksi.tampilHargaSampah();
                    Tampilan.jeda();
                    break;

                case 3:
                    tampilSaldo(index);
                    Tampilan.jeda();
                    break;

                case 4:
                    riwayatNasabah(index);
                    Tampilan.jeda();
                    break;

                case 5:
                    Produk.tampilProduk();
                    Tampilan.jeda();
                    break;

                case 6:
                    informasiOperasional();
                    Tampilan.jeda();
                    break;

                case 0:
                    break;

                default:
                    Tampilan.gagal("Pilihan tidak tersedia!");
                    Tampilan.jeda();
            }

        } while (pilihan != 0);
    }

    // PROFIL NASABAH
    static void profilNasabah(int index) {

        Tampilan.judul("PROFIL SAYA");
        Tampilan.kartu(new String[] {"ID Nasabah", "Nama", "Telepon", "Alamat"},
                new String[] {Data.idNasabah[index], Data.namaNasabah[index],
                    Data.teleponNasabah[index], Data.alamatNasabah[index]});
    }

    // SALDO NASABAH
    static void tampilSaldo(int index) {

        double totalBerat = Statistik.totalBeratNasabah(index);

        Tampilan.judul("SALDO TABUNGAN");
        Tampilan.kartu(new String[] {"Nama Nasabah", "Saldo Anda", "Total Setoran", "Kategori"},
                new String[] {Data.namaNasabah[index],
                    Utilitas.formatRupiah(Data.saldoNasabah[index]),
                    Utilitas.formatBerat(totalBerat), Kategori.tentukanKategori(totalBerat)});
        Kategori.tampilTargetKategori(totalBerat);
    }

    // RIWAYAT SETORAN NASABAH
    static void riwayatNasabah(int index) {

        Tampilan.judul("RIWAYAT SETORAN");

        double totalBerat = Statistik.totalBeratNasabah(index);

        if (totalBerat == 0) {
            Tampilan.info("Anda belum memiliki riwayat setoran.");
            return;
        }

        int[] lebar = {10, 14, 13, 16};
        double totalNilai = 0;
        Tampilan.kepalaTabel(new String[] {"Tanggal", "Jenis Sampah", "Berat", "Nilai"}, lebar);

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            if (Data.idNasabahTransaksi[i].equalsIgnoreCase(Data.idNasabah[index])) {
                Tampilan.barisTabel(new String[] {Data.tanggalTransaksi[i], Data.jenisTransaksi[i],
                    Utilitas.formatBerat(Data.beratTransaksi[i]),
                    Utilitas.formatRupiah(Data.nilaiTransaksi[i])}, lebar);
                totalNilai += Data.nilaiTransaksi[i];
            }
        }

        Tampilan.tutupTabel(lebar);
        Tampilan.kartu(new String[] {"Total Berat Setoran", "Total Nilai Setoran"},
                new String[] {Utilitas.formatBerat(totalBerat), Utilitas.formatRupiah(totalNilai)});
    }

    // INFORMASI OPERASIONAL
    static void informasiOperasional() {

        Tampilan.judul("INFORMASI OPERASIONAL");
        Tampilan.kartu(new String[] {"Nama", "Hari", "Jam Buka", "Hari Libur", "Alamat"},
                new String[] {"Bank Sampah", "Senin - Sabtu", "08.00 - 16.00 WIB",
                    "Minggu & tgl merah", "Yogyakarta"});
    }
}
