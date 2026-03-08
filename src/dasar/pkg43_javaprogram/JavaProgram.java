package dasar.pkg43_javaprogram;

import java.util.Scanner;

public class JavaProgram {
    public static void main(String[] args) {
        int x, y, z;
        Scanner sc = new Scanner (System.in);
        String ulang;
        do{
            System.out.print("Masukkan x : ");
        x = sc.nextInt();
        System.out.print("Masukkan y : ");
        y = sc.nextInt();
        System.out.println("--------------------------------");
        try {
            z = x / y;
            System.out.println("Hasil : " + z);
        } catch(Exception e){
            System.out.println("Pembagi salah");
            System.out.print("errornya : " );
            e.printStackTrace();
        }
        System.out.print("Ulang y/n : ");
        ulang = sc.next();
        System.out.println("--------------------------------");
        }while(ulang.equalsIgnoreCase("y"));
        
            
        
        
    }

}
