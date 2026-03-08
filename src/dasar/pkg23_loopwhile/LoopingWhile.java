package dasar.pkg23_loopwhile;

import java.util.Scanner;

public class LoopingWhile {
    public static void main(String[] args) {

        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan awal : ");
        a = sc.nextInt();
        System.out.print("Akhir : ");
        b = sc.nextInt();

        if (a > b){
    while(a >= b){
        System.out.print(a + " ");
        a--;
        }
        
        
    } else {
        System.out.println("a < b");
    }

    }
    }


