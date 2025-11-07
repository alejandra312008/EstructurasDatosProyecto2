package algoritmos;

import java.util.Arrays;
import java.util.Random;

/**
 * Algoritmos de ordenamiento para arreglos
 * Implementa: Burbuja, Inserción, Selección, Merge Sort, Quick Sort
 */
public class SortAlgorithms {
    
    /**
     * Bubble Sort (Ordenamiento Burbuja)
     * Complejidad: O(n²) en tiempo, O(1) en espacio
     * 
     * @param arr Arreglo a ordenar
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambiar
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // Optimización: si no hubo intercambios, el arreglo ya está ordenado
            if (!swapped) {
                break;
            }
        }
    }
    
    /**
     * Insertion Sort (Ordenamiento por Inserción)
     * Complejidad: O(n²) en el peor caso, O(n) en el mejor caso (ya ordenado)
     * Espacio: O(1)
     * 
     * @param arr Arreglo a ordenar
     */
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            // Mover elementos mayores que key una posición adelante
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    
    /**
     * Selection Sort (Ordenamiento por Selección)
     * Complejidad: O(n²) siempre
     * Espacio: O(1)
     * 
     * @param arr Arreglo a ordenar
     */
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Intercambiar
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }
    
    /**
     * Merge Sort (Ordenamiento por Mezcla)
     * Complejidad: O(n log n) siempre
     * Espacio: O(n)
     * 
     * @param arr Arreglo a ordenar
     */
    public static void mergeSort(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        mergeSortHelper(arr, 0, arr.length - 1);
    }
    
    private static void mergeSortHelper(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            mergeSortHelper(arr, left, mid);
            mergeSortHelper(arr, mid + 1, right);
            
            merge(arr, left, mid, right);
        }
    }
    
    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];
        
        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);
        
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }
        
        while (i < n1) {
            arr[k++] = leftArr[i++];
        }
        
        while (j < n2) {
            arr[k++] = rightArr[j++];
        }
    }
    
    /**
     * Quick Sort (Ordenamiento Rápido)
     * Complejidad: O(n log n) en promedio, O(n²) en el peor caso
     * Espacio: O(log n) debido a la recursión
     * 
     * @param arr Arreglo a ordenar
     */
    public static void quickSort(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        quickSortHelper(arr, 0, arr.length - 1);
    }
    
    private static void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }
    
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // Intercambiar
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // Intercambiar pivot
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
    
    /**
     * Ordenamiento de matriz 2D por filas
     * Ordena cada fila de la matriz usando el algoritmo especificado
     * 
     * @param matrix Matriz a ordenar
     * @param sortMethod Método de ordenamiento a usar
     */
    public static void sortMatrixRows(int[][] matrix, String sortMethod) {
        for (int[] row : matrix) {
            int[] rowCopy = Arrays.copyOf(row, row.length);
            switch (sortMethod.toLowerCase()) {
                case "bubble":
                    bubbleSort(rowCopy);
                    break;
                case "insertion":
                    insertionSort(rowCopy);
                    break;
                case "selection":
                    selectionSort(rowCopy);
                    break;
                case "merge":
                    mergeSort(rowCopy);
                    break;
                case "quick":
                    quickSort(rowCopy);
                    break;
                default:
                    Arrays.sort(rowCopy); // Usar método nativo como fallback
            }
            System.arraycopy(rowCopy, 0, row, 0, row.length);
        }
    }
    
    /**
     * Ordenamiento de matriz 2D por columnas
     * Ordena cada columna de la matriz
     * 
     * @param matrix Matriz a ordenar
     * @param sortMethod Método de ordenamiento a usar
     */
    public static void sortMatrixColumns(int[][] matrix, String sortMethod) {
        if (matrix.length == 0) return;
        
        int cols = matrix[0].length;
        for (int col = 0; col < cols; col++) {
            int[] column = new int[matrix.length];
            for (int row = 0; row < matrix.length; row++) {
                column[row] = matrix[row][col];
            }
            
            switch (sortMethod.toLowerCase()) {
                case "bubble":
                    bubbleSort(column);
                    break;
                case "insertion":
                    insertionSort(column);
                    break;
                case "selection":
                    selectionSort(column);
                    break;
                case "merge":
                    mergeSort(column);
                    break;
                case "quick":
                    quickSort(column);
                    break;
                default:
                    Arrays.sort(column);
            }
            
            for (int row = 0; row < matrix.length; row++) {
                matrix[row][col] = column[row];
            }
        }
    }
    
    /**
     * Usa el método nativo Arrays.sort() de Java
     * Complejidad: O(n log n) - usa TimSort (variante de merge sort)
     * 
     * @param arr Arreglo a ordenar
     */
    public static void nativeSort(int[] arr) {
        Arrays.sort(arr);
    }
}

