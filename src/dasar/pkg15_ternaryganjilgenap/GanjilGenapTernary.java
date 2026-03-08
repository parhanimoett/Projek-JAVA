package dasar.pkg15_ternaryganjilgenap;

import java.util.Scanner;

public class GanjilGenapTernary {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka : ");
        int nilai = sc.nextInt();

        
        String hasil = nilai %2 ==0?"Genap":"Ganjil";
        System.out.println("Bilangan anda : " + hasil);
    }

}
