package dasar.pkg40_latihanmtd;

import java.util.Scanner;

public class LKBilPangkat {

    public static int pangkat (int a, int p){
        int hasil = a;
        for (int i = 1; i < p; i++){
            hasil *= a;
        }
        return hasil;
    }

    public static void Tpangkat (int a, int p){
        System.out.print(a + " pangkat " + p + " = ");
        System.out.println(pangkat(a, p));
    }

    public static void main(String[] args) {
        int angka, pangkat, hasil ;
        System.out.println("----- Menghitung hasil dari bil. pangkat -----");
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka   = ");
        angka = sc.nextInt();
        System.out.print("Masukkan pangkat = ");
        pangkat = sc.nextInt();
    
        System.out.println("----------------------------------------------");
        Tpangkat(angka, pangkat);

        
    }

}
