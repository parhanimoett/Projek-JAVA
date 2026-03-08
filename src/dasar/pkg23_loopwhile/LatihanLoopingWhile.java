package dasar.pkg23_loopwhile;

import java.util.Scanner;

public class LatihanLoopingWhile {
    public static void main(String[] args) {
        int a, b, split;
        System.out.println("Bilangan Genap");
        Scanner sc = new Scanner (System.in);
        System.out.print("Awal : ");
        a = sc.nextInt ();
        System.out.print("Akhir : ");
        b = sc.nextInt ();
        split = 1;
        while(a <= b){
            int hasil = a % 2;
            if(hasil == 0){
                System.out.print( a + " ");
                if(split == 5){
                System.out.println();
                split = 0;
            }
            split++;
            }
            a++;
            
        }
    }

}
