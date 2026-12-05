// Pencarian dan penyaringan data
public class Pencarian {

    // MENCARI DATA NASABAH BERDASARKAN ID
    static void cariDataNasabah() {

        String id = Utilitas.bacaTeks("Masukkan ID Nasabah: ");
        int index = Nasabah.cariNasabah(id);

        if (index != -1) {
            System.out.println("\nData nasabah ditemukan!");
            Nasabah.tampilDetailNasabah(index);
        } else {
            System.out.println("Nasabah tidak ditemukan!");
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
            System.out.println("Nasabah dengan nama tersebut tidak ditemukan!");
        } else {
            System.out.println("Ditemukan " + jumlahDitemukan + " nasabah.");
        }
    }

    // MENYARING NASABAH BERDASARKAN SALDO MINIMUM
    static void saringSaldo() {

        int batas = Utilitas.bacaIntRentang("Tampilkan nasabah dengan saldo minimal (tanpa titik): Rp",
                0, Integer.MAX_VALUE);

        int jumlahDitemukan = 0;

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            if (Data.saldoNasabah[i] >= batas) {
                System.out.println(Data.idNasabah[i] + " - " + Data.namaNasabah[i]
                        + " - " + Utilitas.formatRupiah(Data.saldoNasabah[i]));
                jumlahDitemukan++;
            }
        }

        if (jumlahDitemukan == 0) {
            System.out.println("Tidak ada nasabah yang memenuhi kriteria.");
        } else {
            System.out.println("Ditemukan " + jumlahDitemukan + " nasabah.");
        }
    }

    // MENYARING TRANSAKSI BERDASARKAN JENIS SAMPAH
    static void saringJenisSampah() {

        Transaksi.tampilHargaSampah();
        int jenis = Utilitas.bacaIntRentang("Pilih jenis sampah: ", 1, Data.jumlahJenisSampah) - 1;
        int jumlahDitemukan = 0;

        for (int i = 0; i < Data.jumlahTransaksi; i++) {
            if (Data.jenisTransaksi[i].equals(Data.jenisSampah[jenis])) {
                int index = Nasabah.cariNasabah(Data.idNasabahTransaksi[i]);
                System.out.println(Data.tanggalTransaksi[i] + " - " + Data.namaNasabah[index]
                        + " - " + Utilitas.formatBerat(Data.beratTransaksi[i])
                        + " - " + Utilitas.formatRupiah(Data.nilaiTransaksi[i]));
                jumlahDitemukan++;
            }
        }

        if (jumlahDitemukan == 0) {
            System.out.println("Belum ada transaksi untuk jenis " + Data.jenisSampah[jenis] + ".");
        } else {
            System.out.println("Total berat " + Data.jenisSampah[jenis] + " : "
                    + Utilitas.formatBerat(Statistik.totalBeratJenis(jenis)));
        }
    }

    // MENU CARI DAN SARING
    static void menuCariSaring() {

        int pilihan;

        do {
            System.out.println("\n======= CARI DAN SARING DATA =======");
            System.out.println("1. Cari Nasabah berdasarkan ID");
            System.out.println("2. Cari Nasabah berdasarkan Nama");
            System.out.println("3. Saring Nasabah berdasarkan Saldo");
            System.out.println("4. Saring Transaksi berdasarkan Jenis Sampah");
            System.out.println("0. Kembali");

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    cariDataNasabah();
                    break;

                case 2:
                    cariNamaNasabah();
                    break;

                case 3:
                    saringSaldo();
                    break;

                case 4:
                    saringJenisSampah();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }
}
