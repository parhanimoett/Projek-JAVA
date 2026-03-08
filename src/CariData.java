import java.util.Scanner;

public class CariData {
    public static void main(String[] args) {
        LinearSeacrh ls = new LinearSeacrh();
        int nilai [] = {90, 70 , 100, 60, 50, 85};
        System.out.print("Cari nilai : ");
        Scanner sc = new Scanner(System.in);
        int cari = sc.nextInt();
        int posisi = ls.cariData(nilai,cari);

        if(posisi == -1){
            System.out.println("Data tidak ditemukan");
        }
        else {
            System.out.println("Data ada di posisi : " + posisi);
        }
    } 

}
