package logica;

import algoritmos.SearchAlgorithms;
import algoritmos.SortAlgorithms;
import algoritmos.SearchSortPerformanceComparator;

/**
 * Clase principal para comparar el rendimiento de algoritmos de búsqueda y ordenamiento
 * 
 * Esta clase demuestra:
 * 1. Comparación de algoritmos de ordenamiento (Bubble, Insertion, Selection, Merge, Quick)
 * 2. Comparación de algoritmos de búsqueda (Linear, Binary)
 * 3. Comparación de rendimiento en arreglos de diferentes tamaños
 * 4. Comparación de rendimiento en matrices
 * 5. Comparación con métodos nativos de Java (Arrays.sort, Arrays.binarySearch)
 */
public class SearchSortPerformanceMain {
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║   COMPARACIÓN DE RENDIMIENTO: BÚSQUEDA Y ORDENAMIENTO           ║");
        System.out.println("║   Algoritmos para Arreglos y Matrices                           ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
        
        // ==================== PARTE 1: ORDENAMIENTO DE ARREGLOS ====================
        System.out.println("\n" + "█".repeat(80));
        System.out.println("PARTE 1: COMPARACIÓN DE ALGORITMOS DE ORDENAMIENTO");
        System.out.println("█".repeat(80));
        
        // Test 1: Arreglo pequeño (100 elementos)
        System.out.println("\n--- Test 1: Arreglo pequeño (100 elementos) ---");
        int[] smallArray = SearchSortPerformanceComparator.generateRandomArray(100, 1000);
        SearchSortPerformanceComparator.compareSortAlgorithms(smallArray);
        
        // Test 2: Arreglo mediano (1,000 elementos)
        System.out.println("\n--- Test 2: Arreglo mediano (1,000 elementos) ---");
        int[] mediumArray = SearchSortPerformanceComparator.generateRandomArray(1000, 10000);
        SearchSortPerformanceComparator.compareSortAlgorithms(mediumArray);
        
        // Test 3: Arreglo grande (10,000 elementos)
        System.out.println("\n--- Test 3: Arreglo grande (10,000 elementos) ---");
        int[] largeArray = SearchSortPerformanceComparator.generateRandomArray(10000, 100000);
        SearchSortPerformanceComparator.compareSortAlgorithms(largeArray);
        
        // Test 4: Arreglo ya ordenado (mejor caso para algunos algoritmos)
        System.out.println("\n--- Test 4: Arreglo ya ordenado (5,000 elementos) ---");
        int[] sortedArray = SearchSortPerformanceComparator.generateSortedArray(5000);
        SearchSortPerformanceComparator.compareSortAlgorithms(sortedArray);
        
        // Test 5: Arreglo ordenado en reversa (peor caso)
        System.out.println("\n--- Test 5: Arreglo ordenado en reversa (5,000 elementos) ---");
        int[] reverseArray = SearchSortPerformanceComparator.generateReverseSortedArray(5000);
        SearchSortPerformanceComparator.compareSortAlgorithms(reverseArray);
        
        // ==================== PARTE 2: BÚSQUEDA EN ARREGLOS ====================
        System.out.println("\n\n" + "█".repeat(80));
        System.out.println("PARTE 2: COMPARACIÓN DE ALGORITMOS DE BÚSQUEDA");
        System.out.println("█".repeat(80));
        
        // Preparar arreglo ordenado para búsqueda
        int[] searchArray = SearchSortPerformanceComparator.generateSortedArray(10000);
        int target = searchArray[5000]; // Buscar elemento en el medio
        
        System.out.println("\n--- Búsqueda en arreglo ordenado (10,000 elementos) ---");
        System.out.println("Buscando elemento: " + target);
        SearchSortPerformanceComparator.compareSearchAlgorithms(searchArray, target);
        
        // Búsqueda de elemento al inicio
        System.out.println("\n--- Búsqueda de elemento al inicio ---");
        int targetStart = searchArray[10];
        SearchSortPerformanceComparator.compareSearchAlgorithms(searchArray, targetStart);
        
        // Búsqueda de elemento al final
        System.out.println("\n--- Búsqueda de elemento al final ---");
        int targetEnd = searchArray[searchArray.length - 10];
        SearchSortPerformanceComparator.compareSearchAlgorithms(searchArray, targetEnd);
        
        // ==================== PARTE 3: BÚSQUEDA EN MATRICES ====================
        System.out.println("\n\n" + "█".repeat(80));
        System.out.println("PARTE 3: BÚSQUEDA EN MATRICES");
        System.out.println("█".repeat(80));
        
        // Matriz pequeña
        System.out.println("\n--- Búsqueda en matriz pequeña (10x10) ---");
        int[][] smallMatrix = SearchSortPerformanceComparator.generateRandomMatrix(10, 10, 100);
        int targetMatrix = smallMatrix[5][5];
        long start = System.nanoTime();
        int[] result1 = SearchAlgorithms.searchInMatrix(smallMatrix, targetMatrix);
        long end = System.nanoTime();
        System.out.println("Búsqueda lineal en matriz: " + (end - start) / 1_000_000.0 + " ms");
        System.out.println("Resultado: " + (result1 != null ? 
            "Encontrado en [" + result1[0] + ", " + result1[1] + "]" : "No encontrado"));
        
        // Matriz ordenada
        System.out.println("\n--- Búsqueda en matriz ordenada (20x20) ---");
        int[][] sortedMatrix = SearchSortPerformanceComparator.generateSortedMatrix(20, 20);
        int targetSorted = sortedMatrix[10][10];
        start = System.nanoTime();
        int[] result2 = SearchAlgorithms.searchInSortedMatrix(sortedMatrix, targetSorted);
        end = System.nanoTime();
        System.out.println("Búsqueda optimizada en matriz ordenada: " + 
                         (end - start) / 1_000_000.0 + " ms");
        System.out.println("Resultado: " + (result2 != null ? 
            "Encontrado en [" + result2[0] + ", " + result2[1] + "]" : "No encontrado"));
        
        // ==================== PARTE 4: ORDENAMIENTO DE MATRICES ====================
        System.out.println("\n\n" + "█".repeat(80));
        System.out.println("PARTE 4: ORDENAMIENTO DE MATRICES");
        System.out.println("█".repeat(80));
        
        // Ordenamiento por filas
        System.out.println("\n--- Ordenamiento por FILAS (matriz 50x50) ---");
        int[][] matrixRows = SearchSortPerformanceComparator.generateRandomMatrix(50, 50, 1000);
        SearchSortPerformanceComparator.compareMatrixSorting(matrixRows, "filas");
        
        // Ordenamiento por columnas
        System.out.println("\n--- Ordenamiento por COLUMNAS (matriz 50x50) ---");
        int[][] matrixCols = SearchSortPerformanceComparator.generateRandomMatrix(50, 50, 1000);
        SearchSortPerformanceComparator.compareMatrixSorting(matrixCols, "columnas");
        
        // ==================== RESUMEN Y CONCLUSIONES ====================
        System.out.println("\n\n" + "═".repeat(80));
        System.out.println("RESUMEN Y CONCLUSIONES");
        System.out.println("═".repeat(80));
        System.out.println("\n1. ALGORITMOS DE ORDENAMIENTO:");
        System.out.println("   - Bubble Sort: O(n²) - Lento, solo para arreglos pequeños");
        System.out.println("   - Insertion Sort: O(n²) - Mejor para arreglos casi ordenados");
        System.out.println("   - Selection Sort: O(n²) - Siempre O(n²), no recomendado");
        System.out.println("   - Merge Sort: O(n log n) - Consistente, usa espacio extra");
        System.out.println("   - Quick Sort: O(n log n) promedio - Muy rápido en la práctica");
        System.out.println("   - Arrays.sort(): O(n log n) - Optimizado (TimSort), RECOMENDADO");
        
        System.out.println("\n2. ALGORITMOS DE BÚSQUEDA:");
        System.out.println("   - Linear Search: O(n) - Para arreglos no ordenados");
        System.out.println("   - Binary Search: O(log n) - Requiere arreglo ordenado");
        System.out.println("   - Arrays.binarySearch(): O(log n) - Optimizado, RECOMENDADO");
        
        System.out.println("\n3. RECOMENDACIONES:");
        System.out.println("   ✓ Usar Arrays.sort() y Arrays.binarySearch() para producción");
        System.out.println("   ✓ Merge Sort y Quick Sort son buenos para aprendizaje");
        System.out.println("   ✓ Binary Search es mucho más rápido que Linear Search");
        System.out.println("   ✓ Para matrices, aplicar algoritmos por filas/columnas");
        
        System.out.println("\n" + "═".repeat(80));
        System.out.println("¡Comparación completada exitosamente!");
        System.out.println("═".repeat(80));
    }
}

