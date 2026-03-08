public class Gaskeun {
    public static void main(String[] args) {
        String kontak [][] = {
                {"Ucup", " - *123#"},
                {"Ujang", " - *555#", " - Call center"},
                {"Asep", " - *888#"},
                {"Mail", " - *505#", " -  Pulsa darurat", " - Bonus"}
        };

        for (int i = 0; i < kontak.length; i++) {
            for (int j = 0; j < kontak[i].length; j++) {
                System.out.print(kontak[i][j]);
            }
            System.out.println();
        }

        
     
    }

}
