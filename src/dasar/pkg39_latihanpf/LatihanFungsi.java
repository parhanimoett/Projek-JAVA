package dasar.pkg39_latihanpf;

import java.util.Scanner;

public class LatihanFungsi {

    public static double tambah (double a, double b){
        return a + b ; 
    }
    public static double kurang (double a, double b){
        return a - b ; 
    }
    public static double kali (double a, double b){
        return a * b ; 
    }
    public static double bagi (double a, double b){
        return a / b ; 
    }
    public static double modulus (double a, double b){
        return a % b ; 
    }

    
    

    public static void main(String[] args) {
        double d,e;
        Scanner sc = new Scanner (System.in);
        System.out.print("a : ");
        d = sc.nextInt();
        System.out.print("b : ");
        e = sc.nextInt();

        System.out.println("----------------------------------");
        System.out.println(d + " + " + e + " = " + tambah(d,e));

        System.out.println("----------------------------------");
        System.out.println(d + " - " + e + " = " + kurang(d,e));

        System.out.println("----------------------------------");
        System.out.println(d + " x " + e + " = " + kali(d,e));

        System.out.println("----------------------------------");
        System.out.println(d + " / " + e + " = " + bagi(d,e));

        System.out.println("----------------------------------");
        System.out.println(d + " % " + e + " = " + modulus(d,e));
    }

}
