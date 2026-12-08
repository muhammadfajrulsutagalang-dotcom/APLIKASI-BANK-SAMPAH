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
            Tampilan.bersihkanLayar();
            Tampilan.menu("DATA NASABAH", new String[] {
                "[1] Tambah Nasabah",
                "[2] Lihat Data Nasabah",
                "[3] Cari Nasabah",
                "[0] Kembali"
            });

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahNasabah();
                    Tampilan.jeda();
                    break;

                case 2:
                    tampilNasabah();
                    Tampilan.jeda();
                    break;

                case 3:
                    Pencarian.cariDataNasabah();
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

    // MENAMBAH NASABAH
    static void tambahNasabah() {

        if (Data.jumlahNasabah >= Data.idNasabah.length) {
            Tampilan.gagal("Kapasitas nasabah sudah penuh!");
            return;
        }

        Tampilan.judul("TAMBAH NASABAH");

        String id = Utilitas.bacaTeks("Masukkan ID Nasabah (contoh NS006): ").toUpperCase();

        if (!Utilitas.formatIdValid(id)) {
            Tampilan.gagal("Format ID salah! Gunakan NS diikuti 3 angka.");
            return;
        }

        if (cariNasabah(id) != -1) {
            Tampilan.gagal("ID sudah digunakan!");
            return;
        }

        String nama = Utilitas.bacaTeks("Masukkan Nama: ");
        String telepon = Utilitas.bacaTeks("Masukkan Nomor Telepon: ");

        while (!Utilitas.teleponValid(telepon)) {
            Tampilan.gagal("Nomor telepon harus 10 - 13 digit angka!");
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

        Tampilan.sukses("Nasabah berhasil ditambahkan!");
    }

    // MENAMPILKAN DATA NASABAH
    static void tampilNasabah() {

        Tampilan.judul("DAFTAR NASABAH");

        if (Data.jumlahNasabah == 0) {
            Tampilan.info("Belum ada data nasabah.");
            return;
        }

        int[] lebar = {5, 14, 13, 12, 16, 11};
        Tampilan.kepalaTabel(new String[] {"ID", "Nama", "Telepon", "Alamat", "Saldo", "Kategori"}, lebar);

        for (int i = 0; i < Data.jumlahNasabah; i++) {
            Tampilan.barisTabel(new String[] {Data.idNasabah[i], Data.namaNasabah[i],
                Data.teleponNasabah[i], Data.alamatNasabah[i],
                Utilitas.formatRupiah(Data.saldoNasabah[i]),
                Kategori.tentukanKategori(Statistik.totalBeratNasabah(i))}, lebar);
        }

        Tampilan.tutupTabel(lebar);
    }

    // MENAMPILKAN SATU DATA NASABAH
    static void tampilDetailNasabah(int index) {

        double totalBerat = Statistik.totalBeratNasabah(index);

        Tampilan.kartu(new String[] {"ID", "Nama", "Telepon", "Alamat", "Saldo", "Setoran", "Kategori"},
                new String[] {Data.idNasabah[index], Data.namaNasabah[index],
                    Data.teleponNasabah[index], Data.alamatNasabah[index],
                    Utilitas.formatRupiah(Data.saldoNasabah[index]),
                    Utilitas.formatBerat(totalBerat), Kategori.tentukanKategori(totalBerat)});
    }
}
