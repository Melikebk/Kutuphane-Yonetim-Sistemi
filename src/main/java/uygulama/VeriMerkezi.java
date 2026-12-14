package uygulama;

import kontroller.KitapYoneticisi;
import kontroller.UyeYoneticisi;
import kontroller.OduncIslemleri;
import kontroller.AdminYoneticisi;

public class VeriMerkezi {

    private static final KitapYoneticisi kitapYoneticisi =
            new KitapYoneticisi("data/kitaplar.txt");

    private static final UyeYoneticisi uyeYoneticisi =
            new UyeYoneticisi("data/uyeler.txt");  

    private static final OduncIslemleri oduncIslemleri =
            new OduncIslemleri("data/odunc.txt");
    
    private static final AdminYoneticisi adminYoneticisi =
            new AdminYoneticisi("data/admin.txt");

    public static AdminYoneticisi getAdminYoneticisi() {
        return adminYoneticisi;
    }
    public static KitapYoneticisi getKitapYoneticisi() {
        return kitapYoneticisi;
    }

    public static UyeYoneticisi getUyeYoneticisi() {
        return uyeYoneticisi;
    }

    public static OduncIslemleri getOduncIslemleri() {
        return oduncIslemleri;
    }
}
