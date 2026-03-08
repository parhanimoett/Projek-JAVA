package dasar.pkg36_arrmultidimensi;

public class ArrMul {
    public static void main(String[] args) {
        // String buah [][] = new String [3][3];
        // buah [0][0] = "Mangga";
        // buah [0][1] = "Apel";
        // buah [0][2] = "Manggis";
        // buah [1][0] = "Sirsak";
        // buah [1][1] = "Rambutan";
        // buah [1][2] = "Semangka";
        // buah [2][0] = "Durian";
        // buah [2][1] = "Melon";
        // buah [2][2] = "Salak";

        String alamat [][] = {
            {"Parhan", "Sukabumi"},
            {"Kaizoo", "Mars"},
        };

        System.out.print (alamat[0][0] + " - ");
        System.out.println(alamat[0][1]);
        System.out.print (alamat[1][0] + " - ");
        System.out.println(alamat[1][1]);
    }

}
