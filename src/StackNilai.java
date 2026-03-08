public class StackNilai {
public static void main(String[] args) {
    //reference
    StackArray s1 = new StackArray(4);

    s1.push( 5);
    s1.push( 10);
    s1.push( 8);
    s1.push( 100);
    s1.push( 600);
    s1.infoStack();

    int n = s1.pop();
    s1.infoStack();
    System.out.println(n);
    n = s1.pop();
    System.out.println(n);
    n = s1.pop();
    System.out.println(n);
    n = s1.pop();
    System.out.println(n);

    //Coba Reverse Kata/Kalimat
    //Palindrome
}
}
