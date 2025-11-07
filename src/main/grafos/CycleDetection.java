package grafos;

import java.util.*;

/**
 * PARTE B - Grafos: Detección de ciclos en grafos
 * 
 * Detecta si un grafo dirigido contiene ciclos (útil para detectar dependencias circulares).
 * Aplicaciones: sistemas de dependencias de tareas, compiladores, detectar deadlocks.
 * 
 * Complejidad: O(V + E) donde V es el número de vértices y E el número de aristas.
 */
public class CycleDetection {
    
    private final int vertices;
    private final List<List<Integer>> graph;
    
    public CycleDetection(int vertices) {
        this.vertices = vertices;
        this.graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
    }
    
    /**
     * Agrega una arista dirigida al grafo
     */
    public void addEdge(int from, int to) {
        graph.get(from).add(to);
    }
    
    /**
     * Detecta si el grafo dirigido tiene ciclos usando DFS (Depth-First Search)
     * Complejidad: O(V + E)
     * 
     * @return true si el grafo tiene ciclos, false en caso contrario
     */
    public boolean hasCycle() {
        boolean[] visited = new boolean[vertices];
        boolean[] recStack = new boolean[vertices]; // Stack de recursión para detectar back edges
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (hasCycleDFS(i, visited, recStack)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * DFS helper para detectar ciclos
     * Un ciclo existe si encontramos un back edge (arista a un nodo en el stack de recursión)
     */
    private boolean hasCycleDFS(int vertex, boolean[] visited, boolean[] recStack) {
        visited[vertex] = true;
        recStack[vertex] = true;
        
        // Explorar vecinos
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                if (hasCycleDFS(neighbor, visited, recStack)) {
                    return true;
                }
            } else if (recStack[neighbor]) {
                // Encontramos un back edge: el vecino está en el stack de recursión
                return true;
            }
        }
        
        recStack[vertex] = false; // Remover del stack de recursión
        return false;
    }
    
    /**
     * Encuentra todos los ciclos en el grafo
     * Retorna una lista de ciclos encontrados
     */
    public List<List<Integer>> findAllCycles() {
        List<List<Integer>> cycles = new ArrayList<>();
        boolean[] visited = new boolean[vertices];
        boolean[] recStack = new boolean[vertices];
        List<Integer> currentPath = new ArrayList<>();
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                findCyclesDFS(i, visited, recStack, currentPath, cycles);
            }
        }
        
        return cycles;
    }
    
    private void findCyclesDFS(int vertex, boolean[] visited, boolean[] recStack,
                               List<Integer> currentPath, List<List<Integer>> cycles) {
        visited[vertex] = true;
        recStack[vertex] = true;
        currentPath.add(vertex);
        
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                findCyclesDFS(neighbor, visited, recStack, currentPath, cycles);
            } else if (recStack[neighbor]) {
                // Ciclo detectado
                int cycleStart = currentPath.indexOf(neighbor);
                if (cycleStart != -1) {
                    List<Integer> cycle = new ArrayList<>(currentPath.subList(cycleStart, currentPath.size()));
                    cycle.add(neighbor); // Cerrar el ciclo
                    cycles.add(cycle);
                }
            }
        }
        
        currentPath.remove(currentPath.size() - 1);
        recStack[vertex] = false;
    }
    
    /**
     * Detección de ciclos en grafo no dirigido
     */
    public boolean hasCycleUndirected() {
        boolean[] visited = new boolean[vertices];
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                if (hasCycleUndirectedDFS(i, -1, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    private boolean hasCycleUndirectedDFS(int vertex, int parent, boolean[] visited) {
        visited[vertex] = true;
        
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                if (hasCycleUndirectedDFS(neighbor, vertex, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                // Si el vecino está visitado y no es el padre, hay un ciclo
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Ordenamiento topológico (solo funciona si no hay ciclos)
     * Útil para ordenar tareas con dependencias
     */
    public List<Integer> topologicalSort() {
        if (hasCycle()) {
            throw new IllegalStateException("No se puede hacer ordenamiento topológico: el grafo tiene ciclos");
        }
        
        List<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[vertices];
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                topologicalSortDFS(i, visited, result);
            }
        }
        
        Collections.reverse(result);
        return result;
    }
    
    private void topologicalSortDFS(int vertex, boolean[] visited, List<Integer> result) {
        visited[vertex] = true;
        
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                topologicalSortDFS(neighbor, visited, result);
            }
        }
        
        result.add(vertex);
    }
    
    /**
     * Demostración de detección de ciclos
     */
    public static void demonstrate() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN: Detección de Ciclos en Grafos");
        System.out.println("=".repeat(70));
        
        // Ejemplo 1: Grafo SIN ciclos (dependencias válidas)
        System.out.println("\n--- Ejemplo 1: Sistema de dependencias SIN ciclos ---");
        CycleDetection graph1 = new CycleDetection(5);
        // Tareas: 0=Compilar, 1=Analizar, 2=Testear, 3=Desplegar, 4=Documentar
        graph1.addEdge(1, 0); // Analizar -> Compilar
        graph1.addEdge(0, 2); // Compilar -> Testear
        graph1.addEdge(2, 3); // Testear -> Desplegar
        graph1.addEdge(1, 4); // Analizar -> Documentar
        
        System.out.println("¿Tiene ciclos? " + graph1.hasCycle());
        
        if (!graph1.hasCycle()) {
            System.out.println("Ordenamiento topológico (orden de ejecución):");
            List<Integer> topoOrder = graph1.topologicalSort();
            String[] tasks = {"Compilar", "Analizar", "Testear", "Desplegar", "Documentar"};
            for (int i = 0; i < topoOrder.size(); i++) {
                System.out.println((i + 1) + ". " + tasks[topoOrder.get(i)]);
            }
        }
        
        // Ejemplo 2: Grafo CON ciclos (dependencias circulares)
        System.out.println("\n--- Ejemplo 2: Sistema de dependencias CON ciclos ---");
        CycleDetection graph2 = new CycleDetection(4);
        // Dependencia circular: A -> B -> C -> A
        graph2.addEdge(0, 1); // A -> B
        graph2.addEdge(1, 2); // B -> C
        graph2.addEdge(2, 0); // C -> A (CICLO!)
        graph2.addEdge(2, 3); // C -> D
        
        System.out.println("¿Tiene ciclos? " + graph2.hasCycle());
        
        if (graph2.hasCycle()) {
            System.out.println("⚠ ADVERTENCIA: Dependencias circulares detectadas!");
            List<List<Integer>> cycles = graph2.findAllCycles();
            System.out.println("Ciclos encontrados: " + cycles.size());
            for (int i = 0; i < cycles.size(); i++) {
                System.out.println("Ciclo " + (i + 1) + ": " + cycles.get(i));
            }
        }
        
        System.out.println("\n✓ Demostración completada\n");
    }
}

