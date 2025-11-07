import java.util.List;
import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;

// NOTA DE COMPILACIÓN:
// Para compilar este proyecto, incluir ambos directorios en el classpath:
// javac -cp "src/main/estructuras:src/main/logica" src/main/estructuras/*.java src/main/logica/TreeMain.java
// O usar Maven: mvn compile

/**
 * Clase principal para demostrar la implementación manual de ABB
 * y compararla con las librerías nativas de Java (TreeSet/TreeMap)
 * 
 * Actividad 1: Protocolo Individual - Árboles
 */
public class TreeMain {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            mostrarMenu();
            System.out.print("\nSeleccione una opción: ");
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1:
                    demostrarABBManual();
                    break;
                case 2:
                    demostrarRecorridos();
                    break;
                case 3:
                    demostrarOperacionesAvanzadas();
                    break;
                case 4:
                    TreeSetTreeMapDemo.demonstrateTreeSet();
                    break;
                case 5:
                    TreeSetTreeMapDemo.demonstrateTreeMap();
                    break;
                case 6:
                    compararImplementaciones();
                    break;
                case 7:
                    TreeSetTreeMapDemo.performanceComparison();
                    break;
                case 8:
                    TreeSetTreeMapDemo.practicalExamples();
                    break;
                case 9:
                    ejecutarCasosPrueba();
                    break;
                case 0:
                    System.out.println("\n¡Hasta luego!");
                    break;
                default:
                    System.out.println("\nOpción no válida. Intente de nuevo.");
            }
            
            if (opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
                scanner.nextLine();
            }
            
        } while (opcion != 0);
        
        scanner.close();
    }
    
    private static void mostrarMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("        DEMOSTRACIÓN DE ÁRBOLES BINARIOS DE BÚSQUEDA");
        System.out.println("=".repeat(60));
        System.out.println("1. Demostración ABB Manual (insert, search, delete)");
        System.out.println("2. Recorridos del árbol (inOrder, preOrder, postOrder, levelOrder)");
        System.out.println("3. Operaciones avanzadas (height, isBalanced, min, max)");
        System.out.println("4. Demostración TreeSet (librería nativa)");
        System.out.println("5. Demostración TreeMap (librería nativa)");
        System.out.println("6. Comparación Manual vs Librerías");
        System.out.println("7. Comparación de Rendimiento");
        System.out.println("8. Ejemplos Prácticos (TreeSet/TreeMap)");
        System.out.println("9. Casos de Prueba Completos");
        System.out.println("0. Salir");
        System.out.println("=".repeat(60));
    }
    
    /**
     * Demuestra las operaciones básicas del ABB manual
     */
    private static void demostrarABBManual() {
        System.out.println("\n========== DEMOSTRACIÓN ABB MANUAL ==========");
        
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        
        System.out.println("\n1. Insertando valores: 50, 30, 70, 20, 40, 60, 80, 10");
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);
        bst.insert(10);
        
        System.out.println("   Tamaño del árbol: " + bst.size());
        System.out.println("   ¿Está vacío? " + bst.isEmpty());
        
        System.out.println("\n2. Búsqueda de valores:");
        System.out.println("   ¿Contiene 40? " + bst.search(40));
        System.out.println("   ¿Contiene 100? " + bst.search(100));
        System.out.println("   ¿Contiene 30? " + bst.search(30));
        
        System.out.println("\n3. Valores mínimo y máximo:");
        System.out.println("   Mínimo: " + bst.getMin());
        System.out.println("   Máximo: " + bst.getMax());
        
        System.out.println("\n4. Representación del árbol:");
        System.out.println(bst);
        
        System.out.println("\n5. Eliminando valores:");
        System.out.println("   Eliminando 20...");
        bst.delete(20);
        System.out.println("   ¿Contiene 20? " + bst.search(20));
        System.out.println("   Tamaño después de eliminar: " + bst.size());
        
        System.out.println("\n6. Eliminando 30 (nodo con un hijo)...");
        bst.delete(30);
        System.out.println("   Tamaño: " + bst.size());
        
        System.out.println("\n7. Eliminando 70 (nodo con dos hijos)...");
        bst.delete(70);
        System.out.println("   Tamaño: " + bst.size());
        System.out.println("   Árbol después de eliminar:");
        System.out.println(bst);
    }
    
    /**
     * Demuestra todos los tipos de recorridos
     */
    private static void demostrarRecorridos() {
        System.out.println("\n========== RECORRIDOS DEL ÁRBOL ==========");
        
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        System.out.println("\nInsertando valores: 50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45");
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);
        bst.insert(10);
        bst.insert(25);
        bst.insert(35);
        bst.insert(45);
        
        System.out.println("\nÁrbol:");
        System.out.println(bst);
        
        System.out.println("\n1. RECORRIDO INORDEN (Left, Root, Right)");
        System.out.println("   Resultado: valores ordenados de menor a mayor");
        List<Integer> inOrder = bst.inOrder();
        System.out.println("   " + inOrder);
        
        System.out.println("\n2. RECORRIDO PREORDEN (Root, Left, Right)");
        System.out.println("   Útil para copiar la estructura del árbol");
        List<Integer> preOrder = bst.preOrder();
        System.out.println("   " + preOrder);
        
        System.out.println("\n3. RECORRIDO POSTORDEN (Left, Right, Root)");
        System.out.println("   Útil para eliminar el árbol o evaluar expresiones");
        List<Integer> postOrder = bst.postOrder();
        System.out.println("   " + postOrder);
        
        System.out.println("\n4. RECORRIDO POR NIVELES (Level Order / BFS)");
        System.out.println("   Visita los nodos nivel por nivel");
        List<Integer> levelOrder = bst.levelOrder();
        System.out.println("   " + levelOrder);
    }
    
    /**
     * Demuestra operaciones avanzadas
     */
    private static void demostrarOperacionesAvanzadas() {
        System.out.println("\n========== OPERACIONES AVANZADAS ==========");
        
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        System.out.println("\nInsertando valores: 50, 30, 70, 20, 40, 60, 80");
        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);
        
        System.out.println("\nÁrbol:");
        System.out.println(bst);
        
        System.out.println("\n1. Altura del árbol:");
        System.out.println("   Altura: " + bst.height());
        System.out.println("   (Altura = número de aristas desde raíz hasta nodo más profundo)");
        
        System.out.println("\n2. ¿Está balanceado?");
        System.out.println("   ¿Balanceado? " + bst.isBalanced());
        System.out.println("   (Un árbol está balanceado si la diferencia de altura");
        System.out.println("    entre subárboles izquierdo y derecho es ≤ 1)");
        
        System.out.println("\n3. Creando árbol NO balanceado:");
        BinarySearchTree<Integer> unbalancedBst = new BinarySearchTree<>();
        System.out.println("   Insertando valores secuenciales: 10, 20, 30, 40, 50");
        unbalancedBst.insert(10);
        unbalancedBst.insert(20);
        unbalancedBst.insert(30);
        unbalancedBst.insert(40);
        unbalancedBst.insert(50);
        
        System.out.println("   Altura: " + unbalancedBst.height());
        System.out.println("   ¿Balanceado? " + unbalancedBst.isBalanced());
        System.out.println("   (Este árbol degenerado tiene altura 4, debería ser ~2 si estuviera balanceado)");
    }
    
    /**
     * Compara la implementación manual con las librerías nativas
     */
    private static void compararImplementaciones() {
        System.out.println("\n========== COMPARACIÓN: MANUAL vs LIBRERÍAS ==========");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CARACTERÍSTICAS");
        System.out.println("=".repeat(70));
        
        System.out.println("\n┌─────────────────────────┬──────────────────────┬──────────────────────┐");
        System.out.println("│ Característica          │ Manual (ABB)         │ TreeSet/TreeMap      │");
        System.out.println("├─────────────────────────┼──────────────────────┼──────────────────────┤");
        System.out.println("│ Estructura              │ ABB simple           │ Árbol Rojo-Negro    │");
        System.out.println("│ Balanceo                │ No automático        │ Automático          │");
        System.out.println("│ Complejidad inserción   │ O(h) - puede ser O(n)│ O(log n) garantizado│");
        System.out.println("│ Complejidad búsqueda    │ O(h) - puede ser O(n)│ O(log n) garantizado│");
        System.out.println("│ Complejidad eliminación │ O(h) - puede ser O(n)│ O(log n) garantizado│");
        System.out.println("│ Control del código      │ Total                │ Limitado            │");
        System.out.println("│ Optimización            │ Básica               │ Altamente optimizada│");
        System.out.println("│ Funcionalidades extra   │ Solo básicas         │ Muchas (rangos, etc)│");
        System.out.println("│ Uso de memoria          │ Eficiente            │ Eficiente           │");
        System.out.println("│ Thread-safe             │ No                   │ No (sincronización  │");
        System.out.println("│                         │                      │     manual requerida)│");
        System.out.println("└─────────────────────────┴──────────────────────┴──────────────────────┘");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("VENTAJAS - IMPLEMENTACIÓN MANUAL");
        System.out.println("=".repeat(70));
        System.out.println("✓ Control total sobre la implementación");
        System.out.println("✓ Aprendizaje de conceptos fundamentales");
        System.out.println("✓ Personalizable según necesidades específicas");
        System.out.println("✓ Sin dependencias externas");
        System.out.println("✓ Comprensión profunda de la estructura de datos");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DESVENTAJAS - IMPLEMENTACIÓN MANUAL");
        System.out.println("=".repeat(70));
        System.out.println("✗ No está automáticamente balanceado (puede degenerar)");
        System.out.println("✗ Complejidad O(n) en peor caso (árbol degenerado)");
        System.out.println("✗ Menos funcionalidades (sin rangos, navegación, etc.)");
        System.out.println("✗ Requiere más código y mantenimiento");
        System.out.println("✗ Potencial de bugs si no se implementa correctamente");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("VENTAJAS - TREESET/TREEMAP (Librerías Nativas)");
        System.out.println("=".repeat(70));
        System.out.println("✓ Automáticamente balanceado (árbol rojo-negro)");
        System.out.println("✓ Complejidad O(log n) garantizada en todas las operaciones");
        System.out.println("✓ Múltiples funcionalidades (rangos, navegación, vistas)");
        System.out.println("✓ Altamente optimizado por Oracle");
        System.out.println("✓ Probado y usado en producción");
        System.out.println("✓ Documentación completa y comunidad amplia");
        System.out.println("✓ Menos código, menos bugs potenciales");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DESVENTAJAS - TREESET/TREEMAP");
        System.out.println("=".repeat(70));
        System.out.println("✗ Menos control sobre la implementación interna");
        System.out.println("✗ Overhead de memoria ligeramente mayor (para balanceo)");
        System.out.println("✗ Requiere que los elementos sean Comparable o Comparator");
        System.out.println("✗ No thread-safe (requiere sincronización manual)");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("RECOMENDACIÓN");
        System.out.println("=".repeat(70));
        System.out.println("• USAR TreeSet/TreeMap para producción:");
        System.out.println("  - Rendimiento garantizado O(log n)");
        System.out.println("  - Balanceo automático");
        System.out.println("  - Funcionalidades avanzadas");
        System.out.println("  - Código más limpio y mantenible");
        System.out.println();
        System.out.println("• USAR implementación manual para:");
        System.out.println("  - Aprendizaje y educación");
        System.out.println("  - Casos específicos que requieren personalización");
        System.out.println("  - Entender conceptos fundamentales");
        System.out.println("  - Prototipado rápido sin balanceo");
    }
    
    /**
     * Ejecuta casos de prueba completos
     */
    private static void ejecutarCasosPrueba() {
        System.out.println("\n========== CASOS DE PRUEBA ==========");
        
        // Caso 1: Árbol vacío
        System.out.println("\n--- Caso 1: Árbol vacío ---");
        BinarySearchTree<Integer> emptyBst = new BinarySearchTree<>();
        System.out.println("¿Está vacío? " + emptyBst.isEmpty());
        System.out.println("Tamaño: " + emptyBst.size());
        System.out.println("Altura: " + emptyBst.height());
        System.out.println("Búsqueda de 10: " + emptyBst.search(10));
        
        // Caso 2: Un solo nodo
        System.out.println("\n--- Caso 2: Un solo nodo ---");
        BinarySearchTree<Integer> singleNodeBst = new BinarySearchTree<>();
        singleNodeBst.insert(42);
        System.out.println("Tamaño: " + singleNodeBst.size());
        System.out.println("Altura: " + singleNodeBst.height());
        System.out.println("¿Balanceado? " + singleNodeBst.isBalanced());
        
        // Caso 3: Insertar duplicados
        System.out.println("\n--- Caso 3: Insertar duplicados ---");
        BinarySearchTree<Integer> duplicateBst = new BinarySearchTree<>();
        System.out.println("Insertando 10: " + duplicateBst.insert(10));
        System.out.println("Insertando 10 de nuevo: " + duplicateBst.insert(10));
        System.out.println("Tamaño: " + duplicateBst.size());
        
        // Caso 4: Eliminar diferentes tipos de nodos
        System.out.println("\n--- Caso 4: Eliminar diferentes tipos de nodos ---");
        BinarySearchTree<Integer> deleteBst = new BinarySearchTree<>();
        deleteBst.insert(50);
        deleteBst.insert(30);
        deleteBst.insert(70);
        deleteBst.insert(20);
        deleteBst.insert(40);
        System.out.println("Árbol inicial: " + deleteBst.inOrder());
        System.out.println("Eliminando hoja (20): " + deleteBst.delete(20));
        System.out.println("Después de eliminar hoja: " + deleteBst.inOrder());
        System.out.println("Eliminando nodo con un hijo (30): " + deleteBst.delete(30));
        System.out.println("Después de eliminar nodo con un hijo: " + deleteBst.inOrder());
        System.out.println("Eliminando raíz con dos hijos (50): " + deleteBst.delete(50));
        System.out.println("Después de eliminar raíz: " + deleteBst.inOrder());
        
        // Caso 5: Árbol balanceado vs no balanceado
        System.out.println("\n--- Caso 5: Árbol balanceado vs no balanceado ---");
        BinarySearchTree<Integer> balancedBst = new BinarySearchTree<>();
        balancedBst.insert(50);
        balancedBst.insert(25);
        balancedBst.insert(75);
        balancedBst.insert(12);
        balancedBst.insert(37);
        balancedBst.insert(62);
        balancedBst.insert(87);
        System.out.println("Árbol balanceado - Altura: " + balancedBst.height() + 
                          ", ¿Balanceado? " + balancedBst.isBalanced());
        
        BinarySearchTree<Integer> unbalancedBst = new BinarySearchTree<>();
        for (int i = 1; i <= 10; i++) {
            unbalancedBst.insert(i);
        }
        System.out.println("Árbol no balanceado (secuencial) - Altura: " + 
                          unbalancedBst.height() + ", ¿Balanceado? " + 
                          unbalancedBst.isBalanced());
        
        System.out.println("\n--- Todas las pruebas completadas ---");
    }
}

