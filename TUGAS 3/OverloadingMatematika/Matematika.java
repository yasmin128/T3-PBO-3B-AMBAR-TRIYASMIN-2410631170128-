package OverloadingMatematika;

/**
 *
 * @author ASUS
 */
public class Matematika {
    public int pertambahan(int a, int b) {
        return a + b;
    }

    public double pertambahan(double a, double b) {
        return a + b;
    }

    public double pertambahan(double a, double b, double c) {
        return a + b + c;
    }
    
    public int pengurangan(int a, int b) {
        return a - b;
    }
}
