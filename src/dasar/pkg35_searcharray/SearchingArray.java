package dasar.pkg35_searcharray;

import java.util.Scanner;

public class SearchingArray {
    public static void main(String[] args) {
        int a [] = {2,3,4,10,2,15,6,5,9,1,20};

        Scanner sc = new Scanner(System.in);
        

        System.out.print("Data : ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

        System.out.println();
        System.out.print("Cari : ");
        int cari = sc.nextInt();
        System.out.println("---------------------------------");
        System.out.println("Hasil cari : ");
        int apalah = 0;

        for (int i = 0; i < a.length; i++) {
            if (cari == a[i]){
                System.out.println("Di index ke : " + i);
                apalah++;
            }
            
        }
        if (apalah == -1){
                System.out.println("Data tidak ada!");
        }
    }

}
