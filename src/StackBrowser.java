
public class StackBrowser {
     int ukuranMaks = 100;
     int topBack = -1;
     int topForward = -1;
     String[] tumpukanBelakang = new String[ukuranMaks];
     String[] tumpukanDepan = new String[ukuranMaks];
     String halamanSekarang = null;


    public void bukaHalaman(String url) {
        if (halamanSekarang != null) {
            pushBack(halamanSekarang);
        }
        halamanSekarang = url;
        clearForward();
        System.out.println("Output: Anda sekarang berada di halaman " + halamanSekarang);
    }

    public void kembali() {
        if (!isBackEmpty()) {
            pushForward(halamanSekarang);
            halamanSekarang = popBack();
            System.out.println("Output: Anda sekarang berada di halaman " + halamanSekarang);
        } else {
            System.out.println("Output: Anda sudah di halaman paling belakang");
        }
    }

    public void maju() {
        if (!isForwardEmpty()) {
            pushBack(halamanSekarang);
            halamanSekarang = popForward();
            System.out.println("Output: Anda sekarang berada di halaman " + halamanSekarang);
        } else {
            System.out.println("Output: Anda sudah di halaman paling depan");
        }
    }

    public void pushBack(String value) {
        if (topBack < ukuranMaks - 1) {
            topBack++;
            tumpukanBelakang[topBack] = value;
        }
    }

    public String popBack() {
        if (topBack >= 0) {
            String value = tumpukanBelakang[topBack];
            topBack--;
            return value;
        }
        return null;
    }

    public boolean isBackEmpty() {
        return topBack == -1;
    }

    public void pushForward(String value) {
        if (topForward < ukuranMaks - 1) {
            topForward++;
            tumpukanDepan[topForward] = value;
        }
    }

    public String popForward() {
        if (topForward >= 0) {
            String value = tumpukanDepan[topForward];
            topForward--;
            return value;
        }
        return null;
    }

    public boolean isForwardEmpty() {
        return topForward == -1;
    }

    public void clearForward() {
        topForward = -1;
    }
}
