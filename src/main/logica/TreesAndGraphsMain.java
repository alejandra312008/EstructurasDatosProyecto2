package logica;

import arboles.*;
import grafos.*;

/**
 * Clase principal para la Actividad 3: Aplicaciones de Árboles y Grafos
 * 
 * Demuestra todas las implementaciones:
 * PARTE A - Árboles:
 *  1. Heap/PriorityQueue para sistema de emergencias
 *  2. Trie para búsqueda rápida de palabras y autocompletar
 *  3. AVL Tree para mantener datos ordenados
 * 
 * PARTE B - Grafos:
 *  1. Dijkstra para encontrar ruta más corta
 *  2. Detección de ciclos en grafos
 *  3. Componentes conexos
 */
public class TreesAndGraphsMain {
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║   ACTIVIDAD 3: APLICACIONES DE ÁRBOLES Y GRAFOS                 ║");
        System.out.println("║   Estructuras de Datos - Proyecto Java                           ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
        
        // PARTE A - ÁRBOLES
        System.out.println("\n" + "█".repeat(70));
        System.out.println("PARTE A - ÁRBOLES");
        System.out.println("█".repeat(70));
        
        // 1. Heap/PriorityQueue - Sistema de Emergencias
        EmergencyPriorityQueue.demonstrate();
        
        // 2. Trie - Diccionario y Autocompletar
        Trie.demonstrate();
        
        // 3. AVL Tree - Datos Ordenados
        AVLTree.demonstrate();
        
        // PARTE B - GRAFOS
        System.out.println("\n" + "█".repeat(70));
        System.out.println("PARTE B - GRAFOS");
        System.out.println("█".repeat(70));
        
        // 1. Dijkstra - Ruta Más Corta
        DijkstraShortestPath.demonstrate();
        
        // 2. Detección de Ciclos
        CycleDetection.demonstrate();
        
        // 3. Componentes Conexos
        ConnectedComponents.demonstrate();
        
        // Resumen
        System.out.println("\n" + "═".repeat(70));
        System.out.println("RESUMEN DE IMPLEMENTACIONES");
        System.out.println("═".repeat(70));
        System.out.println("✓ PARTE A - Árboles:");
        System.out.println("  1. Heap/PriorityQueue - Sistema de atención de emergencias");
        System.out.println("  2. Trie - Búsqueda rápida de palabras y autocompletar");
        System.out.println("  3. AVL Tree - Mantenimiento de datos ordenados con búsquedas rápidas");
        System.out.println("\n✓ PARTE B - Grafos:");
        System.out.println("  1. Dijkstra - Algoritmo de ruta más corta");
        System.out.println("  2. Detección de Ciclos - Para detectar dependencias circulares");
        System.out.println("  3. Componentes Conexos - Análisis de redes y grupos");
        System.out.println("\n" + "═".repeat(70));
        System.out.println("¡Todas las demostraciones completadas exitosamente!");
        System.out.println("═".repeat(70));
    }
}

