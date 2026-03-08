public class GoHome {
    public static void main(String[] args) {
        /* Prabowo mau pergi ke rumah Jokowi, tapi tidak tahu arah.
           Kemudian dia bertanya ke seseorang untuk menunjukkan arah.
           Prabowo mau mengecek apakah arah itu benar atau tidak.
        */

        char gmap [][] = {
            {'*', 'P', '*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*', '*', 'J'},
            {'*', '*', '*', '*', '*', '*', '*'},
            {'*', '*', '*', '*', '*', '*', '*'}
        };

        // L = Left, R = Right, U = Up, D = Down
        String petunjuk = "RDRDRDRDRD"; // benar

        int xP = 0, xJ = 0, yP = 0, yJ = 0;

        // mencari posisi awal P dan J
        for (int i = 0; i < gmap.length; i++) {
            for (int j = 0; j < gmap[i].length; j++) {
                if (gmap[i][j] == 'P') {
                    xP = i;
                    yP = j;
                } else if (gmap[i][j] == 'J') {
                    xJ = i;
                    yJ = j;
                }
            }
        }

        // mengikuti arah petunjuk
        for (int i = 0; i < petunjuk.length(); i++) {
            char arah = petunjuk.charAt(i);
            if (arah == 'D') {
                xP++;
            } else if (arah == 'U') {
                xP--;
            } else if (arah == 'L') {
                yP--;
            } else if (arah == 'R') {
                yP++;
            }
        }

        // cek apakah posisi akhir P sama dengan J
        if (xP == xJ && yP == yJ) {
            System.out.println("Petunjuk Benar");
        } else {
            System.out.println("Petunjuk Salah");
        }
    }
}
