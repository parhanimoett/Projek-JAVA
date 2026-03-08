package dasar.pkg29_deretfibonacci;

import java.util.Scanner;

public class DeretFibonacci {
    public static void main(String[] args) {
        /*
        Deret Fibonacci adalah deret bilangan saat ini adalah penjumlahan dari
        2 bilangan sebelumnya 
        contoh :
        f1 = 0
        f2 = 1
        n  = 3
        f3 = f2 + f1
           = 1 + 0
           = 1

        n = 4
        f4 = f(n -1) + f(n - 2)
        f4 = f3 + f2 
           = 1 + 1
           = 2

           0, 1, 1, 2, 3, 5, 8, 13, 21, ...
        */

        int f1 = 0;
        int f2 = 1;
        int fn;

        Scanner sc = new Scanner (System.in);
        System.out.print("Jumlah Angka : ");
        int n = sc.nextInt();

        System.out.println("----- deret Fibonacci -----");
        System.out.print(f1 + ", ");
        System.out.print(f2);

        for (int i = 1; i <= n; i++) {
            fn = f2 + f1;
            f1 = f2;
            f2 = fn;
            System.out.print(", " + fn);
            
        }

        System.out.println();
        
    }


}
