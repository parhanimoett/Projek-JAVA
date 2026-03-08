package dasar.pkg13_oplogika;

public class OperatorLogika {
    public static void main(String[] args) {
        //Logika
        /*
        NOT -> !
        AND -> &&
        OR  -> ||
        */
       boolean lulus = true;
       System.out.println(!lulus + "\n");

       boolean a = true;
       boolean b = false;
       boolean c = a && b;
       System.out.println(c + "\n");

       boolean d = false;
        boolean e = true;
        boolean f = a || b;
        System.out.println(f);
        
    }

}
