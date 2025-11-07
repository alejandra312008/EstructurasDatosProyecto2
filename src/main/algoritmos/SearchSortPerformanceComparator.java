package algoritmos;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.IntFunction;

/**
 * Comparador de rendimiento para algoritmos de búsqueda y ordenamiento
 * Mide tiempos de ejecución y genera reportes comparativos
 */
public class SearchSortPerformanceComparator {
    
    private static final Random random = new Random();
    
    /**
     * Resultado de una medición de rendimiento
     */
    public static class PerformanceResult {
        public final String algorithmName;
        public final long timeNanos;
        public final long timeMillis;
        public final int dataSize;
        public final boolean success;
        
        public PerformanceResult(String algorithmName, long timeNanos, int dataSize, boolean success) {
            this.algorithmName = algorithmName;
            this.timeNanos = timeNanos;
            this.timeMillis = timeNanos / 1_000_000;
            this.dataSize = dataSize;
            this.success = success;
        }
        
        @Override
        public String toString() {
            return String.format("%-20s | Tamaño: %8d | Tiempo: %10.3f ms | %s",
                algorithmName, dataSize, timeMillis / 1000.0, success ? "✓" : "✗");
        }
    }
    
    /**
     * Mide el tiempo de ejecución de un algoritmo de ordenamiento
     * 
     * @param algorithm Función que ordena el arreglo
     * @param algorithmName Nombre del algoritmo
     * @param data Arreglo de datos (se copia antes de ordenar)
     * @return Resultado de la medición
     */
    public static PerformanceResult measureSort(
            Consumer<int[]> algorithm, 
            String algorithmName, 
            int[] data) {
        int[] dataCopy = Arrays.copyOf(data, data.length);
        
        long startTime = System.nanoTime();
        algorithm.accept(dataCopy);
        long endTime = System.nanoTime();
        
        boolean success = isSorted(dataCopy);
        long duration = endTime - startTime;
        
        return new PerformanceResult(algorithmName, duration, data.length, success);
    }
    
    /**
     * Mide el tiempo de ejecución de un algoritmo de búsqueda
     * 
     * @param searchFunction Función de búsqueda que retorna un índice
     * @param algorithmName Nombre del algoritmo
     * @param data Arreglo donde buscar
     * @param target Elemento a buscar
     * @return Resultado de la medición
     */
    public static PerformanceResult measureSearch(
            IntFunction<Integer> searchFunction,
            String algorithmName,
            int[] data,
            int target) {
        long startTime = System.nanoTime();
        Integer result = searchFunction.apply(target);
        long endTime = System.nanoTime();
        
        boolean success = result != null && result >= 0;
        long duration = endTime - startTime;
        
        return new PerformanceResult(algorithmName, duration, data.length, success);
    }
    
