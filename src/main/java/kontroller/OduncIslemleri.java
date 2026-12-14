package kontroller;

import modeller.Kitap;
import modeller.Odunc;

import java.io.*;

public class OduncIslemleri {

    private class Dugum {
        Odunc veri;
        Dugum sonraki;

        Dugum(Odunc v) { this.veri = v; }
    }

    private Dugum bas;
    private final String dosyaYolu;

   
    private final KitapYoneticisi kitapYonetici =
            uygulama.VeriMerkezi.getKitapYoneticisi();

    public OduncIslemleri(String dosyaYolu) {
        this.dosyaYolu = dosyaYolu;
        bas = null;
        dosyadanYukle();
    }

    public boolean oduncVer(String uyeNo, Kitap kitap) {

        if (kitap.getStok() <= 0)
            return false;

        kitap.setStok(kitap.getStok() - 1);

        Odunc yeni = new Odunc(uyeNo, kitap.getIsbn());
        oduncEkle(yeni);

        kitapYonetici.dosyayaKaydet();

        dosyayaKaydet();

        return true;
    }

    public boolean iadeEt(String isbn, Kitap kitap) {

        Dugum t = bas;

        while (t != null) {

            Odunc od = t.veri;

            if (od.getIsbn().equals(isbn) && od.isAktif()) {

                od.setAktif(false);

                kitap.setStok(kitap.getStok() + 1);

                kitapYonetici.dosyayaKaydet();
                dosyayaKaydet();

                return true;
            }

            t = t.sonraki;
        }

        return false;
    }

    public Odunc oduncBulAktif(String isbn) {

        Dugum t = bas;

        while (t != null) {
            if (t.veri.getIsbn().equals(isbn) && t.veri.isAktif()) {
                return t.veri;
            }
            t = t.sonraki;
        }

        return null;
    }

    private void oduncEkle(Odunc o) {

        Dugum d = new Dugum(o);

        if (bas == null) {
            bas = d;
            return;
        }

        Dugum t = bas;
        while (t.sonraki != null) {
            t = t.sonraki;
        }

        t.sonraki = d;
    }

    public void dosyayaKaydet() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(dosyaYolu))) {

            Dugum t = bas;

            while (t != null) {
                bw.write(t.veri.toFileString());
                bw.newLine();
                t = t.sonraki;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void dosyadanYukle() {

        File f = new File(dosyaYolu);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {

            String s;
            while ((s = br.readLine()) != null) {

                Odunc o = Odunc.fromFileString(s);
                if (o != null) oduncEkle(o);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
