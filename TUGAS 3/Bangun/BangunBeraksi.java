package Bangun;

import bangunruang.BangunDatar;  
import bangunruang.BangunRuang;  

/**
 *
 * @author ASUS
 */
public class BangunBeraksi {
        public static void main(String[] args) {
        BangunDatar bd = new BangunDatar();
        BangunRuang br = new BangunRuang();

        System.out.println("\n--- Bangun Datar ---");
        bd.persegiPanjang(10, 5);
        bd.segitiga(6, 8, 10, 8);
        bd.lingkaran(7);
        bd.persegiEmpat(12);

        System.out.println("\n--- Bangun Ruang ---");
        br.balok(4, 5, 6);
        br.prisma(12, 12, 10);
        br.tabung(7, 14);
        br.kubus(10);
    }
}