    /**
     * Verifica si un arreglo está ordenado
     */
    private static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Genera un arreglo aleatorio
     */
    public static int[] generateRandomArray(int size, int maxValue) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(maxValue);
        }
        return arr;
    }
    
    /**
     * Genera un arreglo ordenado
     */
    public static int[] generateSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = i;
        }
        return arr;
    }
    
    /**
     * Genera un arreglo ordenado en reversa
     */
    public static int[] generateReverseSortedArray(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }
        return arr;
    }
    
    /**
     * Genera una matriz aleatoria
     */
    public static int[][] generateRandomMatrix(int rows, int cols, int maxValue) {
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(maxValue);
            }
        }
        return matrix;
    }
    
    /**
     * Genera una matriz ordenada (filas y columnas ordenadas)
     */
    public static int[][] generateSortedMatrix(int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        int value = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = value++;
            }
        }
        return matrix;
    }
    
    /**
     * Compara todos los algoritmos de ordenamiento
     */
    public static void compareSortAlgorithms(int[] data) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("COMPARACIÓN DE ALGORITMOS DE ORDENAMIENTO");
        System.out.println("=".repeat(80));
        System.out.printf("%-20s | %-10s | %-15s | %s\n", "Algoritmo", "Tamaño", "Tiempo (ms)", "Estado");
        System.out.println("-".repeat(80));
        
        PerformanceResult[] results = {
            measureSort(SortAlgorithms::bubbleSort, "Bubble Sort", data),
            measureSort(SortAlgorithms::insertionSort, "Insertion Sort", data),
            measureSort(SortAlgorithms::selectionSort, "Selection Sort", data),
            measureSort(SortAlgorithms::mergeSort, "Merge Sort", data),
            measureSort(SortAlgorithms::quickSort, "Quick Sort", data),
            measureSort(SortAlgorithms::nativeSort, "Arrays.sort()", data)
        };
        
        for (PerformanceResult result : results) {
            System.out.println(result);
        }
        
        // Encontrar el más rápido
        PerformanceResult fastest = Arrays.stream(results)
            .filter(r -> r.success)
            .min((a, b) -> Long.compare(a.timeNanos, b.timeNanos))
            .orElse(null);
        
        if (fastest != null) {
            System.out.println("\n✓ Más rápido: " + fastest.algorithmName + 
                             " con " + String.format("%.3f", fastest.timeMillis / 1000.0) + " ms");
        }
    }
    
    /**
     * Compara algoritmos de búsqueda
     */
    public static void compareSearchAlgorithms(int[] sortedData, int target) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("COMPARACIÓN DE ALGORITMOS DE BÚSQUEDA");
        System.out.println("=".repeat(80));
        System.out.printf("%-20s | %-10s | %-15s | %s\n", "Algoritmo", "Tamaño", "Tiempo (ms)", "Estado");
        System.out.println("-".repeat(80));
        
        PerformanceResult[] results = {
            measureSearch(
                targetValue -> SearchAlgorithms.linearSearch(sortedData, targetValue),
                "Linear Search",
                sortedData,
                target
            ),
            measureSearch(
                targetValue -> SearchAlgorithms.binarySearch(sortedData, targetValue),
                "Binary Search",
                sortedData,
                target
            ),
            measureSearch(
                targetValue -> SearchAlgorithms.binarySearchRecursive(sortedData, targetValue),
                "Binary Search (Rec)",
                sortedData,
                target
            ),
            measureSearch(
                targetValue -> Arrays.binarySearch(sortedData, targetValue) >= 0 ? 
                    Arrays.binarySearch(sortedData, targetValue) : -1,
                "Arrays.binarySearch()",
                sortedData,
                target
            )
        };
        
        for (PerformanceResult result : results) {
            System.out.println(result);
        }
        
        // Encontrar el más rápido
        PerformanceResult fastest = Arrays.stream(results)
            .filter(r -> r.success)
            .min((a, b) -> Long.compare(a.timeNanos, b.timeNanos))
            .orElse(null);
        
        if (fastest != null) {
            System.out.println("\n✓ Más rápido: " + fastest.algorithmName + 
                             " con " + String.format("%.6f", fastest.timeNanos / 1_000_000.0) + " ms");
        }
    }
    
    /**
     * Compara ordenamiento de matrices
     */
    public static void compareMatrixSorting(int[][] matrix, String method) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("COMPARACIÓN DE ORDENAMIENTO EN MATRICES (" + method + ")");
        System.out.println("=".repeat(80));
        System.out.println("Tamaño de matriz: " + matrix.length + " x " + 
                          (matrix.length > 0 ? matrix[0].length : 0));
        
        int[][] matrixCopy1 = copyMatrix(matrix);
        int[][] matrixCopy2 = copyMatrix(matrix);
        int[][] matrixCopy3 = copyMatrix(matrix);
        int[][] matrixCopy4 = copyMatrix(matrix);
        int[][] matrixCopy5 = copyMatrix(matrix);
        
        long start, end;
        
        // Bubble Sort
        start = System.nanoTime();
        if (method.equals("filas")) {
            SortAlgorithms.sortMatrixRows(matrixCopy1, "bubble");
        } else {
            SortAlgorithms.sortMatrixColumns(matrixCopy1, "bubble");
        }
        end = System.nanoTime();
        System.out.printf("Bubble Sort:     %.3f ms\n", (end - start) / 1_000_000.0);
        
        // Insertion Sort
        start = System.nanoTime();
        if (method.equals("filas")) {
            SortAlgorithms.sortMatrixRows(matrixCopy2, "insertion");
        } else {
            SortAlgorithms.sortMatrixColumns(matrixCopy2, "insertion");
        }
        end = System.nanoTime();
        System.out.printf("Insertion Sort:  %.3f ms\n", (end - start) / 1_000_000.0);
        
        // Merge Sort
        start = System.nanoTime();
        if (method.equals("filas")) {
            SortAlgorithms.sortMatrixRows(matrixCopy3, "merge");
        } else {
            SortAlgorithms.sortMatrixColumns(matrixCopy3, "merge");
        }
        end = System.nanoTime();
        System.out.printf("Merge Sort:      %.3f ms\n", (end - start) / 1_000_000.0);
        
        // Quick Sort
        start = System.nanoTime();
        if (method.equals("filas")) {
            SortAlgorithms.sortMatrixRows(matrixCopy4, "quick");
        } else {
            SortAlgorithms.sortMatrixColumns(matrixCopy4, "quick");
        }
        end = System.nanoTime();
        System.out.printf("Quick Sort:      %.3f ms\n", (end - start) / 1_000_000.0);
        
        // Native (Arrays.sort)
        start = System.nanoTime();
        if (method.equals("filas")) {
            SortAlgorithms.sortMatrixRows(matrixCopy5, "native");
        } else {
            SortAlgorithms.sortMatrixColumns(matrixCopy5, "native");
        }
        end = System.nanoTime();
        System.out.printf("Arrays.sort():   %.3f ms\n", (end - start) / 1_000_000.0);
    }
    
    /**
     * Copia una matriz
     */
    private static int[][] copyMatrix(int[][] matrix) {
        int[][] copy = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy[i] = Arrays.copyOf(matrix[i], matrix[i].length);
        }
        return copy;
    }
}

