package dasar.pkg38_parameter;

import java.util.Scanner;

public class Parameter {

    public static void siswa (String nama, int umur){
        System.out.println(nama + " berumur " + umur +" th");
}

    public static void main(String[] args) {
        String nm;
        int umr;
        Scanner sc = new Scanner (System.in);
        System.out.print("nama : ");
        nm = sc.nextLine();
        System.out.print("Umur : ");
        umr = sc.nextInt();

        siswa(nm,umr);
        

        
    }

}
