import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

// Membaca dan menulis file .xlsx memakai java.util.zip dan javax.xml bawaan Java.
// File .xlsx adalah file ZIP berisi dokumen XML.
public class Xlsx {

    // MENGUBAH KARAKTER KHUSUS XML, contoh & menjadi &amp;
    static String escapeXml(String teks) {
        String hasil = "";

        for (int i = 0; i < teks.length(); i++) {
            char c = teks.charAt(i);

            if (c == '&') {
                hasil += "&amp;";
            } else if (c == '<') {
                hasil += "&lt;";
            } else if (c == '>') {
                hasil += "&gt;";
            } else if (c == '"') {
                hasil += "&quot;";
            } else if (c >= 32 || c == '\n' || c == '\t') {
                hasil += c;
            }
        }

        return hasil;
    }

    // MENGUBAH NOMOR KOLOM MENJADI HURUF (0 -> A, 1 -> B)
    static String hurufKolom(int nomor) {
        return String.valueOf((char) ('A' + nomor));
    }

    // MENGUBAH HURUF KOLOM PADA ALAMAT SEL MENJADI NOMOR (B2 -> 1)
    static int nomorKolom(String alamat) {
        int nomor = 0;

        for (int i = 0; i < alamat.length() && Character.isLetter(alamat.charAt(i)); i++) {
            nomor = nomor * 26 + (Character.toUpperCase(alamat.charAt(i)) - 'A' + 1);
        }

        return nomor - 1;
    }

    // MEMBUAT XML SATU SHEET. Baris pertama = judul kolom (cetak tebal).
    // kolomAngka[k] bernilai true jika kolom k disimpan sebagai angka.
    static String buatSheet(String[][] baris, boolean[] kolomAngka) {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                + "<cols><col min=\"1\" max=\"" + baris[0].length + "\" width=\"20\" customWidth=\"1\"/></cols>"
                + "<sheetData>";

        for (int r = 0; r < baris.length; r++) {
            xml += "<row r=\"" + (r + 1) + "\">";

            for (int k = 0; k < baris[r].length; k++) {
                String alamat = hurufKolom(k) + (r + 1);
                String nilai = baris[r][k];

                if (r == 0) {
                    xml += "<c r=\"" + alamat + "\" s=\"1\" t=\"inlineStr\"><is><t>"
                            + escapeXml(nilai) + "</t></is></c>";
                } else if (kolomAngka[k]) {
                    xml += "<c r=\"" + alamat + "\"><v>" + nilai + "</v></c>";
                } else {
                    xml += "<c r=\"" + alamat + "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">"
                            + escapeXml(nilai) + "</t></is></c>";
                }
            }

            xml += "</row>";
        }

        return xml + "</sheetData></worksheet>";
    }

    // MENULIS SATU BAGIAN (FILE) KE DALAM ZIP
    static void tulisBagian(ZipOutputStream zip, String nama, String isi) throws IOException {
        zip.putNextEntry(new ZipEntry(nama));
        zip.write(isi.getBytes(StandardCharsets.UTF_8));
        zip.closeEntry();
    }

    // MENYIMPAN SEMUA SHEET KE FILE .xlsx
    // isiSheet[s] = baris-baris sheet ke-s, namaSheet[s] = nama tab
    static void tulis(String namaFile, String[] namaSheet, String[][][] isiSheet,
            boolean[][] kolomAngka) throws IOException {

        // Tulis dulu ke file sementara agar file lama tidak rusak jika gagal
        File sementara = new File(namaFile + ".tmp");
        ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(sementara));

        String tipe = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"
                + "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">"
                + "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>"
                + "<Default Extension=\"xml\" ContentType=\"application/xml\"/>"
                + "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>"
                + "<Override PartName=\"/xl/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml\"/>";
        String sheets = "";
        String relasi = "";

        for (int s = 0; s < namaSheet.length; s++) {
            tipe += "<Override PartName=\"/xl/worksheets/sheet" + (s + 1)
                    + ".xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/>";
            sheets += "<sheet name=\"" + escapeXml(namaSheet[s]) + "\" sheetId=\"" + (s + 1)
                    + "\" r:id=\"rId" + (s + 1) + "\"/>";
            relasi += "<Relationship Id=\"rId" + (s + 1)
                    + "\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\""
                    + " Target=\"worksheets/sheet" + (s + 1) + ".xml\"/>";
        }

        relasi += "<Relationship Id=\"rId" + (namaSheet.length + 1)
                + "\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles\""
                + " Target=\"styles.xml\"/>";

        String kepala = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>";

