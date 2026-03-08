package dasar.pkg40_latihanmtd;

import java.util.Scanner;

public class LkPersegiPanjang {

    public static int luas (int p, int l){
        int L = p * l;
        return L;
    }

    public static int keliling (int p, int l){
        int K = 2 * (p + l);
        return K;
    }
    
    public static void TLuas(int p, int l){
        System.out.println("L = P x L");
        System.out.println("  = " + p + " x " + l);
        System.out.println("  = " + luas(p, l));
    }

    public static void TKeliling(int p, int l){
        System.out.println("L = 2 x (P + L)");
        System.out.println("  = " + 2 + " x (" + p + " + " + l + ")");
        System.out.println("  = " + 2 + " x " + "(" + (p + l) + ")");
        System.out.println("  = " + keliling(p, l));
    }


    public static void main(String[] args) {
        //Menghitung Luas dan Keliling Persegi Panjang
        /*
        Ls = P x L
        K = 2 x (P + L) = 2P + 2L
        */

        System.out.println("----- Menghitung luas dan keliling persegi panjang -----");
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan P = ");
        int p = sc.nextInt();

        System.out.print("Masukkan L = ");
        int l = sc.nextInt();

        System.out.println("------------------------------------------");

        if (p == l){
            System.out.println("Mohon maaf ukuran itu bukan persegi panjang");
        }

        
        TLuas(p, l);

        System.out.println("------------------------------------------");
        TKeliling(p, l);
    }

}
