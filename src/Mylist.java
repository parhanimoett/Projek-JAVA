
import java.util.ArrayList;

public class Mylist {
    public static void main(String[] args) {
        ArrayList <String> buah = new ArrayList<>();
        buah.add("Mangga");
        buah.add("Jeruk");
        buah.add("Rambutan");
        buah.add("Mengkudu");

        buah.set(1, "Jambu");

        buah.remove(0);

        

        int x = 0;
        for (String i : buah) {
            System.out.println("index ke - " + x + " : " + i);
            x++;
        }
        
        System.out.println("jml index : " + buah.size());

        System.out.println("Sebelum : " + buah);

        buah.clear();
        System.out.println("Sesudah : " + buah);
    }
}
