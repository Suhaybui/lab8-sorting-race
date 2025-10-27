import java.util.Random;

public class SortingTester {

    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000, 25000, 50000};

        System.out.println("--- Sorting Race Results ---");

        for (int n : sizes) {
            System.out.println("\nArray Size: " + n);

            int[] avg = generateRandomArray(n);
            int[] best = generateSortedArray(n);
            int[] worst = generateReverseSortedArray(n);

            runAndTimeAllSorts("Average Case", avg);
            runAndTimeAllSorts("Best Case", best);
            runAndTimeAllSorts("Worst Case", worst);
        }
    }

    public static void runAndTimeAllSorts(String caseType, int[] originalArray) {
        System.out.println(caseType);

        int[] arr1 = originalArray.clone();
        long start = System.nanoTime();
        SortingAlgorithms.selectionSort(arr1);
        long end = System.nanoTime();
        System.out.println("Selection Sort: " + (end - start) + " ns");

        int[] arr2 = originalArray.clone();
        start = System.nanoTime();
        SortingAlgorithms.insertionSort(arr2);
        end = System.nanoTime();
        System.out.println("Insertion Sort: " + (end - start) + " ns");

        int[] arr3 = originalArray.clone();
        start = System.nanoTime();
        SortingAlgorithms.mergeSort(arr3);
        end = System.nanoTime();
        System.out.println("Merge Sort: " + (end - start) + " ns");
    }

    public static int[] generateRandomArray(int size) {
        Random rand = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(100000);
        }
        return arr;
    }

    public static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }

    public static int[] generateReverseSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = size - 1; i >= 0; i--) {
            arr[size - 1 - i] = i;
        }
        return arr;
    }
}
