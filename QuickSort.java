import java.io.*;
import java.util.*;

public class QuickSort {

    // QuickSort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Partición
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        try {
            // Leer archivo input.txt
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            List<Integer> list = new ArrayList<>();

            while (sc.hasNextInt()) {
                list.add(sc.nextInt());
            }
            sc.close();

            int[] arr = list.stream().mapToInt(i -> i).toArray();

            // Ordenar
            quickSort(arr, 0, arr.length - 1);

            // Guardar en output.txt
            PrintWriter writer = new PrintWriter("output.txt");
            for (int n : arr) {
                writer.print(n + " ");
            }
            writer.close();

            System.out.println("Ordenamiento completado. Revisa output.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}