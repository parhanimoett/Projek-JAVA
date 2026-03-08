package dasar.pkg40_latihanmtd;

import java.util.Scanner;

public class LkLingkaran {

    public static double luas(double phi, double r){ 
        double L = phi * r * r;
        return L;
    }

    public static double keliling(double phi, double r){
        double d = 2 * r ;
        double K = phi * d;
        return K;
    }
 
    public static void TLuas(double phi, double r){
        System.out.println("L = phi x r x r");
        System.out.println("  = " + phi + " x " + r + " x " + r);
        System.out.println("  = " + luas(phi, r));
    }

    public static void TKeliling(double phi, double r){
        System.out.println("K = phi x d");
        System.out.println("  = phi x 2 x r");
        System.out.println("  = " + phi + " x " + 2 + " x " + r);
        System.out.println("  = " + keliling(phi, r));
    }
    //Luas dan Keliling Lingkaran
        /*
        Luas = phi x r x r
        Keliling = phi x diameter
        d = 2 x r
        */

    public static void main(String[] args) {
        final double phi = 3.14;
        Scanner sc = new Scanner (System.in);
        System.out.println("----- Menghitung luas dan keliling lingkaran -----");
        System.out.print("Masukkan r = ");
        double r = sc.nextInt();

        System.out.println("--------------------------------");
        TLuas(phi, r);

        System.out.println("--------------------------------");
        TKeliling(phi, r);
        


    }

}
