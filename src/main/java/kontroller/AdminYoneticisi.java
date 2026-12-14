package kontroller;

import java.io.*;

public class AdminYoneticisi {

    private String dosyaYolu;

    public AdminYoneticisi(String dosyaYolu) {
        this.dosyaYolu = dosyaYolu;

        File f = new File(dosyaYolu);

        if (!f.exists()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
                bw.write("admin;1234");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean adminKontrol(String username, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                String[] p = satir.split(";");
                if (p.length == 2) {
                    if (p[0].equals(username) && p[1].equals(password)) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
