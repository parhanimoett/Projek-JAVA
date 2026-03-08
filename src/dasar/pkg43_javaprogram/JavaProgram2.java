package dasar.pkg43_javaprogram;

public class JavaProgram2 {
    public static void main(String[] args) {
        String nama = "Asep Racing";
        System.out.println("jml karakter \t: " + nama.length());
        System.out.println("lowercase \t: " + nama.toLowerCase());
        System.out.println("uppercase \t:" + nama.toUpperCase());

        System.out.println("char [0] \t: " + nama.charAt(0));
        String kata [] = nama.split(" ");
        System.out.println("Nama depan \t: " + kata[0] + "\n" + "Nama belakang \t: " + kata[1]);
        System.out.println("jml kata : " + kata.length);
    }

}
