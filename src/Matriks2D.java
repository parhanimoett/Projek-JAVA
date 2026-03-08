
import java.util.Scanner;

public class Matriks2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===Penjumlahan Matriks===");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pengurangan");
        System.out.println("======================");
        System.out.print("Pilih Menu : ");
        int menu = sc.nextInt();
        System.out.print("Isikan Jumlah Baris : ");
        int baris = sc.nextInt();
        System.out.print("Isikan Jumalah Kolom : ");
        int kolom = sc.nextInt();

        int matA [][] = new int [baris][kolom];
        int matB [][] = new int [baris][kolom];
        int hasil [][]= new int [baris][kolom];
        for (int i = 0; i <matA.length; i++) {
            for (int j = 0; j <matA[i].length; j++) {
                System.out.print("Nilai Matriks A : " + i + "," + j );
                matA [i][j] = sc.nextInt();
                System.out.print("Nilai Matriks B : " + i + "," + j );
                matB [i][j] = sc.nextInt();
                if(menu==1){
                    hasil[i][j] = matA[i][j] + matB[i][j];
                }
                else if (menu==2){
                    hasil [i][j] = matA [i][j] - matB [i][j];
                }
                
            }
            
        }
        
        // Tampilkan Nilai Array Matriks A
        for (int i = 0; i < matA.length; i++) {
            for (int j = 0; j < matA[i].length; j++) {
                System.out.print(matA[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("==========");
        for (int i = 0; i < matA.length; i++) {
            for (int j = 0; j < matA[i].length; j++) {
                System.out.print(matB[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("==========");
        for (int i = 0; i < matA.length; i++) {
            for (int j = 0; j < matA[i].length; j++) {
                System.out.print(hasil[i][j] + " ");
            }
            System.out.println();
        }


    }
}
