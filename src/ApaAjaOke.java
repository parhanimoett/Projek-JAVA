
import java.util.Scanner;

public class ApaAjaOke {
    public static void main(String[] args) {
        int awal, akhir;
        Scanner sc = new Scanner(System.in);
        System.out.print("nilai awal : ");
        awal = sc.nextInt();
        System.out.print("nilai akhir : ");
        akhir = sc.nextInt();

        if (awal < akhir){
            while (awal <= akhir) { 
            System.out.print(awal + " ");
            awal++;
        }
        }else{
            System.out.println("Maaf nilai yang anda inputkan salah");
        }

        
    }

}
