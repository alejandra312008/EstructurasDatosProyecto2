import java.util.*;

/**
 * Implementación manual de un Árbol Binario de Búsqueda (ABB)
 * 
 * Características:
 * - Para cada nodo, todos los valores en el subárbol izquierdo son menores
 * - Para cada nodo, todos los valores en el subárbol derecho son mayores
 * - No permite valores duplicados
 * 
 * @param <T> Tipo de dato que debe ser comparable (Comparable<T>)
 */
public class BinarySearchTree<T extends Comparable<T>> {
    private Node<T> root;
    private int size;
    
    /**
     * Constructor que inicializa un ABB vacío
     */
    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }
    
    /**
     * Inserta un nuevo valor en el árbol
     * Complejidad: O(h) donde h es la altura del árbol
     * - Mejor caso (árbol balanceado): O(log n)
     * - Peor caso (árbol degenerado): O(n)
     * 
     * @param value Valor a insertar
     * @return true si se insertó correctamente, false si el valor ya existe
     */
    public boolean insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("No se pueden insertar valores null");
        }
        
        if (root == null) {
            root = new Node<>(value);
            size++;
            return true;
        }
        
        return insertRecursive(root, value);
    }
    
    /**
     * Método auxiliar recursivo para insertar un valor
     * 
     * @param node Nodo actual en la recursión
     * @param value Valor a insertar
     * @return true si se insertó, false si ya existe
     */
    private boolean insertRecursive(Node<T> node, T value) {
        int comparison = value.compareTo(node.getValue());
        
        if (comparison < 0) {
            // Valor menor, ir al subárbol izquierdo
            if (node.getLeft() == null) {
                node.setLeft(new Node<>(value));
                size++;
                return true;
            } else {
                return insertRecursive(node.getLeft(), value);
            }
        } else if (comparison > 0) {
            // Valor mayor, ir al subárbol derecho
            if (node.getRight() == null) {
                node.setRight(new Node<>(value));
                size++;
                return true;
            } else {
                return insertRecursive(node.getRight(), value);
            }
        } else {
            // Valor duplicado
            return false;
        }
    }
    
    /**
     * Busca un valor en el árbol
     * Complejidad: O(h) donde h es la altura del árbol
     * - Mejor caso (árbol balanceado): O(log n)
     * - Peor caso (árbol degenerado): O(n)
     * 
     * @param value Valor a buscar
     * @return true si se encuentra, false en caso contrario
     */
    public boolean search(T value) {
        if (value == null || root == null) {
            return false;
        }
        return searchRecursive(root, value);
    }
    
    /**
     * Método auxiliar recursivo para buscar un valor
     * 
     * @param node Nodo actual en la recursión
     * @param value Valor a buscar
     * @return true si se encuentra, false en caso contrario
     */
    private boolean searchRecursive(Node<T> node, T value) {
        if (node == null) {
            return false;
        }
        
        int comparison = value.compareTo(node.getValue());
        
        if (comparison == 0) {
            return true;
        } else if (comparison < 0) {
            return searchRecursive(node.getLeft(), value);
        } else {
            return searchRecursive(node.getRight(), value);
        }
    }
    
    /**
     * Elimina un valor del árbol
     * Complejidad: O(h) donde h es la altura del árbol
     * 
     * @param value Valor a eliminar
     * @return true si se eliminó correctamente, false si no se encontró
     */
    public boolean delete(T value) {
        if (value == null || root == null) {
            return false;
        }
        
        if (search(value)) {
            root = deleteRecursive(root, value);
            size--;
            return true;
        }
        return false;
    }
    
    /**
     * Método auxiliar recursivo para eliminar un valor
     * 
     * @param node Nodo actual en la recursión
     * @param value Valor a eliminar
     * @return Nuevo nodo raíz del subárbol después de la eliminación
     */
    private Node<T> deleteRecursive(Node<T> node, T value) {
        if (node == null) {
            return null;
        }
        
        int comparison = value.compareTo(node.getValue());
        
        if (comparison < 0) {
            node.setLeft(deleteRecursive(node.getLeft(), value));
        } else if (comparison > 0) {
            node.setRight(deleteRecursive(node.getRight(), value));
        } else {
            // Nodo a eliminar encontrado
            if (node.isLeaf()) {
                // Caso 1: Nodo hoja
                return null;
            } else if (node.hasOneChild()) {
                // Caso 2: Nodo con un solo hijo
                return (node.getLeft() != null) ? node.getLeft() : node.getRight();
            } else {
                // Caso 3: Nodo con dos hijos
                // Encontrar el sucesor inorden (menor valor en el subárbol derecho)
                Node<T> successor = findMin(node.getRight());
                node.setValue(successor.getValue());
                node.setRight(deleteRecursive(node.getRight(), successor.getValue()));
            }
        }
        
        return node;
    }
    
    /**
     * Encuentra el nodo con el valor mínimo en un subárbol
     * 
     * @param node Nodo raíz del subárbol
     * @return Nodo con el valor mínimo
     */
    private Node<T> findMin(Node<T> node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }
    
    /**
     * Recorrido Inorden (Left, Root, Right)
     * Resultado: valores ordenados de menor a mayor
     * 
     * @return Lista con los valores en orden inorden
     */
    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrderRecursive(root, result);
        return result;
    }
    
    private void inOrderRecursive(Node<T> node, List<T> result) {
        if (node != null) {
            inOrderRecursive(node.getLeft(), result);
            result.add(node.getValue());
            inOrderRecursive(node.getRight(), result);
        }
    }
    
    /**
     * Recorrido Preorden (Root, Left, Right)
     * Útil para copiar la estructura del árbol
     * 
     * @return Lista con los valores en orden preorden
     */
    public List<T> preOrder() {
        List<T> result = new ArrayList<>();
        preOrderRecursive(root, result);
        return result;
    }
    
    private void preOrderRecursive(Node<T> node, List<T> result) {
        if (node != null) {
            result.add(node.getValue());
            preOrderRecursive(node.getLeft(), result);
            preOrderRecursive(node.getRight(), result);
        }
    }
    
    /**
     * Recorrido Postorden (Left, Right, Root)
     * Útil para eliminar el árbol o evaluar expresiones
     * 
     * @return Lista con los valores en orden postorden
     */
    public List<T> postOrder() {
        List<T> result = new ArrayList<>();
        postOrderRecursive(root, result);
        return result;
    }
    
    private void postOrderRecursive(Node<T> node, List<T> result) {
        if (node != null) {
            postOrderRecursive(node.getLeft(), result);
            postOrderRecursive(node.getRight(), result);
            result.add(node.getValue());
        }
    }
    
    /**
     * Recorrido por Niveles (Level Order / BFS)
     * Visita los nodos nivel por nivel de arriba hacia abajo
     * 
     * @return Lista con los valores en orden por niveles
     */
    public List<T> levelOrder() {
        List<T> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        
        Queue<Node<T>> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            Node<T> current = queue.poll();
            result.add(current.getValue());
            
            if (current.getLeft() != null) {
                queue.offer(current.getLeft());
            }
            if (current.getRight() != null) {
                queue.offer(current.getRight());
            }
        }
        
        return result;
    }
    
    /**
     * Calcula la altura del árbol
     * Complejidad: O(n) donde n es el número de nodos
     * 
     * @return Altura del árbol (-1 si está vacío, 0 si solo tiene raíz)
     */
    public int height() {
        return heightRecursive(root);
    }
    
    private int heightRecursive(Node<T> node) {
        if (node == null) {
            return -1;
        }
        
        int leftHeight = heightRecursive(node.getLeft());
        int rightHeight = heightRecursive(node.getRight());
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    /**
     * Verifica si el árbol está balanceado
     * Un árbol está balanceado si la diferencia de altura entre
     * los subárboles izquierdo y derecho de cualquier nodo es como máximo 1
     * 
     * Complejidad: O(n)
     * 
     * @return true si el árbol está balanceado, false en caso contrario
     */
    public boolean isBalanced() {
        return isBalancedRecursive(root) != -1;
    }
    
    /**
     * Método auxiliar que retorna la altura si está balanceado, -1 si no lo está
     * 
     * @param node Nodo actual
     * @return Altura si está balanceado, -1 si no lo está
     */
    private int isBalancedRecursive(Node<T> node) {
        if (node == null) {
            return 0;
        }
        
        int leftHeight = isBalancedRecursive(node.getLeft());
        if (leftHeight == -1) {
            return -1;
        }
        
        int rightHeight = isBalancedRecursive(node.getRight());
        if (rightHeight == -1) {
            return -1;
        }
        
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    /**
     * Obtiene el tamaño del árbol (número de nodos)
     * 
     * @return Número de nodos en el árbol
     */
    public int size() {
        return size;
    }
    
    /**
     * Verifica si el árbol está vacío
     * 
     * @return true si está vacío, false en caso contrario
     */
    public boolean isEmpty() {
        return root == null;
    }
    
    /**
     * Limpia el árbol, eliminando todos los nodos
     */
    public void clear() {
        root = null;
        size = 0;
    }
    
    /**
     * Obtiene el valor mínimo en el árbol
     * 
     * @return Valor mínimo o null si el árbol está vacío
     */
    public T getMin() {
        if (root == null) {
            return null;
        }
        Node<T> current = root;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current.getValue();
    }
    
    /**
     * Obtiene el valor máximo en el árbol
     * 
     * @return Valor máximo o null si el árbol está vacío
     */
    public T getMax() {
        if (root == null) {
            return null;
        }
        Node<T> current = root;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current.getValue();
    }
    
    /**
     * Retorna una representación visual del árbol
     * 
     * @return String con la representación del árbol
     */
    @Override
    public String toString() {
        if (root == null) {
            return "Árbol vacío";
        }
        return toStringRecursive(root, "", true);
    }
    
    private String toStringRecursive(Node<T> node, String prefix, boolean isLast) {
        StringBuilder sb = new StringBuilder();
        sb.append(prefix);
        sb.append(isLast ? "└── " : "├── ");
        sb.append(node.getValue());
        sb.append("\n");
        
        String newPrefix = prefix + (isLast ? "    " : "│   ");
        
        if (node.getLeft() != null || node.getRight() != null) {
            if (node.getRight() != null) {
                sb.append(toStringRecursive(node.getRight(), newPrefix, node.getLeft() == null));
            }
            if (node.getLeft() != null) {
                sb.append(toStringRecursive(node.getLeft(), newPrefix, true));
            }
        }
        
        return sb.toString();
    }
}

