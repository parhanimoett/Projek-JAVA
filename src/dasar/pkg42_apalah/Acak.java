package dasar.pkg42_apalah;

public class Acak {
    public static void main(String[] args) {
        // int a = 10;
        // int b = 50;
        // int angka = a + (int)(Math.random()*((b-a)+1));

        // System.out.println(angka);

        // Random acak = new Random ();
        // int angka;
        // angka = acak.nextInt(100);

        String buah [] = {"Mangga",
                           "Jeruk",
                           "Apel",
                           "Durian",
                           "Melon"
                            };
        int x = 0;
        int y = buah.length - 1;

        System.out.println();
        
        for (int i = 0; i < 3; i++) {
            int angka = x+(int)(Math.random()*((y-x)+1));
        System.out.println(buah[angka]);
        }
        
        
        
        // for (int i = 0; i < 10; i++) {
        //     angka = acak.nextInt(1000);
        //     System.out.println(angka);
        // }
    }

}
