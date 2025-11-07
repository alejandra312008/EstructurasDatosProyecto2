import java.util.*;

/**
 * Comparador de rendimiento para diferentes implementaciones de colecciones modernas
 * Mide: ArrayList vs LinkedList, HashSet vs TreeSet vs LinkedHashSet,
 * HashMap vs TreeMap vs LinkedHashMap
 */
public class ModernCollectionsPerformanceComparator {
    
    /**
     * Compara rendimiento de List: ArrayList vs LinkedList
     * Operaciones: inserción masiva
     */
    public void compareListPerformance() {
        System.out.println("=== COMPARACIÓN: LIST (ArrayList vs LinkedList) ===");
        System.out.println();
        
        int[] testSizes = {10000, 100000};
        
        for (int size : testSizes) {
            System.out.println("Probando con " + size + " elementos:");
            
            // Test inserción al final (add)
            System.out.println("  Operación: add() al final");
            long arrayListTime = testArrayListAdd(size);
            long linkedListTime = testLinkedListAdd(size);
            printComparison("ArrayList", "LinkedList", arrayListTime, linkedListTime);
            
            // Test inserción al inicio
            System.out.println("  Operación: add(0, element) al inicio");
            arrayListTime = testArrayListAddFirst(size);
            linkedListTime = testLinkedListAddFirst(size);
            printComparison("ArrayList", "LinkedList", arrayListTime, linkedListTime);
            
            // Test acceso aleatorio
            System.out.println("  Operación: get(index) acceso aleatorio");
            arrayListTime = testArrayListGet(size);
            linkedListTime = testLinkedListGet(size);
            printComparison("ArrayList", "LinkedList", arrayListTime, linkedListTime);
            
            System.out.println();
        }
    }
    
    /**
     * Compara rendimiento de Set: HashSet vs TreeSet vs LinkedHashSet
     * Operaciones: inserción y búsqueda de existencia
     */
    public void compareSetPerformance() {
        System.out.println("=== COMPARACIÓN: SET (HashSet vs TreeSet vs LinkedHashSet) ===");
        System.out.println();
        
        int[] testSizes = {10000, 100000};
        
        for (int size : testSizes) {
            System.out.println("Probando con " + size + " elementos:");
            
            // Test inserción
            System.out.println("  Operación: add() inserción");
            long hashSetTime = testHashSetAdd(size);
            long treeSetTime = testTreeSetAdd(size);
            long linkedHashSetTime = testLinkedHashSetAdd(size);
            printComparison3("HashSet", "TreeSet", "LinkedHashSet", 
                hashSetTime, treeSetTime, linkedHashSetTime);
            
            // Test búsqueda de existencia (contains)
            System.out.println("  Operación: contains() búsqueda de existencia");
            hashSetTime = testHashSetContains(size);
            treeSetTime = testTreeSetContains(size);
            linkedHashSetTime = testLinkedHashSetContains(size);
            printComparison3("HashSet", "TreeSet", "LinkedHashSet", 
                hashSetTime, treeSetTime, linkedHashSetTime);
            
            System.out.println();
        }
    }
    
    /**
     * Compara rendimiento de Map: HashMap vs TreeMap vs LinkedHashMap
     * Operaciones: inserción y lookup
     */
    public void compareMapPerformance() {
        System.out.println("=== COMPARACIÓN: MAP (HashMap vs TreeMap vs LinkedHashMap) ===");
        System.out.println();
        
        int[] testSizes = {10000, 100000};
        
        for (int size : testSizes) {
            System.out.println("Probando con " + size + " elementos:");
            
            // Test inserción (put)
            System.out.println("  Operación: put() inserción");
            long hashMapTime = testHashMapPut(size);
            long treeMapTime = testTreeMapPut(size);
            long linkedHashMapTime = testLinkedHashMapPut(size);
            printComparison3("HashMap", "TreeMap", "LinkedHashMap", 
                hashMapTime, treeMapTime, linkedHashMapTime);
            
            // Test lookup (get)
            System.out.println("  Operación: get() lookup");
            hashMapTime = testHashMapGet(size);
            treeMapTime = testTreeMapGet(size);
            linkedHashMapTime = testLinkedHashMapGet(size);
            printComparison3("HashMap", "TreeMap", "LinkedHashMap", 
                hashMapTime, treeMapTime, linkedHashMapTime);
            
            System.out.println();
        }
    }
    
