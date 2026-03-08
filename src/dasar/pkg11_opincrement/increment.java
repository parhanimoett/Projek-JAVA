package dasar.pkg11_opincrement;

public class increment {
    public static void main(String[] args) {

        /*
        Increment
        Post Increment -> a = i;  i = i + 1;
        a++
        pre Increment -> i = i + 1: a = 1;
        ++a
        */
        int a;
        int i = 1;
        a = i++ ;
        System.out.println(i);
        System.out.println(a);
        System.out.println(i);
        System.out.println(i);
        System.out.println(i);
    }

}
