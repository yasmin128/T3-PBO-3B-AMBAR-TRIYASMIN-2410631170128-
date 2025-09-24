package bangunruang;

/**
 *
 * @author ASUS
 */
public class BangunDatar {
    public void persegiPanjang(double p, double l) {
        double luas = p * l;
        double keliling = 2 * (p + l);
        System.out.println("Persegi Panjang => Luas: " + luas + ", Keliling: " + keliling);
    }

    public void segitiga(double a, double b, double c, double t) {
        double luas = 0.5 * a * t;
        double keliling = a + b + c;
        System.out.println("Segitiga => Luas: " + luas + ", Keliling: " + keliling);
    }

    public void lingkaran(double r) {
        double luas = Math.PI * r * r;
        double keliling = 2 * Math.PI * r;
        System.out.println("Lingkaran => Luas: " + luas + ", Keliling: " + keliling);
    }

    public void persegiEmpat(double s) {
        double luas = s * s;
        double keliling = 4 * s;
        System.out.println("Persegi => Luas: " + luas + ", Keliling: " + keliling);
    }
}