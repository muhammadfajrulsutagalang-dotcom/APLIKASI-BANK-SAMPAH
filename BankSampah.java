// Titik awal program, menu utama, dan login
public class BankSampah {

    // MENU UTAMA
    static void menuUtama() {

        int pilihan;

        do {
            Tampilan.bersihkanLayar();
            Tampilan.menu("BANK SAMPAH", new String[] {
                "[1] Login Admin",
                "[2] Login Nasabah",
                "[0] Keluar"
            });

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    loginAdmin();
                    break;

                case 2:
                    loginNasabah();
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan Bank Sampah.");
                    break;

                default:
                    Tampilan.gagal("Pilihan tidak tersedia!");
                    Tampilan.jeda();
            }

        } while (pilihan != 0);
    }

    // LOGIN ADMIN
    static void loginAdmin() {

        Tampilan.judul("LOGIN ADMIN");
        String id = Utilitas.bacaBaris("Masukkan ID Admin: ");

        if (id.equalsIgnoreCase("ADM001")) {
            Tampilan.sukses("Login berhasil. Selamat datang Admin!");
            MenuAdmin.menuAdmin();
        } else {
            Tampilan.gagal("ID Admin tidak ditemukan!");
            Tampilan.jeda();
        }
    }

    // LOGIN NASABAH
    static void loginNasabah() {

        Tampilan.judul("LOGIN NASABAH");
        String id = Utilitas.bacaBaris("Masukkan ID Nasabah: ");

        int index = Nasabah.cariNasabah(id);

        if (index != -1) {
            Tampilan.sukses("Login berhasil. Selamat datang "
                    + Data.namaNasabah[index] + "!");
            MenuNasabah.menuNasabah(index);
        } else {
            Tampilan.gagal("ID Nasabah tidak ditemukan!");
            Tampilan.jeda();
        }
    }

    // METHOD UTAMA
    public static void main(String[] args) {

        if (!FileData.siapkanData()) {
            return;
        }

        menuUtama();

        Utilitas.input.close();
    }
}
