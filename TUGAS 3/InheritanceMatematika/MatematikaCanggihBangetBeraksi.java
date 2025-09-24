package InheritanceMatematika;

/**
 *
 * @author ASUS
 */
public class MatematikaCanggihBangetBeraksi {
    public static void main(String[] args) {
        MatematikaCanggihBanget mcb = new MatematikaCanggihBanget();
        
        int a = 10;
        int b = 7;
        int c = 5;
                
        System.out.println("Pertambahan: " + mcb.pertambahan(a, b));
        System.out.println("Pengurangan: " + mcb.pengurangan(a, b));
        System.out.println("Perkalian: " + mcb.perkalian(a, b));
        System.out.println("Pembagian: " + mcb.pembagian(a, b));
        System.out.println("Modulus: " + mcb.modulus(a, b));
        System.out.println("Pertambahan Tiga: " + mcb.pertambahanTiga(a, b, c));
    }
}
