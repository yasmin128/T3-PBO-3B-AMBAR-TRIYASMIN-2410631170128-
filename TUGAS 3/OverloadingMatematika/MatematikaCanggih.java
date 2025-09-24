package OverloadingMatematika;

/**
 *
 * @author ASUS
 */
public class MatematikaCanggih extends Matematika {
    private String nim;
    private String nama;

    public MatematikaCanggih(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public int perkalian(int a, int b) {
        return a * b;
    }

    public int pembagian(int a, int b) {
        return a / b;
    }

    public int modulus(int a, int b) {
        return a % b;
    }

    public void info() {
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
    }
}
