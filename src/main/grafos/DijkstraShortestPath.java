package grafos;

import java.util.*;

/**
 * PARTE B - Grafos: Dijkstra para encontrar la ruta más corta en un grafo
 * 
 * Algoritmo de Dijkstra para encontrar el camino más corto desde un nodo origen
 * a todos los demás nodos en un grafo ponderado con pesos no negativos.
 * 
 * Complejidad: O((V + E) log V) usando PriorityQueue, donde V es el número de vértices
 * y E es el número de aristas.
 * 
 * Aplicaciones: mapas, redes de computadoras, sistemas de navegación GPS
 */
public class DijkstraShortestPath {
    
    /**
     * Representa una arista en el grafo
     */
    public static class Edge {
        int to;
        int weight;
        
        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }
    
    /**
     * Representa un nodo en la cola de prioridad
     */
    private static class Node implements Comparable<Node> {
        int vertex;
        int distance;
        
        public Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
        
        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
    
    private final int vertices;
    private final List<List<Edge>> graph;
    
    public DijkstraShortestPath(int vertices) {
        this.vertices = vertices;
        this.graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
    }
    
    /**
     * Agrega una arista dirigida al grafo
     */
    public void addEdge(int from, int to, int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Dijkstra no soporta pesos negativos");
        }
        graph.get(from).add(new Edge(to, weight));
    }
    
    /**
     * Agrega una arista no dirigida al grafo
     */
    public void addUndirectedEdge(int from, int to, int weight) {
        addEdge(from, to, weight);
        addEdge(to, from, weight);
    }
    
    /**
     * Encuentra el camino más corto desde un nodo origen a todos los demás nodos
     * Complejidad: O((V + E) log V)
     * 
     * @param source Nodo origen
     * @return Array con las distancias más cortas desde el origen a cada nodo
     */
    public int[] shortestPath(int source) {
        int[] distances = new int[vertices];
        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[source] = 0;
        
        // PriorityQueue (Min-Heap) para obtener siempre el nodo con menor distancia
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(source, 0));
        
        boolean[] visited = new boolean[vertices];
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            
            if (visited[u]) {
                continue;
            }
            
            visited[u] = true;
            
            // Explorar vecinos
            for (Edge edge : graph.get(u)) {
                int v = edge.to;
                int weight = edge.weight;
                
                if (!visited[v] && distances[u] != Integer.MAX_VALUE) {
                    int newDistance = distances[u] + weight;
                    if (newDistance < distances[v]) {
                        distances[v] = newDistance;
                        pq.offer(new Node(v, newDistance));
                    }
                }
            }
        }
        
        return distances;
    }
    
    /**
     * Encuentra el camino más corto desde origen a destino
     * Retorna la distancia y el camino
     */
    public PathResult shortestPathTo(int source, int destination) {
        int[] distances = new int[vertices];
        int[] parent = new int[vertices];
        Arrays.fill(distances, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        distances[source] = 0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(source, 0));
        boolean[] visited = new boolean[vertices];
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            
            if (visited[u]) {
                continue;
            }
            
            visited[u] = true;
            
            if (u == destination) {
                break;
            }
            
            for (Edge edge : graph.get(u)) {
                int v = edge.to;
                int weight = edge.weight;
                
                if (!visited[v] && distances[u] != Integer.MAX_VALUE) {
                    int newDistance = distances[u] + weight;
                    if (newDistance < distances[v]) {
                        distances[v] = newDistance;
                        parent[v] = u;
                        pq.offer(new Node(v, newDistance));
                    }
                }
            }
        }
        
        // Reconstruir el camino
        List<Integer> path = new ArrayList<>();
        if (distances[destination] != Integer.MAX_VALUE) {
            int current = destination;
            while (current != -1) {
                path.add(0, current);
                current = parent[current];
            }
        }
        
        return new PathResult(distances[destination], path);
    }
    
    /**
     * Clase para almacenar el resultado de un camino
     */
    public static class PathResult {
        public final int distance;
        public final List<Integer> path;
        
        public PathResult(int distance, List<Integer> path) {
            this.distance = distance;
            this.path = path;
        }
        
        @Override
        public String toString() {
            if (distance == Integer.MAX_VALUE) {
                return "No hay camino disponible";
            }
            return String.format("Distancia: %d, Camino: %s", distance, path);
        }
    }
    
    /**
     * Demostración del algoritmo de Dijkstra
     */
    public static void demonstrate() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN: Dijkstra - Ruta Más Corta en Grafos");
        System.out.println("=".repeat(70));
        
        // Crear un grafo de ejemplo (simulando ciudades y distancias)
        // 0: Ciudad A, 1: Ciudad B, 2: Ciudad C, 3: Ciudad D, 4: Ciudad E
        DijkstraShortestPath graph = new DijkstraShortestPath(5);
        
        // Agregar aristas (simulando carreteras)
        graph.addUndirectedEdge(0, 1, 4); // A -> B: 4km
        graph.addUndirectedEdge(0, 2, 2); // A -> C: 2km
        graph.addUndirectedEdge(1, 2, 1); // B -> C: 1km
        graph.addUndirectedEdge(1, 3, 5); // B -> D: 5km
        graph.addUndirectedEdge(2, 3, 8); // C -> D: 8km
        graph.addUndirectedEdge(2, 4, 10); // C -> E: 10km
        graph.addUndirectedEdge(3, 4, 2); // D -> E: 2km
        
        System.out.println("Grafo creado: 5 ciudades conectadas por carreteras");
        System.out.println("Ciudad A (0), B (1), C (2), D (3), E (4)\n");
        
        // Encontrar camino más corto desde A (0) a todas las ciudades
        System.out.println("--- Distancias desde Ciudad A a todas las ciudades ---");
        int source = 0;
        int[] distances = graph.shortestPath(source);
        String[] cities = {"A", "B", "C", "D", "E"};
        
        for (int i = 0; i < distances.length; i++) {
            if (distances[i] == Integer.MAX_VALUE) {
                System.out.println("Ciudad " + cities[i] + ": No alcanzable");
            } else {
                System.out.println("Ciudad " + cities[i] + ": " + distances[i] + " km");
            }
        }
        
        // Encontrar camino específico de A a E
        System.out.println("\n--- Camino más corto de A a E ---");
        PathResult result = graph.shortestPathTo(0, 4);
        System.out.println(result);
        System.out.print("Ruta detallada: ");
        for (int i = 0; i < result.path.size(); i++) {
            System.out.print(cities[result.path.get(i)]);
            if (i < result.path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
        
        System.out.println("\n✓ Demostración completada\n");
    }
}

