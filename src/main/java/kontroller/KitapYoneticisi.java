package kontroller;

import modeller.Kitap;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class KitapYoneticisi {

   
    private class Dugum {
        Kitap veri;
        Dugum sonraki;
        Dugum(Kitap veri) { this.veri = veri; }
    }

  
    private class BstDugum {
        Kitap veri;
        BstDugum sol, sag;
        BstDugum(Kitap veri) { this.veri = veri; }
    }

    private Dugum bas;              
    private BstDugum kok;           
    private String dosyaYolu;      
    private int isbnSayac = 1000;   

    public KitapYoneticisi(String dosyaYolu) {
        this.dosyaYolu = dosyaYolu;
        bas = null;
        kok = null;
        dosyadanYukle();           
        initializeIsbnCounter();  
    }

    
    private void initializeIsbnCounter() {
        Dugum temp = bas;
        while (temp != null) {
            try {
                int mevcutIsbn = Integer.parseInt(temp.veri.getIsbn());
                if (mevcutIsbn > isbnSayac) {
                    isbnSayac = mevcutIsbn;
                }
            } catch (Exception e) {
                
            }
            temp = temp.sonraki;
        }
    }

    
    public String yeniIsbnUret() {
        isbnSayac++;
        return String.valueOf(isbnSayac);
    }

    
    private void kitapEkleBellek(Kitap yeni) {
     
        Dugum dugum = new Dugum(yeni);
        if (bas == null) {
            bas = dugum;
        } else {
            Dugum temp = bas;
            while (temp.sonraki != null) {
                temp = temp.sonraki;
            }
            temp.sonraki = dugum;
        }

       
        kok = bstEkle(kok, yeni);
    }
    
    public Map<String, Integer> kitapTurSayisiGetir() {
        Map<String, Integer> sayac = new HashMap<>();

        Dugum temp = bas; 

        while (temp != null) {
            String tur = temp.veri.getTur();

            sayac.put(tur, sayac.getOrDefault(tur, 0) + 1);

            temp = temp.sonraki;
        }

        return sayac;
    }


   
    public void kitapEkle(Kitap yeni) {
        if (isbnIleAraHizli(yeni.getIsbn()) != null) {
            System.out.println("Bu ISBN zaten kayıtlı!");
            return;
        }
        kitapEkleBellek(yeni);
        dosyayaKaydet();
    }

   
    private BstDugum bstEkle(BstDugum kok, Kitap k) {
        if (kok == null) return new BstDugum(k);

        int cmp = k.getIsbn().compareTo(kok.veri.getIsbn());
        if (cmp < 0) {
            kok.sol = bstEkle(kok.sol, k);
        } else if (cmp > 0) {
            kok.sag = bstEkle(kok.sag, k);
        }
        return kok;
    }

    
    public Kitap isbnIleAraHizli(String isbn) {
        BstDugum temp = kok;
        while (temp != null) {
            int cmp = isbn.compareTo(temp.veri.getIsbn());
            if (cmp == 0) return temp.veri;
            else if (cmp < 0) temp = temp.sol;
            else temp = temp.sag;
        }
        return null;
    }

   
    public Kitap isbnIleAraLinear(String isbn) {
        Dugum temp = bas;
        while (temp != null) {
            if (temp.veri.getIsbn().equals(isbn)) return temp.veri;
            temp = temp.sonraki;
        }
        return null;
    }

   
    public boolean kitapSil(String isbn) {
        if (bas == null) return false;

       
        if (bas.veri.getIsbn().equals(isbn)) {
            bas = bas.sonraki;
            rebuildBST();      
            dosyayaKaydet();
            return true;
        }

        Dugum onceki = bas;
        Dugum simdiki = bas.sonraki;

        while (simdiki != null) {
            if (simdiki.veri.getIsbn().equals(isbn)) {
                onceki.sonraki = simdiki.sonraki;
                rebuildBST();
                dosyayaKaydet();
                return true;
            }
            onceki = simdiki;
            simdiki = simdiki.sonraki;
        }
        return false;
    }


    public boolean kitapGuncelle(String isbn,
                                 String yeniAd,
                                 String yeniYazar,
                                 int yeniYil,
                                 String yeniYayinEvi,
                                 String yeniTur,
                                 int yeniStok) {

        Kitap k = isbnIleAraLinear(isbn);
        if (k == null) return false;

        k.setKitapAdi(yeniAd);
        k.setYazar(yeniYazar);
        k.setYayinYili(yeniYil);
        k.setYayinEvi(yeniYayinEvi);
        k.setTur(yeniTur);
        k.setStok(yeniStok);
        

        rebuildBST();
        dosyayaKaydet();
        return true;
    }

 
    public Kitap[] tumKitaplar() {
        int sayi = kitapSayisi();
        Kitap[] dizi = new Kitap[sayi];

        int i = 0;
        Dugum temp = bas;
        while (temp != null) {
            dizi[i++] = temp.veri;
            temp = temp.sonraki;
        }
        return dizi;
    }

    public int kitapSayisi() {
        int say = 0;
        Dugum t = bas;
        while (t != null) {
            say++;
            t = t.sonraki;
        }
        return say;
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
        bas = null;
        kok = null;

        File f = new File(dosyaYolu);
        if (!f.exists()) return; 

        try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                Kitap k = Kitap.fromFileString(satir);
                if (k != null) {
                    kitapEkleBellek(k); 
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
