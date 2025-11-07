import java.util.*;

/**
 * Demostración del uso de TreeSet y TreeMap de Java
 * Estas son las implementaciones nativas de estructuras de árbol balanceado
 * 
 * TreeSet: Implementa un árbol rojo-negro balanceado para almacenar elementos únicos ordenados
 * TreeMap: Implementa un árbol rojo-negro balanceado para almacenar pares clave-valor ordenados
 */
public class TreeSetTreeMapDemo {
    
    /**
     * Demostración de TreeSet - Conjunto ordenado
     */
    public static void demonstrateTreeSet() {
        System.out.println("\n========== DEMOSTRACIÓN DE TREESET ==========");
        
        // Crear un TreeSet (automáticamente ordenado)
        TreeSet<Integer> treeSet = new TreeSet<>();
        
        // Insertar elementos (orden automático)
        System.out.println("\n1. Insertando elementos: 50, 30, 70, 20, 40, 60, 80, 10");
        treeSet.add(50);
        treeSet.add(30);
        treeSet.add(70);
        treeSet.add(20);
        treeSet.add(40);
        treeSet.add(60);
        treeSet.add(80);
        treeSet.add(10);
        
        // Mostrar elementos en orden
        System.out.println("2. Elementos en orden (inorden automático): " + treeSet);
        
        // Búsqueda
        System.out.println("3. ¿Contiene 40? " + treeSet.contains(40)); // O(log n)
        System.out.println("4. ¿Contiene 100? " + treeSet.contains(100));
        
        // Obtener primero y último
        System.out.println("5. Primer elemento (mínimo): " + treeSet.first());
        System.out.println("6. Último elemento (máximo): " + treeSet.last());
        
        // Rangos
        System.out.println("7. Elementos menores que 40: " + treeSet.headSet(40));
        System.out.println("8. Elementos mayores o iguales a 40: " + treeSet.tailSet(40));
        System.out.println("9. Elementos entre 20 y 60: " + treeSet.subSet(20, 60));
        
        // Eliminar
        System.out.println("10. Eliminando 30...");
        treeSet.remove(30);
        System.out.println("    Árbol después de eliminar: " + treeSet);
        
        // Iteración en orden
        System.out.println("11. Iteración en orden:");
        for (Integer value : treeSet) {
            System.out.println("    - " + value);
        }
        
        // Recorridos especiales
        System.out.println("12. Recorrido descendente: " + treeSet.descendingSet());
        
        System.out.println("\nTamaño final: " + treeSet.size());
    }
    
    /**
     * Demostración de TreeMap - Mapa ordenado por clave
     */
    public static void demonstrateTreeMap() {
        System.out.println("\n========== DEMOSTRACIÓN DE TREEMAP ==========");
        
        // Crear un TreeMap (ordenado por clave)
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        
        // Insertar pares clave-valor
        System.out.println("\n1. Insertando pares clave-valor:");
        treeMap.put("Manzana", 50);
        treeMap.put("Banana", 30);
        treeMap.put("Cereza", 70);
        treeMap.put("Dátil", 20);
        treeMap.put("Elderberry", 40);
        
        System.out.println("2. Mapa completo (ordenado por clave): " + treeMap);
        
        // Búsqueda
        System.out.println("3. Cantidad de 'Cereza': " + treeMap.get("Cereza")); // O(log n)
        System.out.println("4. ¿Contiene clave 'Banana'? " + treeMap.containsKey("Banana"));
        
        // Primera y última entrada
        System.out.println("5. Primera entrada: " + treeMap.firstEntry());
        System.out.println("6. Última entrada: " + treeMap.lastEntry());
        
        // Claves y valores
        System.out.println("7. Claves en orden: " + treeMap.keySet());
        System.out.println("8. Valores: " + treeMap.values());
        
        // Rangos
        System.out.println("9. Entradas desde 'Banana' hasta 'Dátil': " + 
                          treeMap.subMap("Banana", true, "Dátil", true));
        
        // Eliminar
        System.out.println("10. Eliminando 'Banana'...");
        treeMap.remove("Banana");
        System.out.println("    Mapa después de eliminar: " + treeMap);
        
        // Iteración
        System.out.println("11. Iteración en orden:");
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            System.out.println("    " + entry.getKey() + " -> " + entry.getValue());
        }
        
