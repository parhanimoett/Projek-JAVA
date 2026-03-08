import java.util.Scanner;

public class ArraySaya {
    public static void main(String[] args) {
        // rata-rata = total data / banyak data


        double nilai, jml, total = 0, r = 0;
      Scanner sc = new Scanner (System.in);
      System.out.print("berapa nilai = ");
      nilai = sc.nextInt();

      for (int i = 0; i < nilai; i++) {
          System.out.print("nilai ke - " + (i + 1) + " = ");
          jml = sc.nextInt();
          total += jml; // total  = total + jml
          r = total/nilai;
        
      }

      System.out.println("total = " + total);
      System.out.println("rerata = " + r);


      
      
    }

}
