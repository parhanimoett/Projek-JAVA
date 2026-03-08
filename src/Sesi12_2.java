public class Sesi12_2 {
    public static void main(String[] args) {
        int angka [] = {7, 2, 5, 9, 0, 1, 6};

        for (int i = 0; i < angka.length; i++) {
            System.out.println("Fase ke - " + (i + 1));

            int indeksterkecil = i;

            for (int j = i; j < angka.length ; j++) {
                if (angka[j] < angka[indeksterkecil]){
                    indeksterkecil = j;
                }

                
            
            }
            int temp = angka[indeksterkecil];
                angka[indeksterkecil] = angka[i];
                angka[i] = temp; 
            
            for (int k = 0; k < angka.length; k++) {
                System.out.print(angka[k] + " ");

            
            }
            System.out.println();
        }
        System.out.println();
    }

}
