package dasar.pkg22_loopfor;

import java.util.Scanner;

public class LatihanLoopingFor {
    public static void main(String[] args) {
        System.out.println("Bilangan Genap");
        int a, b;
        Scanner sc = new Scanner (System.in);
        System.out.print("Awal : ");
        a = sc.nextInt();
        System.out.print("Akhir : ");
        b = sc.nextInt();

        if (a < b){
            for (int i = a; i <= b; i++) {
            int hasil = i % 2;
            if (hasil == 0){
            System.out.print(i + " ");
            }
        }
        }else {
            System.out.println("awal > akhir");
        }

    }

}
