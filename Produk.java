// Katalog produk daur ulang
public class Produk {

    // MENU KATALOG ADMIN
    static void menuKatalogAdmin() {

        int pilihan;

        do {
            Tampilan.bersihkanLayar();
            Tampilan.menu("KATALOG PRODUK", new String[] {
                "[1] Lihat Produk",
                "[2] Tambah Produk",
                "[3] Perbarui Produk",
                "[0] Kembali"
            });

            pilihan = Utilitas.bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tampilProduk();
                    Tampilan.jeda();
                    break;

                case 2:
                    tambahProduk();
                    Tampilan.jeda();
                    break;

                case 3:
                    perbaruiProduk();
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

    // MENAMPILKAN PRODUK
    static void tampilProduk() {

        Tampilan.judul("DAFTAR PRODUK");

        if (Data.jumlahProduk == 0) {
            Tampilan.info("Belum ada produk.");
            return;
        }

        int[] lebar = {3, 18, 20, 13, 5, 7};
        Tampilan.kepalaTabel(new String[] {"No", "Nama", "Bahan", "Harga", "Stok", "Status"}, lebar);

        for (int i = 0; i < Data.jumlahProduk; i++) {
            Tampilan.barisTabel(new String[] {String.valueOf(i + 1), Data.namaProduk[i],
                Data.bahanProduk[i], Utilitas.formatRupiah(Data.hargaProduk[i]),
                String.valueOf(Data.stokProduk[i]),
                Kategori.tentukanStatusStok(Data.stokProduk[i])}, lebar);
        }

        Tampilan.tutupTabel(lebar);
    }

    // MENAMBAH PRODUK
    static void tambahProduk() {

        if (Data.jumlahProduk >= Data.namaProduk.length) {
            Tampilan.gagal("Kapasitas produk sudah penuh!");
            return;
        }

        Tampilan.judul("TAMBAH PRODUK");

        isiDataProduk(Data.jumlahProduk);
        Data.jumlahProduk++;
        FileData.simpanData();

        Tampilan.sukses("Produk berhasil ditambahkan!");
    }

    // MEMPERBARUI PRODUK
    static void perbaruiProduk() {

        tampilProduk();

        if (Data.jumlahProduk == 0) {
            return;
        }

        int pilihan = Utilitas.bacaIntRentang("Pilih nomor produk: ", 1, Data.jumlahProduk);

        isiDataProduk(pilihan - 1);
        FileData.simpanData();

        Tampilan.sukses("Produk berhasil diperbarui!");
    }

    // MENGISI DATA PRODUK (DIPAKAI SAAT TAMBAH DAN PERBARUI)
    static void isiDataProduk(int index) {
        Data.namaProduk[index] = Utilitas.bacaTeks("Nama Produk: ");
        Data.bahanProduk[index] = Utilitas.bacaTeks("Bahan Produk: ");
        Data.hargaProduk[index] = Utilitas.bacaIntRentang("Harga Produk (tanpa titik): Rp", 1, Data.MAKS_HARGA_PRODUK);
        Data.stokProduk[index] = Utilitas.bacaIntRentang("Jumlah Stok: ", 0, Data.MAKS_STOK);
    }
}
