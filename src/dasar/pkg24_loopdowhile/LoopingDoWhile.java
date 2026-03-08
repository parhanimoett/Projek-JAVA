package dasar.pkg24_loopdowhile;

import java.util.Scanner;

public class LoopingDoWhile {
    public static void main(String[] args) {
        int awal, akhir;
        Scanner sc = new Scanner (System.in);
        System.out.print("Awal  : ");
        awal = sc.nextInt();
        System.out.print("Akhir : ");
        akhir = sc.nextInt();
        do{
            System.out.print(awal + " ");
            awal++;
        }while(awal <= akhir);
        
    }

}
