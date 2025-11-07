/**
 * Clase genérica Node<T> para representar un nodo en un árbol binario
 * 
 * @param <T> Tipo de dato que debe ser comparable (Comparable<T>)
 */
public class Node<T extends Comparable<T>> {
    private T value;
    private Node<T> left;
    private Node<T> right;
    
    /**
     * Constructor que inicializa un nodo con un valor
     * 
     * @param value Valor a almacenar en el nodo
     */
    public Node(T value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
    
    // Getters y Setters
    public T getValue() {
        return value;
    }
    
    public void setValue(T value) {
        this.value = value;
    }
    
    public Node<T> getLeft() {
        return left;
    }
    
    public void setLeft(Node<T> left) {
        this.left = left;
    }
    
    public Node<T> getRight() {
        return right;
    }
    
    public void setRight(Node<T> right) {
        this.right = right;
    }
    
    /**
     * Verifica si el nodo es una hoja (sin hijos)
     * 
     * @return true si es hoja, false en caso contrario
     */
    public boolean isLeaf() {
        return left == null && right == null;
    }
    
    /**
     * Verifica si el nodo tiene exactamente un hijo
     * 
     * @return true si tiene un solo hijo, false en caso contrario
     */
    public boolean hasOneChild() {
        return (left != null && right == null) || (left == null && right != null);
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
}
