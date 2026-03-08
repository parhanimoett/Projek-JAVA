package dasar.pkg39_latihanpf;

import java.util.Scanner;

public class LatihanProsedur {

    public static void operasi (int a, int b){
        
        int c;
        c = a + b; 
        System.out.println("c = a + b \n" + "  = " + a + " + " + b +"\n" + "  = " + (a + b));

        System.out.println("----------------------------");
        c = a - b; 
        System.out.println("c = a - b \n" + "  = " + a + " - " + b +"\n" + "  = " + (a - b));

        System.out.println("----------------------------");
        c = a * b; 
        System.out.println("c = a x b \n" + "  = " + a + " x " + b +"\n" + "  = " + (a * b));

        System.out.println("----------------------------");
        c = a / b; 
        System.out.println("c = a : b \n" + "  = " + a + " : " + b +"\n" + "  = " + (a / b));

        System.out.println("----------------------------");
        c = a % b; 
        System.out.println("c = a % b \n" + "  = " + a + " % " + b +"\n" + "  = " + (a % b));
    }

    
    

    public static void main(String[] args) {
        int a,b;
        Scanner sc = new Scanner (System.in);
        System.out.print("Masukkan nilai a : ");
        a = sc.nextInt();
        System.out.print("Masukkan nilai b : ");
        b = sc.nextInt();
       operasi(a,b);
    }
}
