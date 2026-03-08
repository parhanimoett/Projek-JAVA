
import java.util.Scanner;



public class SukaSukaBolehh {
    public static void main(String[] args) {
        String nama, alamat, loop;
        Scanner sc = new Scanner(System.in);

        do {    
        System.out.print("nama : ");
        nama = sc.nextLine();
        System.out.print("alamat : ");
        alamat = sc.nextLine();

        System.out.println(nama + " tinggal di " + alamat);

        System.out.print("ulang y/n : ");
        loop = sc.nextLine();

        System.out.println("---------------------------------");
            
        } while (loop.equalsIgnoreCase("y"));

        System.out.println("----- Program selesai -----");
    }

}
