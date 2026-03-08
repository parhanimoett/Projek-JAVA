import java.util.Scanner;

public class Enkripsi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Matriks A : ");
        int a = sc.nextInt();
        System.out.print("Matriks B : ");
        int b = sc.nextInt();
        System.out.print("Matriks C : ");
        int c = sc.nextInt();
        System.out.print("Matriks D : ");
        int d = sc.nextInt();

        HillCipher hc = new HillCipher(a, b, c, d);

        sc.nextLine(); // buang enter
        System.out.print("Isikan kalimat : ");
        String kalimat = sc.nextLine().toUpperCase();

        System.out.println("1. Enkripsi");
        System.out.println("2. Dekripsi");
        System.out.print("Masukkan pilihan : ");
        int pilihan = sc.nextInt();

        if(!hc.isDeterminan()){
            System.out.println("Ulangi lagi, Determinan harus = 1");
            return;
        }

        kalimat = hc.addSpace(kalimat);
        int[] arrKalimat = hc.word2Array(kalimat);

        if(pilihan == 2){
            hc.inversmatriks();
        }

        for(int i = 0; i < arrKalimat.length; i += 2){
            int x = arrKalimat[i];
            int y = arrKalimat[i + 1];

            arrKalimat[i]     = (x * hc.a + y * hc.c) % 27;
            arrKalimat[i + 1] = (x * hc.b + y * hc.d) % 27;
        }

        System.out.println("Hasil : " + hc.array2Word(arrKalimat));
    }
}
