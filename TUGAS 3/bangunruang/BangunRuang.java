package bangunruang;

/**
 *
 * @author ASUS
 */
public class BangunRuang extends BangunDatar {
    public void balok(double p, double l, double t) {
        double volume = p * l * t;
        double luasPermukaan = 2 * ((p * l) + (p * t) + (l * t));
        System.out.println("Balok => Volume: " + volume + ", Luas Permukaan: " + luasPermukaan);
    }

    public void prisma(double luasAlas, double kelilingAlas, double t) {
        double volume = luasAlas * t;
        double luasPermukaan = 2 * luasAlas + kelilingAlas * t;
        System.out.println("Prisma => Volume: " + volume + ", Luas Permukaan: " + luasPermukaan);
    }

    public void tabung(double r, double t) {
        double volume = Math.PI * r * r * t;
        double luasPermukaan = 2 * Math.PI * r * (r + t);
        System.out.println("Tabung => Volume: " + volume + ", Luas Permukaan: " + luasPermukaan);
    }

    public void kubus(double s) {
        double volume = s * s * s;
        double luasPermukaan = 6 * s * s;
        System.out.println("Kubus => Volume: " + volume + ", Luas Permukaan: " + luasPermukaan);
    }
}