        try {
            tulisBagian(zip, "[Content_Types].xml", tipe + "</Types>");
            tulisBagian(zip, "_rels/.rels", kepala
                    + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                    + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/>"
                    + "</Relationships>");
            tulisBagian(zip, "xl/workbook.xml", kepala
                    + "<workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\""
                    + " xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">"
                    + "<sheets>" + sheets + "</sheets></workbook>");
            tulisBagian(zip, "xl/_rels/workbook.xml.rels", kepala
                    + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                    + relasi + "</Relationships>");
            tulisBagian(zip, "xl/styles.xml", kepala
                    + "<styleSheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                    + "<fonts count=\"2\"><font><sz val=\"11\"/><name val=\"Calibri\"/></font>"
                    + "<font><b/><sz val=\"11\"/><name val=\"Calibri\"/></font></fonts>"
                    + "<fills count=\"2\"><fill><patternFill patternType=\"none\"/></fill>"
                    + "<fill><patternFill patternType=\"gray125\"/></fill></fills>"
                    + "<borders count=\"1\"><border><left/><right/><top/><bottom/><diagonal/></border></borders>"
                    + "<cellStyleXfs count=\"1\"><xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\"/></cellStyleXfs>"
                    + "<cellXfs count=\"2\"><xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\" xfId=\"0\"/>"
                    + "<xf numFmtId=\"0\" fontId=\"1\" fillId=\"0\" borderId=\"0\" xfId=\"0\" applyFont=\"1\"/></cellXfs>"
                    + "<cellStyles count=\"1\"><cellStyle name=\"Normal\" xfId=\"0\" builtinId=\"0\"/></cellStyles>"
                    + "</styleSheet>");

            for (int s = 0; s < namaSheet.length; s++) {
                tulisBagian(zip, "xl/worksheets/sheet" + (s + 1) + ".xml",
                        buatSheet(isiSheet[s], kolomAngka[s]));
            }
        } finally {
            zip.close();
        }

        Files.move(sementara.toPath(), new File(namaFile).toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    // MEMBACA DOKUMEN XML DARI DALAM ZIP (null jika bagian tidak ada)
    static Document bacaXml(ZipFile zip, String nama) throws Exception {
        ZipEntry bagian = zip.getEntry(nama);

        if (bagian == null) {
            return null;
        }

        InputStream aliran = zip.getInputStream(bagian);

        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(aliran);
        } finally {
            aliran.close();
        }
    }

    // MENGAMBIL SELURUH TEKS DI DALAM SEBUAH ELEMEN (semua tag <t>)
    static String teksElemen(Element elemen) {
        NodeList daftar = elemen.getElementsByTagName("t");
        String hasil = "";

        for (int i = 0; i < daftar.getLength(); i++) {
            hasil += daftar.item(i).getTextContent();
        }

        return hasil;
    }

    // MEMBACA TEKS BERSAMA (sharedStrings), dipakai Excel saat file disimpan ulang
    static String[] bacaTeksBersama(ZipFile zip) throws Exception {
        Document dok = bacaXml(zip, "xl/sharedStrings.xml");

        if (dok == null) {
            return new String[0];
        }

        NodeList daftar = dok.getElementsByTagName("si");
        String[] hasil = new String[daftar.getLength()];

        for (int i = 0; i < hasil.length; i++) {
            hasil[i] = teksElemen((Element) daftar.item(i));
        }

        return hasil;
    }

    // MEMBACA SATU SHEET MENJADI ARRAY BARIS x KOLOM (sel kosong = "")
    static String[][] bacaSheet(ZipFile zip, int nomorSheet, int jumlahKolom, String[] teksBersama)
            throws Exception {

        Document dok = bacaXml(zip, "xl/worksheets/sheet" + nomorSheet + ".xml");

        if (dok == null) {
            throw new IOException("Sheet ke-" + nomorSheet + " tidak ditemukan");
        }

        NodeList barisXml = dok.getElementsByTagName("row");
        String[][] hasil = new String[barisXml.getLength()][jumlahKolom];

        for (int r = 0; r < hasil.length; r++) {
            for (int k = 0; k < jumlahKolom; k++) {
                hasil[r][k] = "";
            }

            NodeList sel = ((Element) barisXml.item(r)).getElementsByTagName("c");

            for (int c = 0; c < sel.getLength(); c++) {
                Element elemen = (Element) sel.item(c);
                int kolom = nomorKolom(elemen.getAttribute("r"));

                if (kolom < 0 || kolom >= jumlahKolom) {
                    continue;
                }

                String tipe = elemen.getAttribute("t");
                NodeList nilai = elemen.getElementsByTagName("v");

                if (tipe.equals("inlineStr")) {
                    hasil[r][kolom] = teksElemen(elemen);
                } else if (nilai.getLength() > 0 && tipe.equals("s")) {
                    hasil[r][kolom] = teksBersama[Integer.parseInt(nilai.item(0).getTextContent().trim())];
                } else if (nilai.getLength() > 0) {
                    hasil[r][kolom] = nilai.item(0).getTextContent().trim();
                }
            }
        }

        return hasil;
    }
}
