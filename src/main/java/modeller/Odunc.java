package modeller;

import java.time.LocalDate;

public class Odunc {

    private String uyeNo;       
    private String isbn;        
    private String alisTarihi; 
    private String iadeTarihi; 
    private boolean aktif;     

    public Odunc(String uyeNo, String isbn, String alisTarihi,
                 String iadeTarihi, boolean aktif) {

        this.uyeNo = uyeNo;
        this.isbn = isbn;
        this.alisTarihi = alisTarihi;
        this.iadeTarihi = iadeTarihi;
        this.aktif = aktif;
    }

    public Odunc(String uyeNo, String isbn) {

        this.uyeNo = uyeNo;
        this.isbn = isbn;
        this.aktif = true;

        LocalDate today = LocalDate.now();
        this.alisTarihi = today.toString();
        this.iadeTarihi = today.plusDays(7).toString();
    }

    public String getUyeNo() { return uyeNo; }
    public String getIsbn() { return isbn; }
    public String getAlisTarihi() { return alisTarihi; }
    public String getIadeTarihi() { return iadeTarihi; }
    public boolean isAktif() { return aktif; }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    public String toFileString() {
        return uyeNo + ";" + isbn + ";" + alisTarihi + ";" + iadeTarihi + ";" +
                (aktif ? "1" : "0");
    }

    public static Odunc fromFileString(String line) {

        String[] p = line.split(";");
        if (p.length != 5) return null; 

        return new Odunc(
                p[0],           
                p[1],            
                p[2],            
                p[3],           
                p[4].equals("1") 
        );
    }

    @Override
    public String toString() {
        return uyeNo + " | " + isbn + " | " + alisTarihi +
                " → " + iadeTarihi + " | " +
                (aktif ? "Teslim Edilmedi" : "Teslim Edildi");
    }
}
