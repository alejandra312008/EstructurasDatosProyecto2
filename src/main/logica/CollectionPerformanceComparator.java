import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Comparador de rendimiento entre diferentes implementaciones de colecciones
 * Mide: inserción masiva, búsqueda, y acceso para n=10^4 y n=10^5
 */
public class CollectionPerformanceComparator {
    
    /**
     * Compara ArrayList vs LinkedList en inserción masiva
     */
    public void compareListInsertion() {
        System.out.println("=== COMPARACIÓN: LIST INSERTION ===");
        System.out.println("ArrayList vs LinkedList");
        System.out.println();
        
        int[] sizes = {10000, 100000};
        
        for (int size : sizes) {
            System.out.println("Probando con " + size + " elementos:");
            
            // ArrayList: inserción al final
            long startTime = System.nanoTime();
            List<Integer> arrayList = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                arrayList.add(i);
            }
            long arrayListTime = System.nanoTime() - startTime;
            
            // LinkedList: inserción al final
            startTime = System.nanoTime();
            List<Integer> linkedList = new LinkedList<>();
            for (int i = 0; i < size; i++) {
                linkedList.add(i);
            }
            long linkedListTime = System.nanoTime() - startTime;
            
            printComparison("ArrayList", "LinkedList", arrayListTime, linkedListTime);
            
            // Inserción al inicio
            System.out.println("  Operación: Inserción al inicio (addFirst):");
            startTime = System.nanoTime();
            List<Integer> arrayList2 = new ArrayList<>();
            for (int i = 0; i < Math.min(size, 1000); i++) { // Reducido por rendimiento
                arrayList2.add(0, i);
            }
            long arrayListInsertFirst = System.nanoTime() - startTime;
            
            startTime = System.nanoTime();
            LinkedList<Integer> linkedList2 = new LinkedList<>();
            for (int i = 0; i < Math.min(size, 1000); i++) {
                linkedList2.addFirst(i);
            }
            long linkedListInsertFirst = System.nanoTime() - startTime;
            
            printComparison("ArrayList", "LinkedList", arrayListInsertFirst, linkedListInsertFirst);
            System.out.println();
        }
    }
    
    /**
     * Compara búsqueda en List vs Set
     */
    public void compareListVsSetSearch() {
        System.out.println("=== COMPARACIÓN: BÚSQUEDA DE EXISTENCIA ===");
        System.out.println("ArrayList vs HashSet vs TreeSet");
        System.out.println();
        
        int[] sizes = {10000, 100000};
        int searchCount = 1000; // Búsquedas a realizar
        
        for (int size : sizes) {
            System.out.println("Probando con " + size + " elementos, " + searchCount + " búsquedas:");
            
            // Preparar datos
            List<Integer> list = IntStream.range(0, size).boxed().collect(Collectors.toList());
            Set<Integer> hashSet = new HashSet<>(list);
            Set<Integer> treeSet = new TreeSet<>(list);
            
            // Generar elementos a buscar (mitad existen, mitad no)
            List<Integer> searchItems = new ArrayList<>();
            Random random = new Random(42);
            for (int i = 0; i < searchCount; i++) {
                if (i % 2 == 0) {
                    searchItems.add(random.nextInt(size)); // Existe
                } else {
                    searchItems.add(size + random.nextInt(1000)); // No existe
                }
            }
            
            // Búsqueda en ArrayList (O(n))
            long startTime = System.nanoTime();
            int foundInList = 0;
            for (Integer item : searchItems) {
                if (list.contains(item)) {
                    foundInList++;
                }
            }
            long listTime = System.nanoTime() - startTime;
            
            // Búsqueda en HashSet (O(1) amortizado)
            startTime = System.nanoTime();
            int foundInHashSet = 0;
            for (Integer item : searchItems) {
                if (hashSet.contains(item)) {
                    foundInHashSet++;
                }
            }
            long hashSetTime = System.nanoTime() - startTime;
            
            // Búsqueda en TreeSet (O(log n))
            startTime = System.nanoTime();
            int foundInTreeSet = 0;
            for (Integer item : searchItems) {
                if (treeSet.contains(item)) {
                    foundInTreeSet++;
                }
            }
            long treeSetTime = System.nanoTime() - startTime;
            
            System.out.printf("    %-15s %8.2f ms (encontrados: %d)%n", 
                "ArrayList:", listTime / 1_000_000.0, foundInList);
            System.out.printf("    %-15s %8.2f ms (encontrados: %d)%n", 
                "HashSet:", hashSetTime / 1_000_000.0, foundInHashSet);
            System.out.printf("    %-15s %8.2f ms (encontrados: %d)%n", 
                "TreeSet:", treeSetTime / 1_000_000.0, foundInTreeSet);
            
            System.out.printf("    %-15s ArrayList es %.1fx más lento que HashSet%n",
                "Resultado:", (double) listTime / hashSetTime);
            System.out.println();
        }
    }
    
    /**
     * Compara HashMap vs TreeMap en inserción y búsqueda
     */
    public void compareMapOperations() {
        System.out.println("=== COMPARACIÓN: MAP OPERATIONS ===");
        System.out.println("HashMap vs TreeMap vs LinkedHashMap");
        System.out.println();
        
        int[] sizes = {10000, 100000};
        
        for (int size : sizes) {
            System.out.println("Probando con " + size + " elementos:");
            
            // Inserción en HashMap
            long startTime = System.nanoTime();
            Map<Integer, String> hashMap = new HashMap<>();
            for (int i = 0; i < size; i++) {
                hashMap.put(i, "Value" + i);
            }
            long hashMapInsertTime = System.nanoTime() - startTime;
            
            // Inserción en TreeMap
            startTime = System.nanoTime();
            Map<Integer, String> treeMap = new TreeMap<>();
            for (int i = 0; i < size; i++) {
                treeMap.put(i, "Value" + i);
            }
            long treeMapInsertTime = System.nanoTime() - startTime;
            
            // Inserción en LinkedHashMap
            startTime = System.nanoTime();
            Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
            for (int i = 0; i < size; i++) {
                linkedHashMap.put(i, "Value" + i);
            }
            long linkedHashMapInsertTime = System.nanoTime() - startTime;
            
            System.out.println("  Operación: Inserción masiva");
            System.out.printf("    %-15s %8.2f ms%n", "HashMap:", hashMapInsertTime / 1_000_000.0);
            System.out.printf("    %-15s %8.2f ms%n", "TreeMap:", treeMapInsertTime / 1_000_000.0);
            System.out.printf("    %-15s %8.2f ms%n", "LinkedHashMap:", linkedHashMapInsertTime / 1_000_000.0);
            
            // Lookup (búsqueda)
            int lookupCount = Math.min(size, 10000);
            List<Integer> keys = new ArrayList<>();
            Random random = new Random(42);
            for (int i = 0; i < lookupCount; i++) {
                keys.add(random.nextInt(size));
            }
            
            startTime = System.nanoTime();
            for (Integer key : keys) {
                hashMap.get(key);
            }
            long hashMapLookupTime = System.nanoTime() - startTime;
            
            startTime = System.nanoTime();
            for (Integer key : keys) {
                treeMap.get(key);
            }
            long treeMapLookupTime = System.nanoTime() - startTime;
            
            startTime = System.nanoTime();
            for (Integer key : keys) {
                linkedHashMap.get(key);
            }
            long linkedHashMapLookupTime = System.nanoTime() - startTime;
            
            System.out.println("  Operación: Lookup (" + lookupCount + " búsquedas)");
            System.out.printf("    %-15s %8.2f ms%n", "HashMap:", hashMapLookupTime / 1_000_000.0);
            System.out.printf("    %-15s %8.2f ms%n", "TreeMap:", treeMapLookupTime / 1_000_000.0);
            System.out.printf("    %-15s %8.2f ms%n", "LinkedHashMap:", linkedHashMapLookupTime / 1_000_000.0);
            System.out.println();
        }
    }
    
    /**
     * Imprime la comparación de tiempos
     */
    private void printComparison(String name1, String name2, long time1, long time2) {
        System.out.printf("    %-15s %8.2f ms%n", name1 + ":", time1 / 1_000_000.0);
        System.out.printf("    %-15s %8.2f ms%n", name2 + ":", time2 / 1_000_000.0);
        System.out.printf("    %-15s %8.2f ms (%.1fx %s)%n",
            "Diferencia:",
            Math.abs(time1 - time2) / 1_000_000.0,
            (double) Math.max(time1, time2) / Math.min(time1, time2),
            time1 < time2 ? "más rápido " + name1 : "más rápido " + name2);
    }
    
    /**
     * Imprime reporte completo con conclusiones
     */
    public void printReport() {
        System.out.println("=".repeat(70));
        System.out.println("REPORTE DE COMPARACIÓN: COLECCIONES MODERNAS");
        System.out.println("=".repeat(70));
        System.out.println();
        
        compareListInsertion();
        compareListVsSetSearch();
        compareMapOperations();
        
        System.out.println("=".repeat(70));
        System.out.println("CONCLUSIONES TÉCNICAS:");
        System.out.println("=".repeat(70));
        System.out.println();
        System.out.println("1. LISTAS:");
        System.out.println("   - ArrayList: ✅ Mejor para acceso aleatorio y inserción al final");
        System.out.println("   - LinkedList: ✅ Mejor para inserción/eliminación frecuente en extremos");
        System.out.println("   - Recomendación: Usar ArrayList a menos que necesites inserción frecuente al inicio");
        System.out.println();
        System.out.println("2. CONJUNTOS:");
        System.out.println("   - HashSet: ✅ O(1) para búsqueda, mejor rendimiento general");
        System.out.println("   - TreeSet: ✅ Orden natural, O(log n) pero ordenado");
        System.out.println("   - LinkedHashSet: ✅ Mantiene orden de inserción, rendimiento similar a HashSet");
        System.out.println("   - Recomendación: HashSet para búsqueda rápida, TreeSet si necesitas orden");
        System.out.println();
        System.out.println("3. MAPAS:");
        System.out.println("   - HashMap: ✅ O(1) inserción/lookup, mejor rendimiento");
        System.out.println("   - TreeMap: ✅ Ordenado por clave, O(log n) pero útil para rangos");
        System.out.println("   - LinkedHashMap: ✅ Mantiene orden de inserción, útil para LRU cache");
        System.out.println("   - Recomendación: HashMap en general, TreeMap si necesitas orden o rangos");
        System.out.println();
        System.out.println("4. PATRONES DE ACCESO:");
        System.out.println("   - Lectura intensiva: ArrayList, HashSet, HashMap");
        System.out.println("   - Inserciones frecuentes: LinkedList (extremos), HashSet, HashMap");
        System.out.println("   - Orden requerido: TreeSet, TreeMap, LinkedHashSet, LinkedHashMap");
        System.out.println("   - Unicidad: HashSet (elementos únicos)");
        System.out.println("   - Indexado por clave: HashMap (acceso O(1))");
        System.out.println();
    }
}
