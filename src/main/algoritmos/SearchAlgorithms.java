package algoritmos;

import java.util.Arrays;

/**
 * Algoritmos de búsqueda para arreglos
 * Implementa búsqueda lineal y búsqueda binaria
 */
public class SearchAlgorithms {
    
    /**
     * Búsqueda Lineal (Linear Search)
     * Complejidad: O(n) en el peor caso
     * 
     * @param arr Arreglo donde buscar
     * @param target Elemento a buscar
     * @return Índice del elemento si se encuentra, -1 si no existe
     */
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Búsqueda Binaria (Binary Search)
     * Complejidad: O(log n)
     * Requisito: El arreglo debe estar ordenado
     * 
     * @param arr Arreglo ordenado donde buscar
     * @param target Elemento a buscar
     * @return Índice del elemento si se encuentra, -1 si no existe
     */
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
    }
    
    /**
     * Búsqueda Binaria Recursiva
     * Complejidad: O(log n)
     */
    public static int binarySearchRecursive(int[] arr, int target) {
        return binarySearchRecursiveHelper(arr, target, 0, arr.length - 1);
    }
    
    private static int binarySearchRecursiveHelper(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        
        int mid = left + (right - left) / 2;
        
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] < target) {
            return binarySearchRecursiveHelper(arr, target, mid + 1, right);
        } else {
            return binarySearchRecursiveHelper(arr, target, left, mid - 1);
        }
    }
    
    /**
     * Búsqueda en matriz 2D (búsqueda lineal)
     * Complejidad: O(n * m) donde n es filas y m es columnas
     * 
     * @param matrix Matriz 2D
     * @param target Elemento a buscar
     * @return Coordenadas [fila, columna] si se encuentra, null si no existe
     */
    public static int[] searchInMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
    
    /**
     * Búsqueda en matriz 2D ordenada (búsqueda binaria optimizada)
     * Complejidad: O(n + m) donde n es filas y m es columnas
     * Requisito: Cada fila y columna debe estar ordenada
     * 
     * @param matrix Matriz 2D ordenada
     * @param target Elemento a buscar
     * @return Coordenadas [fila, columna] si se encuentra, null si no existe
     */
    public static int[] searchInSortedMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return null;
        }
        
        int row = 0;
        int col = matrix[0].length - 1;
        
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return new int[]{row, col};
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        
        return null;
    }
}

