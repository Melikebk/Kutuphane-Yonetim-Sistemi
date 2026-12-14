package modeller;

public class Uye {

    private String uyeNo;   
    private String ad;
    private String soyad;
    private String telefon;
    private String email;
    private String adres;
    private boolean aktif;   

    public Uye(String uyeNo, String ad, String soyad,
               String telefon, String email, String adres,
               boolean aktif) {

        this.uyeNo = uyeNo;
        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
        this.email = email;
        this.adres = adres;
        this.aktif = aktif;
    }

    public String getUyeNo() { return uyeNo; }
    public void setUyeNo(String uyeNo) { this.uyeNo = uyeNo; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAdres() { return adres; }
    public void setAdres(String adres) { this.adres = adres; }

    public boolean isAktif() { return aktif; }
    public void setAktif(boolean aktif) { this.aktif = aktif; }

    public String toFileString() {
        return uyeNo + ";" + ad + ";" + soyad + ";" + telefon + ";" +
                email + ";" + adres + ";" + (aktif ? "1" : "0");
    }

    public static Uye fromFileString(String line) {
        String[] p = line.split(";");
        if (p.length < 7) return null;

        return new Uye(
                p[0],     
                p[1],      
                p[2],      
                p[3],      
                p[4],     
                p[5],        
                p[6].equals("1")  
        );
    }

    @Override
    public String toString() {
        return uyeNo + " | " + ad + " " + soyad + " | " + telefon + " | " + email +
                " | " + (aktif ? "Aktif" : "Pasif");
    }
}
