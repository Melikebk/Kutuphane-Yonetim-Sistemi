package modeller;

public class Kitap {

    private String isbn;
    private String kitapAdi;
    private String yazar;
    private int yayinYili;
    private String yayinEvi;
    private String tur;
    private int stok;

    public Kitap(String isbn, String kitapAdi, String yazar, int yayinYili,
                 String yayinEvi, String tur, int stok) {

        this.isbn = isbn;
        this.kitapAdi = kitapAdi;
        this.yazar = yazar;
        this.yayinYili = yayinYili;
        this.yayinEvi = yayinEvi;
        this.tur = tur;
        this.stok = stok;
    }



    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getKitapAdi() { return kitapAdi; }
    public void setKitapAdi(String kitapAdi) { this.kitapAdi = kitapAdi; }

    public String getYazar() { return yazar; }
    public void setYazar(String yazar) { this.yazar = yazar; }

    public int getYayinYili() { return yayinYili; }
    public void setYayinYili(int yayinYili) { this.yayinYili = yayinYili; }

    public String getYayinEvi() { return yayinEvi; }
    public void setYayinEvi(String yayinEvi) { this.yayinEvi = yayinEvi; }

    public String getTur() { return tur; }
    public void setTur(String tur) { this.tur = tur; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }






   
    public String getDurum() {
        return stok > 0 ? "Müsait" : "Ödünç Verildi";
    }

 
    public String toFileString() {
        return isbn + ";" + kitapAdi + ";" + yazar + ";" + yayinYili + ";" +
               yayinEvi + ";" + tur + ";" + stok;
    }

    public static Kitap fromFileString(String line) {
        String[] p = line.split(";");
        if (p.length < 7) return null;

        return new Kitap(
                p[0], p[1], p[2],
                Integer.parseInt(p[3]),
                p[4], p[5],
                Integer.parseInt(p[6])
        );
    }

    @Override
    public String toString() {
        return isbn + " | " + kitapAdi + " | " + yazar +
                " | " + yayinYili + " | " + yayinEvi +
                " | " + tur + " | " + stok +
                " | " + getDurum();
    }
}
