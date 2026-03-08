package dasar.pkg36_arrmultidimensi;

public class LengthArrMul {
    public static void main(String[] args) {
        String kontak [][] = {
            {"Asep", "   (*123#)"},
            {"budi", "   (*888#)", "  #Call Center"},
            {"Ujang", "  (*555#)"},
            {"Mail","   (08900)", "  Ujang kedu"}
        };

        for (int i = 0; i < kontak.length; i++) {
            for (int j = 0; j < kontak[i].length; j++) {
                System.out.print(kontak[i][j]);
                
            }
            System.out.println();

            
            
            
        }
    }

}
