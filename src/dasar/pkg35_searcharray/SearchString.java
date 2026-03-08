package dasar.pkg35_searcharray;

import java.util.Scanner;

public class SearchString {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String a [] = {
            "tahu",
            "tempe",
            "telur",
        };

        System.out.println("Mau makan sama apa : ");

        for (int i = 0; i < a.length; i++) {
            System.out.println((i + 1) + ". " + a[i] );
        }

        System.out.println("------------------------------------");
        
        System.out.print("Cari : ");
        String cari = sc.nextLine();
        int detect = 0;
        
        for (int i = 0; i < a.length; i++) {
            if (cari.equalsIgnoreCase(a[i])){
                System.out.println("Ada di etalase : " + (i + 1));
                detect++;
            }
            
            
        }

        if (detect == 0){
            System.out.println("Maaf menu tidak tersedia");

    }

}
}


