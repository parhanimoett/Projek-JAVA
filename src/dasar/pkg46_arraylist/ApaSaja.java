package dasar.pkg46_arraylist;

import java.util.ArrayList;

public class ApaSaja {
    public static void main(String[] args) {
        ArrayList <String> buah = new ArrayList<>();
        buah.add("Mangga");
        buah.add("jeruk");
        buah.add("Sirsak");
        buah.add("Ucup");

        buah.remove(3);

        buah.set(2, "Ujang");      
         System.out.println("Get index ke 1: " + buah.get(1)); 

        int x = 0;

        for (String  i : buah){
            System.out.println("Index ke " + x + " : " + i);
            x++;
        }

        
        
        System.out.println("jml index : "  + buah.size());
    }

}
