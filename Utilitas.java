import java.util.Scanner;
import java.util.Locale;

// Membaca input, validasi, dan format tampilan
public class Utilitas {

    static Scanner input = new Scanner(System.in);

    // MEMBACA SATU BARIS INPUT
    static String bacaBaris(String pesan) {
        System.out.print(pesan);

        if (!input.hasNextLine()) {
            System.out.println("\nInput ditutup. Program dihentikan.");
            System.exit(0);
        }

        return input.nextLine().trim();
    }

    // MEMBACA TEKS YANG TIDAK BOLEH KOSONG
    static String bacaTeks(String pesan) {
        while (true) {
            String teks = bacaBaris(pesan);

            if (teks.isEmpty()) {
                System.out.println("Data tidak boleh kosong!");
            } else if (teks.contains("|")) {
                System.out.println("Karakter | tidak boleh digunakan!");
            } else {
                return teks;
            }
        }
    }

    // MEMBACA INPUT ANGKA BULAT
    static int bacaInt(String pesan) {
        while (true) {
            try {
                return Integer.parseInt(bacaBaris(pesan));
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat (tanpa titik/koma)!");
            }
        }
    }

    // MEMBACA ANGKA BULAT DALAM RENTANG TERTENTU
    static int bacaIntRentang(String pesan, int min, int maks) {
        while (true) {
            int angka = bacaInt(pesan);

            if (angka >= min && angka <= maks) {
                return angka;
            }

            System.out.println("Angka harus antara " + min + " dan " + maks + "!");
        }
    }

    // MEMBACA INPUT ANGKA DESIMAL
    static double bacaDouble(String pesan) {
        while (true) {
            try {
                double angka = Double.parseDouble(bacaBaris(pesan).replace(",", "."));

                if (Double.isNaN(angka) || Double.isInfinite(angka)) {
                    System.out.println("Masukkan angka yang valid!");
                    continue;
                }

                return angka;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    // MEMBACA BERAT: LEBIH DARI 0 DAN TIDAK MELEBIHI BATAS
    static double bacaBerat(String pesan) {
        while (true) {
            double berat = bacaDouble(pesan);

            if (berat > 0 && berat <= Data.MAKS_BERAT) {
                return berat;
            }

            System.out.println("Berat harus lebih dari 0 dan maksimal "
                    + formatBerat(Data.MAKS_BERAT) + "!");
        }
    }

    // MENGECEK APAKAH TEKS HANYA BERISI ANGKA
    static boolean hanyaAngka(String teks) {
        if (teks.isEmpty()) {
            return false;
        }

        for (int i = 0; i < teks.length(); i++) {
            if (!Character.isDigit(teks.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // FORMAT ID NASABAH: NS diikuti 3 angka, contoh NS006
    static boolean formatIdValid(String id) {
        return id.length() == 5 && id.startsWith("NS") && hanyaAngka(id.substring(2));
    }

    // NOMOR TELEPON: 10 - 13 digit angka
    static boolean teleponValid(String telepon) {
        return telepon.length() >= 10 && telepon.length() <= 13 && hanyaAngka(telepon);
    }

    // FORMAT RUPIAH, contoh Rp15.000
    static String formatRupiah(double nilai) {
        return "Rp" + String.format(Locale.forLanguageTag("id-ID"), "%,.0f", nilai);
    }

    // FORMAT BERAT, contoh 3,50 kg
    static String formatBerat(double berat) {
        return String.format(Locale.forLanguageTag("id-ID"), "%.2f", berat) + " kg";
    }
}
