package dasar.pkg40_latihanmtd;

import java.util.Scanner;

public class LkPersegi {

    public static int luas(int s){
        return s * s;
    }

    public static int keliling(int s){
        return 4 * s;
    }

    public static void Tkeliling (int s){
        System.out.println("K = s x s");
        System.out.println("  = " + 4 + " x " + s);
        System.out.println("  = " + keliling(s));
    }

    public static void Tluas (int s){
        System.out.println("L = s x s");
        System.out.println("  = " + s + " x " + s);
        System.out.println("  = " + luas(s));
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("----- Menghitung luas dan keliling persegi -----");
        System.out.print("Masukkan sisi : ");
        int s = sc.nextInt();

        System.out.println("----------------------------");
        Tkeliling(s);

        System.out.println("----------------------------");
        Tluas(s);
    }

}
