public class MGaris {
    public static void main(String[] args) {
        Garis garis1 = new Garis();
        Garis garis2 = new Garis(new Titik(-2, 0), new Titik(0, 4));

        garis1.tampilkanTitik();
        garis1.panjangGaris();
        garis1.gradienGaris();
        garis1.titikTengah().getX();
        garis1.titikTengah().getY();
        garis1.persamaanGaris();

        garis2.tampilkanTitik();
        garis2.panjangGaris();
        garis2.gradienGaris();
        garis2.titikTengah().getX();
        garis2.titikTengah().getY();
        garis2.persamaanGaris();

        garis1.isSejajar(garis2);
        garis1.isTegakLurus(garis2);

        Garis.getCounterGaris();
    }
}