    /**
     * Compara búsqueda: List vs Set
     */
    public void compareListVsSetSearch() {
        System.out.println("=== COMPARACIÓN: BÚSQUEDA List vs Set ===");
        System.out.println();
        
        int[] testSizes = {10000, 100000};
        
        for (int size : testSizes) {
            System.out.println("Probando con " + size + " elementos:");
            
            // Test búsqueda de existencia
            System.out.println("  Operación: contains() búsqueda de existencia");
            long listTime = testListContains(size);
            long setTime = testSetContains(size);
            printComparison("ArrayList", "HashSet", listTime, setTime);
            
            System.out.println();
        }
    }
    
    // Métodos de prueba para List
    private long testArrayListAdd(int size) {
        List<Integer> list = new ArrayList<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedListAdd(int size) {
        List<Integer> list = new LinkedList<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testArrayListAddFirst(int size) {
        List<Integer> list = new ArrayList<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.add(0, i); // Insertar al inicio
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedListAddFirst(int size) {
        List<Integer> list = new LinkedList<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.add(0, i); // Insertar al inicio
        }
        return System.nanoTime() - startTime;
    }
    
    private long testArrayListGet(int size) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.get(i % size); // Acceso aleatorio
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedListGet(int size) {
        List<Integer> list = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            list.get(i % size); // Acceso aleatorio
        }
        return System.nanoTime() - startTime;
    }
    
    private long testListContains(int size) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.contains(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    // Métodos de prueba para Set
    private long testHashSetAdd(int size) {
        Set<Integer> set = new HashSet<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testTreeSetAdd(int size) {
        Set<Integer> set = new TreeSet<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedHashSetAdd(int size) {
        Set<Integer> set = new LinkedHashSet<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testHashSetContains(int size) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            set.contains(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testTreeSetContains(int size) {
        Set<Integer> set = new TreeSet<>();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            set.contains(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedHashSetContains(int size) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            set.contains(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testSetContains(int size) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < size; i++) {
            set.add(i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            set.contains(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    // Métodos de prueba para Map
    private long testHashMapPut(int size) {
        Map<Integer, Integer> map = new HashMap<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            map.put(i, i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testTreeMapPut(int size) {
        Map<Integer, Integer> map = new TreeMap<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            map.put(i, i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedHashMapPut(int size) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        long startTime = System.nanoTime();
        for (int i = 0; i < size; i++) {
            map.put(i, i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testHashMapGet(int size) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < size; i++) {
            map.put(i, i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            map.get(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testTreeMapGet(int size) {
        Map<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < size; i++) {
            map.put(i, i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            map.get(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testLinkedHashMapGet(int size) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < size; i++) {
            map.put(i, i);
        }
        long startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            map.get(i % size);
        }
        return System.nanoTime() - startTime;
    }
    
    private void printComparison(String name1, String name2, long time1, long time2) {
        System.out.printf("    %-20s %8.2f ms%n", name1 + ":", time1 / 1_000_000.0);
        System.out.printf("    %-20s %8.2f ms%n", name2 + ":", time2 / 1_000_000.0);
        System.out.printf("    %-20s %8.2f ms (%.1f%% %s)%n", 
            "Diferencia:",
            Math.abs(time1 - time2) / 1_000_000.0,
            Math.abs(time1 - time2) * 100.0 / Math.max(time1, time2),
            time1 < time2 ? "más rápido " + name1 : "más rápido " + name2);
    }
    
    private void printComparison3(String name1, String name2, String name3, 
                                 long time1, long time2, long time3) {
        System.out.printf("    %-20s %8.2f ms%n", name1 + ":", time1 / 1_000_000.0);
        System.out.printf("    %-20s %8.2f ms%n", name2 + ":", time2 / 1_000_000.0);
        System.out.printf("    %-20s %8.2f ms%n", name3 + ":", time3 / 1_000_000.0);
        
        long minTime = Math.min(Math.min(time1, time2), time3);
        String fastest = time1 == minTime ? name1 : (time2 == minTime ? name2 : name3);
        System.out.printf("    %-20s %s%n", "Más rápido:", fastest);
    }
    
    /**
     * Imprime reporte completo de comparación
     */
    public void printReport() {
        System.out.println("=".repeat(80));
        System.out.println("REPORTE DE COMPARACIÓN: COLECCIONES MODERNAS");
        System.out.println("=".repeat(80));
        System.out.println();
        
        compareListPerformance();
        compareSetPerformance();
        compareMapPerformance();
        compareListVsSetSearch();
        
        System.out.println("=".repeat(80));
        System.out.println("ANÁLISIS DE COMPLEJIDAD TEÓRICA:");
        System.out.println("=".repeat(80));
        System.out.println();
        
        System.out.println("LIST:");
        System.out.println("  ArrayList:");
        System.out.println("    - add() al final: O(1) amortizado");
        System.out.println("    - add(0, element): O(n) - desplaza elementos");
        System.out.println("    - get(index): O(1) - acceso directo");
        System.out.println("  LinkedList:");
        System.out.println("    - add() al final: O(1)");
        System.out.println("    - add(0, element): O(1) - solo cambio de referencias");
        System.out.println("    - get(index): O(n) - debe recorrer");
        System.out.println();
        
        System.out.println("SET:");
        System.out.println("  HashSet:");
        System.out.println("    - add(): O(1) amortizado");
        System.out.println("    - contains(): O(1) amortizado");
        System.out.println("  TreeSet:");
        System.out.println("    - add(): O(log n)");
        System.out.println("    - contains(): O(log n)");
        System.out.println("  LinkedHashSet:");
        System.out.println("    - add(): O(1) amortizado");
        System.out.println("    - contains(): O(1) amortizado");
        System.out.println("    - Mantiene orden de inserción");
        System.out.println();
        
        System.out.println("MAP:");
        System.out.println("  HashMap:");
        System.out.println("    - put(): O(1) amortizado");
        System.out.println("    - get(): O(1) amortizado");
        System.out.println("  TreeMap:");
        System.out.println("    - put(): O(log n)");
        System.out.println("    - get(): O(log n)");
        System.out.println("    - Mantiene orden de claves");
        System.out.println("  LinkedHashMap:");
        System.out.println("    - put(): O(1) amortizado");
        System.out.println("    - get(): O(1) amortizado");
        System.out.println("    - Mantiene orden de inserción");
        System.out.println();
        
        System.out.println("=".repeat(80));
        System.out.println("CONCLUSIONES Y RECOMENDACIONES:");
        System.out.println("=".repeat(80));
        System.out.println();
        System.out.println("LIST:");
        System.out.println("  ✅ ArrayList: Para acceso aleatorio frecuente y lectura intensiva");
        System.out.println("  ✅ LinkedList: Para inserciones/eliminaciones frecuentes en extremos");
        System.out.println();
        System.out.println("SET:");
        System.out.println("  ✅ HashSet: Para búsqueda rápida sin necesidad de orden");
        System.out.println("  ✅ TreeSet: Cuando necesitas orden natural/ordenado");
        System.out.println("  ✅ LinkedHashSet: Para mantener orden de inserción");
        System.out.println();
        System.out.println("MAP:");
        System.out.println("  ✅ HashMap: Para acceso rápido por clave sin orden");
        System.out.println("  ✅ TreeMap: Cuando necesitas claves ordenadas");
        System.out.println("  ✅ LinkedHashMap: Para mantener orden de inserción (útil para LRU cache)");
        System.out.println();
        System.out.println("BÚSQUEDA:");
        System.out.println("  ⚠️  List.contains(): O(n) - EVITAR en colecciones grandes");
        System.out.println("  ✅ Set.contains(): O(1) - USAR cuando necesitas verificar existencia");
        System.out.println("  ✅ Map.get(): O(1) - USAR para búsqueda indexada por clave");
        System.out.println();
    }
}
