package dasar.pkg21_switch;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        System.out.println("----- Pilih Gender -----");
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Input L/P : ");
        String pil = sc.next().toUpperCase();

        switch(pil){
            case "L":
                System.out.println("Laki - laki");
                break;
            case "P":
                System.out.println("Perempuan");
                break;
            default:
                System.out.println("Input salah");
        }
    }

}
