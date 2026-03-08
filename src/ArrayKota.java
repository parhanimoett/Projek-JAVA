import java.util.Scanner;

public class ArrayKota {
    public static void main(String[] args) {
        String kota []=
        {"Sukabumi","Cianjur","Bandung",
        "Garut","Tasik","Ciamis","Banjar","Cilacap"};

        //Tarif per kota 5000
        System.out.println("Hitung Tarif Bus");
        Scanner sc = new Scanner(System.in);
        System.out.print("Terminal Berangkat : ");
        String kotaAwal = sc.next();
        System.out.print("Terminal Tujuan : ");
        String kotaAkhir = sc.next();

        int indeksAwal = 0;
        int indeksAkhir = 0;
        for (int i = 0; i < kota. length; i++) {
            if(kota[i].equals(kotaAwal)) {
                indeksAwal = i;
            }
            else if(kota[i].equals(kotaAkhir)){
                indeksAkhir = i;
            }

            System.out.println("indeks Awal :" + indeksAwal);
            System.out.println("indeks Awal :" + indeksAkhir);
            int biaya = (indeksAkhir - indeksAwal) * 5000;
            if(biaya < 0){
                biaya = biaya * -1;
            }
            System.out.println("Tarif Bus :" + biaya);
        }

    }
}
