package kontroller;

import modeller.Uye;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UyeYoneticisi {

    private class Dugum {
        Uye veri;
        Dugum sonraki;
        Dugum(Uye v) { veri = v; }
    }

    private class BstDugum {
        Uye veri;
        BstDugum sol, sag;
        BstDugum(Uye v) { veri = v; }
    }

    private Dugum bas;
    private BstDugum kok;
    private String dosyaYolu;
    private int uyeSayac = 1000;

    public UyeYoneticisi(String dosyaYolu) {
        this.dosyaYolu = dosyaYolu;
        bas = null;
        kok = null;

        dosyadanYukle();
        initializeUyeNoCounter();
    }

    private void initializeUyeNoCounter() {
        Dugum t = bas;
        while (t != null) {
            try {
                int no = Integer.parseInt(t.veri.getUyeNo());
                if (no > uyeSayac) uyeSayac = no;
            } catch (Exception ignored) {}
            t = t.sonraki;
        }
    }

    public String yeniUyeNoUret() {
        uyeSayac++;
        return String.valueOf(uyeSayac);
    }

    private void uyeEkleBellek(Uye u) {
        Dugum yeni = new Dugum(u);

        if (bas == null)
            bas = yeni;
        else {
            Dugum t = bas;
            while (t.sonraki != null) t = t.sonraki;
            t.sonraki = yeni;
        }

        kok = bstEkle(kok, u);
    }

    public void uyeEkle(Uye u) {
        if (uyeAraHizli(u.getUyeNo()) != null)
            return;

        uyeEkleBellek(u);
        dosyayaKaydet();
    }

    private BstDugum bstEkle(BstDugum k, Uye u) {
        if (k == null) return new BstDugum(u);

        int cmp = u.getUyeNo().compareTo(k.veri.getUyeNo());
        if (cmp < 0) k.sol = bstEkle(k.sol, u);
        else if (cmp > 0) k.sag = bstEkle(k.sag, u);

        return k;
    }

    public Uye uyeAraHizli(String uyeNo) {
        BstDugum t = kok;

        while (t != null) {
            int cmp = uyeNo.compareTo(t.veri.getUyeNo());
            if (cmp == 0) return t.veri;
            else if (cmp < 0) t = t.sol;
            else t = t.sag;
        }
        return null;
    }

    public boolean uyeSil(String uyeNo) {
        if (bas == null) return false;

        if (bas.veri.getUyeNo().equals(uyeNo)) {
            bas = bas.sonraki;
            rebuildBST();
            dosyayaKaydet();
            return true;
        }

        Dugum prev = bas;
        Dugum curr = bas.sonraki;

        while (curr != null) {
            if (curr.veri.getUyeNo().equals(uyeNo)) {
                prev.sonraki = curr.sonraki;
                rebuildBST();
                dosyayaKaydet();
                return true;
            }
            prev = curr;
            curr = curr.sonraki;
        }
        return false;
    }

    public boolean uyeGuncelle(String uyeNo, String ad, String soyad,
                               String telefon, String email, String adres) {

        Uye u = uyeAraLinear(uyeNo);
        if (u == null) return false;

        u.setAd(ad);
        u.setSoyad(soyad);
        u.setTelefon(telefon);
        u.setEmail(email);
        u.setAdres(adres);

        rebuildBST();
        dosyayaKaydet();
        return true;
    }

    private Uye uyeAraLinear(String uyeNo) {
        Dugum t = bas;
        while (t != null) {
            if (t.veri.getUyeNo().equals(uyeNo))
                return t.veri;
            t = t.sonraki;
        }
        return null;
    }

    public List<Uye> uyeListesi() {
        List<Uye> liste = new ArrayList<>();
        Dugum t = bas;
        while (t != null) {
            liste.add(t.veri);
            t = t.sonraki;
        }
        return liste;
    }

    private void rebuildBST() {
        kok = null;
        Dugum t = bas;
        while (t != null) {
            kok = bstEkle(kok, t.veri);
            t = t.sonraki;
        }
    }

    public void dosyayaKaydet() {
        try {
            File f = new File(dosyaYolu);
            if (!f.exists()) f.createNewFile();

            BufferedWriter bw = new BufferedWriter(new FileWriter(f));
            Dugum t = bas;
            while (t != null) {
                bw.write(t.veri.toFileString());
                bw.newLine();
                t = t.sonraki;
            }
            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dosyadanYukle() {
        bas = null;
        kok = null;

        try {
            File f = new File(dosyaYolu);
            if (!f.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(f));
            String satir;
            while ((satir = br.readLine()) != null) {
                Uye u = Uye.fromFileString(satir);
                if (u != null) uyeEkleBellek(u);
            }
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Uye> tumUyeler() {
        return uyeListesi();
    }

}
