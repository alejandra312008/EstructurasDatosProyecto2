package grafos;

import java.util.*;

/**
 * PARTE B - Grafos: Componentes Conexos
 * 
 * Encuentra componentes conexos en un grafo no dirigido usando DFS o BFS.
 * Un componente conexo es un subgrafo donde todos los nodos están conectados.
 * 
 * Aplicaciones: redes sociales (amigos conectados), análisis de clusters,
 * detección de grupos, análisis de redes.
 * 
 * Complejidad: O(V + E) donde V es el número de vértices y E el número de aristas.
 */
public class ConnectedComponents {
    
    private final int vertices;
    private final List<List<Integer>> graph;
    
    public ConnectedComponents(int vertices) {
        this.vertices = vertices;
        this.graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
    }
    
    /**
     * Agrega una arista no dirigida al grafo
     */
    public void addEdge(int from, int to) {
        graph.get(from).add(to);
        graph.get(to).add(from);
    }
    
    /**
     * Encuentra todos los componentes conexos usando DFS
     * Complejidad: O(V + E)
     * 
     * @return Lista de componentes, donde cada componente es una lista de vértices
     */
    public List<List<Integer>> findConnectedComponents() {
        List<List<Integer>> components = new ArrayList<>();
        boolean[] visited = new boolean[vertices];
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                List<Integer> component = new ArrayList<>();
                dfs(i, visited, component);
                components.add(component);
            }
        }
        
        return components;
    }
    
    /**
     * DFS helper para encontrar un componente conexo
     */
    private void dfs(int vertex, boolean[] visited, List<Integer> component) {
        visited[vertex] = true;
        component.add(vertex);
        
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, component);
            }
        }
    }
    
    /**
     * Encuentra componentes conexos usando BFS
     */
    public List<List<Integer>> findConnectedComponentsBFS() {
        List<List<Integer>> components = new ArrayList<>();
        boolean[] visited = new boolean[vertices];
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                List<Integer> component = new ArrayList<>();
                bfs(i, visited, component);
                components.add(component);
            }
        }
        
        return components;
    }
    
    /**
     * BFS helper para encontrar un componente conexo
     */
    private void bfs(int start, boolean[] visited, List<Integer> component) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            component.add(vertex);
            
            for (int neighbor : graph.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
    }
    
    /**
     * Retorna el número de componentes conexos
     */
    public int getNumberOfComponents() {
        return findConnectedComponents().size();
    }
    
    /**
     * Verifica si dos vértices están en el mismo componente conexo
     */
    public boolean areConnected(int vertex1, int vertex2) {
        List<List<Integer>> components = findConnectedComponents();
        for (List<Integer> component : components) {
            if (component.contains(vertex1) && component.contains(vertex2)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Encuentra el componente conexo más grande
     */
    public List<Integer> getLargestComponent() {
        List<List<Integer>> components = findConnectedComponents();
        if (components.isEmpty()) {
            return new ArrayList<>();
        }
        
        return components.stream()
                .max(Comparator.comparingInt(List::size))
                .orElse(new ArrayList<>());
    }
    
    /**
     * Simulación de red social: encuentra grupos de amigos
     */
    public Map<Integer, List<Integer>> getSocialGroups() {
        List<List<Integer>> components = findConnectedComponents();
        Map<Integer, List<Integer>> groups = new HashMap<>();
        
        for (int i = 0; i < components.size(); i++) {
            groups.put(i + 1, components.get(i));
        }
        
        return groups;
    }
    
    /**
     * Demostración de componentes conexos
     */
    public static void demonstrate() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN: Componentes Conexos en Grafos");
        System.out.println("=".repeat(70));
        
        // Ejemplo 1: Red social (amigos conectados)
        System.out.println("\n--- Ejemplo 1: Red Social - Grupos de Amigos ---");
        ConnectedComponents socialNetwork = new ConnectedComponents(10);
        // Personas: 0-9
        // Grupo 1: 0, 1, 2, 3 (todos conectados)
        socialNetwork.addEdge(0, 1);
        socialNetwork.addEdge(1, 2);
        socialNetwork.addEdge(2, 3);
        socialNetwork.addEdge(0, 3);
        
        // Grupo 2: 4, 5, 6
        socialNetwork.addEdge(4, 5);
        socialNetwork.addEdge(5, 6);
        
        // Grupo 3: 7, 8 (pareja)
        socialNetwork.addEdge(7, 8);
        
        // Persona aislada: 9
        
        System.out.println("Total de componentes conexos (grupos): " + socialNetwork.getNumberOfComponents());
        
        List<List<Integer>> components = socialNetwork.findConnectedComponents();
        System.out.println("\nGrupos encontrados:");
        for (int i = 0; i < components.size(); i++) {
            System.out.println("Grupo " + (i + 1) + ": " + components.get(i) + 
                             " (tamaño: " + components.get(i).size() + ")");
        }
        
        System.out.println("\nGrupo más grande: " + socialNetwork.getLargestComponent());
        
        System.out.println("\n¿Persona 0 y Persona 2 están conectadas? " + 
                         socialNetwork.areConnected(0, 2));
        System.out.println("¿Persona 0 y Persona 4 están conectadas? " + 
                         socialNetwork.areConnected(0, 4));
        
        // Ejemplo 2: Clusters de datos
        System.out.println("\n--- Ejemplo 2: Clusters de Datos ---");
        ConnectedComponents clusters = new ConnectedComponents(8);
        // Cluster 1: nodos 0, 1, 2
        clusters.addEdge(0, 1);
        clusters.addEdge(1, 2);
        
        // Cluster 2: nodos 3, 4, 5, 6
        clusters.addEdge(3, 4);
        clusters.addEdge(4, 5);
        clusters.addEdge(5, 6);
        clusters.addEdge(3, 6);
        
        // Nodo aislado: 7
        
        List<List<Integer>> clustersList = clusters.findConnectedComponents();
        System.out.println("Número de clusters: " + clustersList.size());
        for (int i = 0; i < clustersList.size(); i++) {
            System.out.println("Cluster " + (i + 1) + ": " + clustersList.get(i));
        }
        
        System.out.println("\n✓ Demostración completada\n");
    }
}

