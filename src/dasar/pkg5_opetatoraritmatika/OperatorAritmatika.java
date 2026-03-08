package dasar.pkg5_opetatoraritmatika;

import java.util.Scanner;

public class OperatorAritmatika {
    public static void main(String[] args) {
        //Penjumlahan

            int a, b, c;
            Scanner input = new Scanner(System.in);
            System.out.print("Masukkan nilai a : ");
            a = input.nextInt();
            System.out.print("Masukkan nilai b : ");
            b= input.nextInt();
            c = a + b;
            System.out.print(a + " + " + b + " = ");
            System.out.println(c);
            c = b - a ;
            System.out.println(b + " - " + a + " = " + c);
            c = a * b ;
            System.out.println(a + " x " + b + " = " + c);
            c = a / b ;
            System.out.println(a + " : " + b + " = " + c);
            c = a % b ;
            System.out.println(a + " % " + b + " = " + c);
          
    }
}
