package dasar.pkg3_datainput;
import java.util.Scanner;

public class Input {
public static void main(String[] args) {
    int isi;
    Scanner input = new Scanner(System.in);
    System.out.print("Masukan kata : ");
    isi = input.nextInt();

    System.out.println("input : " + isi);
}
}
