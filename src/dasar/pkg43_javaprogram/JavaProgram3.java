package dasar.pkg43_javaprogram;

import dasar.programjava.Deklarasi;

class Bahan{
    int x = 5;
}

public class JavaProgram3 {
    public static void main(String [] args) {
        Bahan obj = new Bahan ();
        System.out.println(obj.x + 10);
        Kebutuhan objkebutuhan = new Kebutuhan ();
        Deklarasi objDeklarasi = new Deklarasi ();


        System.out.println(obj.x);
        System.out.println(objkebutuhan.nama + " - " + objkebutuhan.umur);
        System.out.println(objDeklarasi.ttl);
    }

}
