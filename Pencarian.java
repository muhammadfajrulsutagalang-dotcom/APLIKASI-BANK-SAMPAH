// Pencarian dan penyaringan data
public class Pencarian {

    // MENCARI DATA NASABAH BERDASARKAN ID
    static void cariDataNasabah() {

        String id = Utilitas.bacaTeks("Masukkan ID Nasabah: ");
        int index = Nasabah.cariNasabah(id);

        if (index != -1) {
            Tampilan.sukses("Data nasabah ditemukan!");
            Nasabah.tampilDetailNasabah(index);
        } else {
            Tampilan.gagal("Nasabah tidak ditemukan!");
        }
    }

    // MENCARI NASABAH BERDASARKAN NAMA (BOLEH SEBAGIAN)
    static void cariNamaNasabah() {

        String kata = Utilitas.bacaTeks("Masukkan nama atau sebagian nama: ").toLowerCase();
        int jumlahDitemukan = 0;

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            if (Data.namaNasabah[i].toLowerCase().contains(kata)) {
                Nasabah.tampilDetailNasabah(i);
                jumlahDitemukan++;
            }
        }

        if (jumlahDitemukan == 0) {
            Tampilan.gagal("Nasabah dengan nama tersebut tidak ditemukan!");
        } else {
            Tampilan.sukses("Ditemukan " + jumlahDitemukan + " nasabah.");
        }
    }

    // MENYARING NASABAH BERDASARKAN SALDO MINIMUM
    static void saringSaldo() {

        int batas = Utilitas.bacaIntRentang("Tampilkan nasabah dengan saldo minimal (tanpa titik): Rp",
                0, Integer.MAX_VALUE);

        int jumlahDitemukan = 0;
        int[] lebar = {5, 16, 16};
        Tampilan.kepalaTabel(new String[] {"ID", "Nama", "Saldo"}, lebar);

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            if (Data.saldoNasabah[i] >= batas) {
                Tampilan.barisTabel(new String[] {Data.idNasabah[i], Data.namaNasabah[i],
                    Utilitas.formatRupiah(Data.saldoNasabah[i])}, lebar);
                jumlahDitemukan++;
            }
        }

        Tampilan.tutupTabel(lebar);

        if (jumlahDitemukan == 0) {
            Tampilan.info("Tidak ada nasabah yang memenuhi kriteria.");
        } else {
            Tampilan.sukses("Ditemukan " + jumlahDitemukan + " nasabah.");
        }
    }

    // MENYARING TRANSAKSI BERDASARKAN JENIS SAMPAH
    static void saringJenisSampah() {

        Transaksi.tampilHargaSampah();
        int jenis = Utilitas.bacaIntRentang("Pilih jenis sampah: ", 1, Data.jumlahJenisSampah) - 1;

        if (Statistik.totalBeratJenis(jenis) == 0) {
            Tampilan.info("Belum ada transaksi untuk jenis " + Data.jenisSampah[jenis] + ".");
            return;
        }

        int[] lebar = {10, 14, 13, 16};
        Tampilan.kepalaTabel(new String[] {"Tanggal", "Nama", "Berat", "Nilai"}, lebar);

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            if (Data.jenisTransaksi[i].equals(Data.jenisSampah[jenis])) {
                int index = Nasabah.cariNasabah(Data.idNasabahTransaksi[i]);
                Tampilan.barisTabel(new String[] {Data.tanggalTransaksi[i], Data.namaNasabah[index],
                    Utilitas.formatBerat(Data.beratTransaksi[i]),
                    Utilitas.formatRupiah(Data.nilaiTransaksi[i])}, lebar);
            }
        }

        Tampilan.tutupTabel(lebar);
        Tampilan.sukses("Total berat " + Data.jenisSampah[jenis] + " : "
                + Utilitas.formatBerat(Statistik.totalBeratJenis(jenis)));
    }

    // MENU CARI DAN SARING
    static void menuCariSaring() {

        int pilihan;

        do {
            Tampilan.bersihkanLayar();
            Tampilan.menu("CARI DAN SARING DATA", new String[] {
                "[1] Cari Nasabah berdasarkan ID",
                "[2] Cari Nasabah berdasarkan Nama",
                "[3] Saring Nasabah berdasarkan Saldo",
                "[4] Saring Transaksi berdasarkan Jenis",
                "[0] Kembali"
            });

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    cariDataNasabah();
                    Tampilan.jeda();
                    break;

                case 2:
                    cariNamaNasabah();
                    Tampilan.jeda();
                    break;

                case 3:
                    saringSaldo();
                    Tampilan.jeda();
                    break;

                case 4:
                    saringJenisSampah();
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
}
