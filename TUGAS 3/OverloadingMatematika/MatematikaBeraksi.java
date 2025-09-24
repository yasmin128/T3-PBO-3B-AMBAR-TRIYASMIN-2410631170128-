package OverloadingMatematika;

/**
 *
 * @author ASUS
 */
public class MatematikaBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih mc = new MatematikaCanggih("2410631170128", "Ambar Triyasmin");
        mc.info();
        
        System.out.println("\n--- Hasil uji Pertambahan---");
        System.out.println("Pertambahan (12.5 + 28.7 + 14.2) = " + mc.pertambahan(12.5, 28.7, 14.2));
        System.out.println("Pertambahan (12.6 + 28 + 14) = " + mc.pertambahan(12.6, 28, 14));
        System.out.println("Pertambahan (23 + 34.5) = " + mc.pertambahan(23, 34.5));
        System.out.println("Pertambahan (3.4 + 9) = " + mc.pertambahan(3.4, 9));
        
        System.out.println("\n--- Hasil uji operasi yang lain ---");
        System.out.println("Perkalian (3 * 2) = " + mc.perkalian(3, 2));
        System.out.println("Pembagian (28 / 14) = " + mc.pembagian(28, 14));
        System.out.println("Modulus (28 % 3) = " + mc.modulus(28, 3));
    }   
}