        // Navegación
        System.out.println("12. Clave mayor o igual a 'C': " + treeMap.ceilingKey("C"));
        System.out.println("13. Clave menor o igual a 'D': " + treeMap.floorKey("D"));
        System.out.println("14. Clave mayor que 'C': " + treeMap.higherKey("C"));
        System.out.println("15. Clave menor que 'C': " + treeMap.lowerKey("C"));
        
        System.out.println("\nTamaño final: " + treeMap.size());
    }
    
    /**
     * Comparación de rendimiento entre TreeSet y operaciones manuales
     */
    public static void performanceComparison() {
        System.out.println("\n========== COMPARACIÓN DE RENDIMIENTO ==========");
        
        int[] sizes = {1000, 10000, 100000};
        
        for (int size : sizes) {
            System.out.println("\n--- Prueba con " + size + " elementos ---");
            
            // TreeSet nativo
            long startTime = System.nanoTime();
            TreeSet<Integer> treeSet = new TreeSet<>();
            for (int i = 0; i < size; i++) {
                treeSet.add((int)(Math.random() * size * 10));
            }
            long treeSetTime = System.nanoTime() - startTime;
            
            // Búsqueda en TreeSet
            startTime = System.nanoTime();
            for (int i = 0; i < 1000; i++) {
                treeSet.contains((int)(Math.random() * size * 10));
            }
            long searchTime = System.nanoTime() - startTime;
            
            System.out.println("TreeSet - Inserción: " + (treeSetTime / 1_000_000) + " ms");
            System.out.println("TreeSet - 1000 búsquedas: " + (searchTime / 1_000_000) + " ms");
            System.out.println("TreeSet - Altura aproximada: " + 
                             (int)(Math.log(treeSet.size()) / Math.log(2)));
        }
    }
    
    /**
     * Ejemplos de uso práctico
     */
    public static void practicalExamples() {
        System.out.println("\n========== EJEMPLOS PRÁCTICOS ==========");
        
        // Ejemplo 1: Mantener un conjunto de estudiantes ordenado por ID
        System.out.println("\n1. Sistema de gestión de estudiantes (ordenado por ID):");
        TreeMap<Integer, String> students = new TreeMap<>();
        students.put(1001, "Ana García");
        students.put(1003, "Carlos López");
        students.put(1002, "Beatriz Martínez");
        students.put(1005, "Elena Rodríguez");
        students.put(1004, "David Sánchez");
        
        System.out.println("   Estudiantes ordenados por ID:");
        students.forEach((id, name) -> 
            System.out.println("   ID: " + id + " - " + name));
        
        // Ejemplo 2: Rangos de fechas
        System.out.println("\n2. Sistema de eventos por fecha:");
        TreeMap<String, String> events = new TreeMap<>();
        events.put("2024-01-15", "Examen Final");
        events.put("2024-02-20", "Proyecto Due");
        events.put("2024-01-10", "Clase Inicio");
        events.put("2024-03-01", "Vacaciones");
        
        System.out.println("   Eventos en orden cronológico:");
        events.forEach((date, event) -> 
            System.out.println("   " + date + ": " + event));
        
        System.out.println("\n   Eventos entre '2024-01-10' y '2024-02-20':");
        events.subMap("2024-01-10", true, "2024-02-20", true)
              .forEach((date, event) -> 
                  System.out.println("   " + date + ": " + event));
        
        // Ejemplo 3: Conjunto de palabras únicas ordenadas
        System.out.println("\n3. Diccionario de palabras (ordenadas alfabéticamente):");
        TreeSet<String> dictionary = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        dictionary.add("Zebra");
        dictionary.add("Apple");
        dictionary.add("banana");
        dictionary.add("Cherry");
        dictionary.add("Date");
        
        System.out.println("   Palabras ordenadas: " + dictionary);
    }
}

