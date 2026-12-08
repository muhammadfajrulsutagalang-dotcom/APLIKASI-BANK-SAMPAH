// Pengatur tampilan terminal: warna, bingkai, tabel, dan grafik
public class Tampilan {

    // Ubah menjadi false jika terminal menampilkan karakter aneh
    static final boolean PAKAI_WARNA = true;
    static final boolean PAKAI_GARIS_UNICODE = true;

    // KODE WARNA ANSI
    static final String HIJAU = "32";
    static final String MERAH = "31";
    static final String KUNING = "33";
    static final String CYAN = "36";
    static final String ABU = "90";
    static final String TEBAL = "1";

    // KARAKTER GARIS
    static final String DATAR = PAKAI_GARIS_UNICODE ? "\u2500" : "-";
    static final String TEGAK = PAKAI_GARIS_UNICODE ? "\u2502" : "|";
    static final String KIRI_ATAS = PAKAI_GARIS_UNICODE ? "\u250c" : "+";
    static final String TENGAH_ATAS = PAKAI_GARIS_UNICODE ? "\u252c" : "+";
    static final String KANAN_ATAS = PAKAI_GARIS_UNICODE ? "\u2510" : "+";
    static final String KIRI_TENGAH = PAKAI_GARIS_UNICODE ? "\u251c" : "+";
    static final String SILANG = PAKAI_GARIS_UNICODE ? "\u253c" : "+";
    static final String KANAN_TENGAH = PAKAI_GARIS_UNICODE ? "\u2524" : "+";
    static final String KIRI_BAWAH = PAKAI_GARIS_UNICODE ? "\u2514" : "+";
    static final String TENGAH_BAWAH = PAKAI_GARIS_UNICODE ? "\u2534" : "+";
    static final String KANAN_BAWAH = PAKAI_GARIS_UNICODE ? "\u2518" : "+";
    static final String BLOK_ISI = PAKAI_GARIS_UNICODE ? "\u2588" : "#";
    static final String BLOK_KOSONG = PAKAI_GARIS_UNICODE ? "\u2591" : ".";

    static final int LEBAR_KOTAK = 50;

    // MEMBERI WARNA PADA TEKS
    static String warna(String teks, String kode) {
        if (!PAKAI_WARNA) {
            return teks;
        }

        return "\u001b[" + kode + "m" + teks + "\u001b[0m";
    }

    // MENGULANG TEKS SEBANYAK n KALI
    static String ulang(String teks, int n) {
        String hasil = "";

        for (int i = 0; i < n; i++) {
            hasil += teks;
        }

        return hasil;
    }

    // MENYAMAKAN PANJANG TEKS (dipotong jika terlalu panjang)
    static String rata(String teks, int lebar, boolean kanan) {
        if (teks.length() > lebar) {
            return teks.substring(0, lebar - 2) + "..";
        }

        String spasi = ulang(" ", lebar - teks.length());
        return kanan ? spasi + teks : teks + spasi;
    }

    static void bersihkanLayar() {
        if (PAKAI_WARNA) {
            System.out.print("\u001b[H\u001b[2J\u001b[3J");
            System.out.flush();
        }
    }

    static void jeda() {
        Utilitas.bacaBaris(warna("\nTekan Enter untuk melanjutkan...", ABU));
    }

    // SATU BARIS ISI KOTAK
    static void barisKotak(String teks, String kodeWarna) {
        System.out.println(warna(TEGAK, CYAN) + " "
                + warna(rata(teks, LEBAR_KOTAK - 2, false), kodeWarna)
                + " " + warna(TEGAK, CYAN));
    }

    static void garisKotak(String kiri, String kanan) {
        System.out.println(warna(kiri + ulang(DATAR, LEBAR_KOTAK) + kanan, CYAN));
    }

    // JUDUL DI DALAM KOTAK
    static void judul(String teks) {
        int sisa = Math.max(0, LEBAR_KOTAK - 2 - teks.length());

        System.out.println();
        garisKotak(KIRI_ATAS, KANAN_ATAS);
        barisKotak(ulang(" ", sisa / 2) + teks, TEBAL);
        garisKotak(KIRI_BAWAH, KANAN_BAWAH);
    }

    // MENU DI DALAM KOTAK
    static void menu(String namaMenu, String[] pilihan) {
        judul(namaMenu);
        garisKotak(KIRI_ATAS, KANAN_ATAS);

        for (int i = 0; i < pilihan.length; i++) {
            barisKotak(pilihan[i], pilihan[i].startsWith("[0]") ? KUNING : "0");
        }

        garisKotak(KIRI_BAWAH, KANAN_BAWAH);
    }

    // KARTU DATA: label di kiri, nilai di kanan
    static void kartu(String[] label, String[] nilai) {
        garisKotak(KIRI_ATAS, KANAN_ATAS);

        for (int i = 0; i < label.length; i++) {
            barisKotak(rata(label[i], 20, false) + ": " + nilai[i], "0");
        }

        garisKotak(KIRI_BAWAH, KANAN_BAWAH);
    }

    // GARIS PEMBATAS TABEL
    static void garisTabel(int[] lebar, String kiri, String tengah, String kanan) {
        String garis = kiri;

        for (int i = 0; i < lebar.length; i++) {
            garis += ulang(DATAR, lebar[i] + 2) + (i < lebar.length - 1 ? tengah : kanan);
        }

        System.out.println(warna(garis, CYAN));
    }

    // SATU BARIS TABEL
    static void barisTabel(String[] isi, int[] lebar) {
        System.out.print(warna(TEGAK, CYAN));

        for (int i = 0; i < isi.length; i++) {
            boolean angka = isi[i].startsWith("Rp") || isi[i].endsWith(" kg");
            String sel = rata(isi[i], lebar[i], angka);
            System.out.print(" " + warna(sel, warnaStatus(isi[i])) + " " + warna(TEGAK, CYAN));
        }

        System.out.println();
    }

    static void kepalaTabel(String[] kepala, int[] lebar) {
        garisTabel(lebar, KIRI_ATAS, TENGAH_ATAS, KANAN_ATAS);
        barisTabel(kepala, lebar);
        garisTabel(lebar, KIRI_TENGAH, SILANG, KANAN_TENGAH);
    }

    static void tutupTabel(int[] lebar) {
        garisTabel(lebar, KIRI_BAWAH, TENGAH_BAWAH, KANAN_BAWAH);
    }

    // WARNA BERDASARKAN KATEGORI ATAU STATUS
    static String warnaStatus(String teks) {
        if (teks.equals("Emas") || teks.equals("Menipis")) {
            return KUNING;
        } else if (teks.equals("Perak")) {
            return CYAN;
        } else if (teks.equals("Perunggu") || teks.equals("Aman")) {
            return HIJAU;
        } else if (teks.equals("Habis")) {
            return MERAH;
        } else if (teks.equals("Belum Aktif")) {
            return ABU;
        }

        return "0";
    }

    // GRAFIK BATANG UNTUK PERSENTASE (20 kotak = 100%)
    static String grafik(double persen) {
        int isi = (int) Math.round(persen / 5);
        return warna(ulang(BLOK_ISI, isi), HIJAU) + warna(ulang(BLOK_KOSONG, 20 - isi), ABU);
    }

    static void sukses(String pesan) {
        System.out.println(warna("[OK] " + pesan.trim(), HIJAU));
    }

    static void gagal(String pesan) {
        System.out.println(warna("[!] " + pesan.trim(), MERAH));
    }

    static void info(String pesan) {
        System.out.println(warna("[i] " + pesan.trim(), KUNING));
    }
}
