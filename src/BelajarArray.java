import java.util.Arrays;

public class BelajarArray {
    public static void main(String[] args) {
        String students [] = new String [5];

        //Memberi nilai pada array
        students [0] ="Adi";
        students [1] ="Robi";
        students [2] ="deni";
        students [3] ="Andi";
        students [4] ="Egi";

        int scores [] = {100, 90, 60, 70, 50};

        //Mengskses nilai array
        System.out.println("Nilai" + students [0] + "=" + scores[0]);

        //Mengakses semua nilai
        System.out.println(Arrays.toString(students));

        //Menggunakan Looping
        for (int i = 0; i < students. length; i++) {
            System.out.println(students [i]);
        }
            
        //Mencari nilai rata-rata
        int total = 0;
        for(int i = 0; i < scores.length; i++) {
            total = total + scores[i];
        }

        double rata2 = total /scores. length;
        System.out.println("Rata-rata :" + rata2);

        }
    }

