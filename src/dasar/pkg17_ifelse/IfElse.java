package dasar.pkg17_ifelse;

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Total Belanja : ");
        int total= sc.nextInt();
        
        System.out.println("Total Belanja = Rp. " + total);
        if(total >= 600000){
            System.out.println("Anda Mendapat diskon 20%");
            int diskon = total * 20/100;
            System.out.println("Total belanja setelah diskon = " + total + " - " + diskon);
            total -= diskon;
        }else if(total >= 100000 && total < 250000){
            System.out.println("Anda Mendapat diskon 10%");
            int diskon = total * 10/100;
            System.out.println("Total belanja setelah diskon = " + total + " - " + diskon);
           total -=diskon;
        }else if (total >= 250000) {
            System.out.println("Anda Mendapat diskon 15%");
            int diskon = total * 15/100;
            System.out.println("Total belanja setelah diskon = " + total + " - " + diskon);
           total -=diskon;
        }
        else{
            System.out.println("Mohon maaf anda tidak mendapatkan diskon");
        }
        System.out.println("Total yang di bayar : Rp. " + total + "\n");
        System.out.println("Termakasih Sudah Berbelanja Di Toko Kami🤟");
    }

}
