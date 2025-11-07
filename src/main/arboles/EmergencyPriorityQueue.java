package arboles;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * PARTE A - Árboles: Heap para simulación de colas de prioridad
 * Sistema de atención de emergencias usando PriorityQueue (Min-Heap)
 * 
 * Las emergencias se ordenan por prioridad y tiempo de llegada.
 * Prioridades: CRITICAL (1) > HIGH (2) > MEDIUM (3) > LOW (4)
 */
public class EmergencyPriorityQueue {
    
    /**
     * Clase que representa una emergencia
     */
    public static class Emergency {
        private final int id;
        private final String description;
        private final Priority priority;
        private final long timestamp; // Tiempo de llegada
        
        public enum Priority {
            CRITICAL(1), HIGH(2), MEDIUM(3), LOW(4);
            
            private final int value;
            
            Priority(int value) {
                this.value = value;
            }
            
            public int getValue() {
                return value;
            }
        }
        
        public Emergency(int id, String description, Priority priority) {
            this.id = id;
            this.description = description;
            this.priority = priority;
            this.timestamp = System.currentTimeMillis();
        }
        
        public int getId() { return id; }
        public String getDescription() { return description; }
        public Priority getPriority() { return priority; }
        public long getTimestamp() { return timestamp; }
        
        @Override
        public String toString() {
            return String.format("Emergency[ID: %d, Priority: %s, Desc: %s, Time: %d]", 
                id, priority, description, timestamp);
        }
    }
    
    // PriorityQueue implementa un Min-Heap
    // Comparator: primero por prioridad (menor número = mayor prioridad)
    // Si tienen la misma prioridad, por timestamp (más antiguo primero)
    private final PriorityQueue<Emergency> queue;
    
    public EmergencyPriorityQueue() {
        this.queue = new PriorityQueue<>(Comparator
            .comparingInt((Emergency e) -> e.getPriority().getValue())
            .thenComparingLong(Emergency::getTimestamp)
        );
    }
    
    /**
     * Agrega una emergencia a la cola de prioridad
     * Complejidad: O(log n) donde n es el número de emergencias
     */
    public void addEmergency(Emergency emergency) {
        if (emergency == null) {
            throw new IllegalArgumentException("Emergency cannot be null");
        }
        queue.offer(emergency);
        System.out.println("✓ Emergencia agregada: " + emergency);
    }
    
    /**
     * Atiende la emergencia de mayor prioridad
     * Complejidad: O(log n)
     * @return La emergencia de mayor prioridad o null si está vacía
     */
    public Emergency attendNext() {
        Emergency next = queue.poll();
        if (next != null) {
            System.out.println("→ Atendiendo: " + next);
        } else {
            System.out.println("⚠ No hay emergencias pendientes");
        }
        return next;
    }
    
    /**
     * Observa la próxima emergencia sin removerla
     * Complejidad: O(1)
     */
    public Emergency peekNext() {
        return queue.peek();
    }
    
    /**
     * Verifica si la cola está vacía
     */
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    /**
     * Retorna el número de emergencias pendientes
     */
    public int size() {
        return queue.size();
    }
    
    /**
     * Limpia todas las emergencias
     */
    public void clear() {
        queue.clear();
        System.out.println("✓ Cola de emergencias limpiada");
    }
    
    /**
     * Muestra todas las emergencias pendientes (sin removerlas)
     */
    public void displayPending() {
        if (queue.isEmpty()) {
            System.out.println("No hay emergencias pendientes");
            return;
        }
        
        System.out.println("\n=== Emergencias Pendientes (ordenadas por prioridad) ===");
        int position = 1;
        PriorityQueue<Emergency> tempQueue = new PriorityQueue<>(queue);
        while (!tempQueue.isEmpty()) {
            System.out.println(position++ + ". " + tempQueue.poll());
        }
        System.out.println("========================================================\n");
    }
    
    /**
     * Demostración del sistema de emergencias
     */
    public static void demonstrate() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN: Sistema de Atención de Emergencias (PriorityQueue/Heap)");
        System.out.println("=".repeat(70));
        
        EmergencyPriorityQueue system = new EmergencyPriorityQueue();
        
        // Simular llegada de emergencias
        system.addEmergency(new Emergency(1, "Accidente de tráfico", Emergency.Priority.CRITICAL));
        system.addEmergency(new Emergency(2, "Consulta médica", Emergency.Priority.LOW));
        system.addEmergency(new Emergency(3, "Infarto", Emergency.Priority.CRITICAL));
        system.addEmergency(new Emergency(4, "Dolor de cabeza", Emergency.Priority.MEDIUM));
        system.addEmergency(new Emergency(5, "Ambulancia requerida", Emergency.Priority.HIGH));
        
        System.out.println("\nTotal de emergencias: " + system.size());
        system.displayPending();
        
        // Atender emergencias (deberían atenderse por prioridad)
        System.out.println("--- Atendiendo emergencias ---");
        while (!system.isEmpty()) {
            system.attendNext();
        }
        
        System.out.println("\n✓ Demostración completada\n");
    }
}

