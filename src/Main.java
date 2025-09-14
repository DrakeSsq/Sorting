import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        start(10000);
    }

    private static void start(int i) {
        int[] array = getArray(i);
        bubbleSort(array);
        selectionSort(array);
        quickSortTimed(array, 0, array.length-1);
    }

    private static void quickSortTimed(int[] array, int i, int i1) {
        long start = System.currentTimeMillis();
        quickSort(array, i, i1);
        info(array, start, "Quick");
    }

    private static void bubbleSort(int[] array) {
        long start = System.currentTimeMillis();

        for (int limit = array.length-1; limit > 0; limit--) {
            for (int i = 0; i < limit - 1; i++) {
                if (array[i] > array[i+1]) {
                    var temp = array[i];
                    array[i] = array[i+1];
                    array[i+1] = temp;
                }

            }
        }

        info(array, start, "Bubble");
    }

    private static void selectionSort(int[] array) {
        long start = System.currentTimeMillis();

        for (int limit = 0; limit < array.length; limit++) {
            int minIndex = limit;
            for (int i = limit + 1; i < array.length; i++) {
                if (array[i] < array[minIndex]) {
                    minIndex = i;
                }
            }

            var temp = array[limit];
            array[limit] = temp;
            array[minIndex] = temp;
        }

        info(array, start, "Selection");
    }

    private static void quickSort(int[] array, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                int temp = array[j];
                array[j] = array[i];
                array[i] = temp;

            }
        }

        int temp = array[i+1];
        array[i+1] = array[high];
        array[high] = temp;

        int pivotIndex = i + 1;
        quickSort(array, low, pivotIndex - 1);
        quickSort(array, pivotIndex + 1, high);
    }

    private static int[] getArray(int i) {
        Random random = new Random();
        int[] array = new int[i];
        int c = 0;
        while (c<i-1) {
            array[c] = random.nextInt(10000);
            c++;
        }
        return array;
    }

    private static void info(int[] array, long start, String string) {
        System.out.println(Arrays.toString(Arrays.stream(array).toArray()));
        long end = System.currentTimeMillis();
        long result = end - start;
        System.out.println(string + " sort: " + result);
    }
}