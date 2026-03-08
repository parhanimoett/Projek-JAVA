public class BubbleSortStepByStep {
    public static void main(String[] args) {

        int[] data = {100, 90, 73, 60, 2, 41};

        System.out.println("Data awal:");
        printArray(data);
        System.out.println(" ");

        for (int i = 0; i < data.length - 1; i++) {
            System.out.println("Fase ke - " + (i + 1));

            for (int j = 0; j < data.length - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
                printArray(data);
            }
            System.out.println(" ");
        }

        System.out.println("Hasil akhir:");
        printArray(data);
    }

    static void printArray(int[] arr) {
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }
}
