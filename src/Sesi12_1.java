public class Sesi12_1 {
    public static void main(String[] args) {
        int angka [] = {7, 2, 5, 9, 0, 1, 6};

        for (int i = 0; i < angka.length; i++) {
            System.out.println("Fase ke - " + (i + 1));

            for (int j = 0; j < angka.length - 1 - i; j++) {
                if (angka[j] > angka[j + 1]){
                    int temp = angka[j];
                    angka[j] = angka[j + 1];
                    angka[j + 1] = temp; 
                }
            
            for (int k = 0; k < angka.length; k++) {
                System.out.print(angka[k] + " ");
            }
            System.out.println();
            }
            System.out.println();
        }
    }

}
