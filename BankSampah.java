// Titik awal program, menu utama, dan login
public class BankSampah {

    // MENU UTAMA
    static void menuUtama() {

        int pilihan;

        do {
            System.out.println("\n==================================");
            System.out.println("          BANK SAMPAH");
            System.out.println("==================================");
            System.out.println("1. Login Admin");
            System.out.println("2. Login Nasabah");
            System.out.println("0. Keluar");
            System.out.println("==================================");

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
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);
    }

    // LOGIN ADMIN
    static void loginAdmin() {

        System.out.println("\n========== LOGIN ADMIN ==========");
        String id = Utilitas.bacaBaris("Masukkan ID Admin: ");

        if (id.equalsIgnoreCase("ADM001")) {
            System.out.println("Login berhasil. Selamat datang Admin!");
            MenuAdmin.menuAdmin();
        } else {
            System.out.println("ID Admin tidak ditemukan!");
        }
    }

    // LOGIN NASABAH
    static void loginNasabah() {

        System.out.println("\n========= LOGIN NASABAH =========");
        String id = Utilitas.bacaBaris("Masukkan ID Nasabah: ");

        int index = Nasabah.cariNasabah(id);

        if (index != -1) {
            System.out.println("Login berhasil. Selamat datang "
                    + Data.namaNasabah[index] + "!");
            MenuNasabah.menuNasabah(index);
        } else {
            System.out.println("ID Nasabah tidak ditemukan!");
        }
    }

    // METHOD UTAMA
    public static void main(String[] args) {

        if (!FileData.siapkanData()) {
            return; 
        }

        System.out.println("==================================");
        System.out.println("     SISTEM INFORMASI BANK SAMPAH");
        System.out.println("==================================");

        menuUtama();

        Utilitas.input.close();
    }
}
