// Pengelolaan data nasabah
public class Nasabah {

    // MENCARI NASABAH BERDASARKAN ID
    static int cariNasabah(String id) {
        for (int i = 0; i < Data.jumlahNasabah; i++) {
            if (Data.idNasabah[i].equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    // MENU DATA NASABAH
    static void menuDataNasabah() {

        int pilihan;

        do {
            System.out.println("\n========== DATA NASABAH ==========");
            System.out.println("1. Tambah Nasabah");
            System.out.println("2. Lihat Data Nasabah");
            System.out.println("3. Cari Nasabah");
            System.out.println("0. Kembali");

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahNasabah();
                    break;

                case 2:
                    tampilNasabah();
                    break;

                case 3:
                    Pencarian.cariDataNasabah();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // MENAMBAH NASABAH
    static void tambahNasabah() {

        if (Data.jumlahNasabah >= Data.idNasabah.length) {
            System.out.println("Kapasitas nasabah sudah penuh!");
            return;
        }

        System.out.println("\n========== TAMBAH NASABAH ==========");

        String id = Utilitas.bacaTeks("Masukkan ID Nasabah (contoh NS006): ").toUpperCase();

        if (!Utilitas.formatIdValid(id)) {
            System.out.println("Format ID salah! Gunakan NS diikuti 3 angka.");
            return;
        }

        if (cariNasabah(id) != -1) {
            System.out.println("ID sudah digunakan!");
            return;
        }

        String nama = Utilitas.bacaTeks("Masukkan Nama: ");
        String telepon = Utilitas.bacaTeks("Masukkan Nomor Telepon: ");

        while (!Utilitas.teleponValid(telepon)) {
            System.out.println("Nomor telepon harus 10 - 13 digit angka!");
            telepon = Utilitas.bacaTeks("Masukkan Nomor Telepon: ");
        }

        String alamat = Utilitas.bacaTeks("Masukkan Alamat: ");

        Data.idNasabah[Data.jumlahNasabah] = id;
        Data.namaNasabah[Data.jumlahNasabah] = nama;
        Data.teleponNasabah[Data.jumlahNasabah] = telepon;
        Data.alamatNasabah[Data.jumlahNasabah] = alamat;
        Data.saldoNasabah[Data.jumlahNasabah] = 0;

        Data.jumlahNasabah++;
        FileData.simpanData();

        System.out.println("Nasabah berhasil ditambahkan!");
    }

    // MENAMPILKAN DATA NASABAH
    static void tampilNasabah() {

        System.out.println("\n========== DAFTAR NASABAH ==========");

        if (Data.jumlahNasabah == 0) {
            System.out.println("Belum ada data nasabah.");
            return;
        }

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            tampilDetailNasabah(i);
        }
    }

    // MENAMPILKAN SATU DATA NASABAH
    static void tampilDetailNasabah(int index) {

        double totalBerat = Statistik.totalBeratNasabah(index);

        System.out.println("----------------------------------");
        System.out.println("ID       : " + Data.idNasabah[index]);
        System.out.println("Nama     : " + Data.namaNasabah[index]);
        System.out.println("Telepon  : " + Data.teleponNasabah[index]);
        System.out.println("Alamat   : " + Data.alamatNasabah[index]);
        System.out.println("Saldo    : " + Utilitas.formatRupiah(Data.saldoNasabah[index]));
        System.out.println("Setoran  : " + Utilitas.formatBerat(totalBerat));
        System.out.println("Kategori : " + Kategori.tentukanKategori(totalBerat));
    }
}
