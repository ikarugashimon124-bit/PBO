class Titik {
    private double x;
    private double y;

    public Titik(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}

class Garis {
    private Titik titikAwal;
    private Titik titikAkhir;
    private static int counterGaris = 0;

    public Garis() {
        this.titikAwal = new Titik(0, 0);
        this.titikAkhir = new Titik(1, 1);
        counterGaris++;
    }

    public Garis(Titik titikAwal, Titik titikAkhir) {
        this.titikAwal = titikAwal;
        this.titikAkhir = titikAkhir;
        counterGaris++;
    }

    public Titik getTitikAwal() {
        return titikAwal;
    }

    public void setTitikAwal(Titik titikAwal) {
        this.titikAwal = titikAwal;
    }

    public Titik getTitikAkhir() {
        return titikAkhir;
    }

    public void setTitikAkhir(Titik titikAkhir) {
        this.titikAkhir = titikAkhir;
    }

    public static int getCounterGaris() {
        return counterGaris;
    }

    public double panjangGaris() {
        return Math.sqrt(Math.pow(titikAkhir.getX() - titikAwal.getX(), 2) +
                         Math.pow(titikAkhir.getY() - titikAwal.getY(), 2));
    }

    public double gradienGaris() {
        return (titikAkhir.getY() - titikAwal.getY()) / 
               (titikAkhir.getX() - titikAwal.getX());
    }

    public Titik titikTengah() {
        return new Titik((titikAwal.getX() + titikAkhir.getX()) / 2,
                         (titikAwal.getY() + titikAkhir.getY()) / 2);
    }

    public boolean isSejajar(Garis garisLain) {
        return this.gradienGaris() == garisLain.gradienGaris();
    }

    public boolean isTegakLurus(Garis garisLain) {
        return this.gradienGaris() * garisLain.gradienGaris() == -1;
    }

    public void tampilkanTitik() {
        System.out.println("Titik Awal: (" + titikAwal.getX() + ", " + titikAwal.getY() + ")");
        System.out.println("Titik Akhir: (" + titikAkhir.getX() + ", " + titikAkhir.getY() + ")");
    }

    public String persamaanGaris() {
        double m = gradienGaris();
        double c = titikAwal.getY() - m * titikAwal.getX();
        return "y = " + m + "x + " + c;
    }
}