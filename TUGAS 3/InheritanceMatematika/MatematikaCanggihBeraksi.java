package InheritanceMatematika;

/**
 *
 * @author ASUS
 */
public class MatematikaCanggihBeraksi {
    public static void main(String[] args) {
        MatematikaCanggih mc = new MatematikaCanggih();
        
        int a = 10;
        int b = 7;
                
        System.out.println("Pertambahan: " + mc.pertambahan(a, b));
        System.out.println("Pengurangan: " + mc.pengurangan(a, b));
        System.out.println("Perkalian: " + mc.perkalian(a, b));
        System.out.println("Pembagian: " + mc.pembagian(a, b));
        System.out.println("Modulus: " + mc.modulus(a, b));
    }
}
