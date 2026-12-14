package Controller;

import uygulama.VeriMerkezi;
import kontroller.AdminYoneticisi;

public class GirisController {

    public static boolean checkUser(String username, String password) {

        AdminYoneticisi admin = VeriMerkezi.getAdminYoneticisi();

        return admin.adminKontrol(username, password);
    }
}
