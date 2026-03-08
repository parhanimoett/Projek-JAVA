package dasar.pkg46_arraylist;

import java.util.LinkedList;

public class Linggis {
    public static void main(String[] args) {
        LinkedList <String> hewan = new LinkedList<>();

        hewan.add("semut");
        hewan.add("sapi");
        hewan.add("kambing");
        hewan.add("kelici");

        int x = 0;

        for (String i : hewan) {
            System.out.println("Indeks ke " + x + " : " + i);
            x++;
            
        }

        System.out.println("jumlah index : " + hewan.size());

    }

}
