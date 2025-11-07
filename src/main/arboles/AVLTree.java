package arboles;

/**
 * PARTE A - Árboles: AVL Tree para mantener datos ordenados con búsquedas rápidas
 * 
 * Un árbol AVL es un árbol binario de búsqueda auto-balanceado.
 * Garantiza que la diferencia de altura entre subárboles izquierdo y derecho
 * nunca sea mayor que 1, manteniendo búsquedas en O(log n).
 * 
 * Complejidades:
 * - Insertar: O(log n)
 * - Buscar: O(log n)
 * - Eliminar: O(log n)
 * - Recorrido in-order: O(n)
 */
public class AVLTree {
    
    /**
     * Nodo del árbol AVL
     */
    private static class AVLNode {
        int key;
        String value;
        AVLNode left;
        AVLNode right;
        int height;
        
        public AVLNode(int key, String value) {
            this.key = key;
            this.value = value;
            this.left = null;
            this.right = null;
            this.height = 1;
        }
    }
    
    private AVLNode root;
    private int size;
    
    public AVLTree() {
        this.root = null;
        this.size = 0;
    }
    
    /**
     * Obtiene la altura de un nodo
     */
    private int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }
    
    /**
     * Calcula el factor de balance (diferencia de alturas)
     */
    private int getBalance(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }
    
    /**
     * Rotación simple a la derecha
     */
    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;
        
        // Realizar rotación
        x.right = y;
        y.left = T2;
        
        // Actualizar alturas
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        
        return x;
    }
    
    /**
     * Rotación simple a la izquierda
     */
    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;
        
        // Realizar rotación
        y.left = x;
        x.right = T2;
        
        // Actualizar alturas
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        
        return y;
    }
    
    /**
     * Inserta un elemento en el árbol AVL
     * Complejidad: O(log n)
     */
    public void insert(int key, String value) {
        root = insertHelper(root, key, value);
        size++;
    }
    
    private AVLNode insertHelper(AVLNode node, int key, String value) {
        // 1. Inserción estándar de BST
        if (node == null) {
            return new AVLNode(key, value);
        }
        
        if (key < node.key) {
            node.left = insertHelper(node.left, key, value);
        } else if (key > node.key) {
            node.right = insertHelper(node.right, key, value);
        } else {
            // Clave duplicada, actualizar valor
            node.value = value;
            size--; // No incrementar tamaño
            return node;
        }
        
        // 2. Actualizar altura del nodo ancestro
        node.height = 1 + Math.max(height(node.left), height(node.right));
        
        // 3. Obtener factor de balance
        int balance = getBalance(node);
        
        // 4. Si el nodo está desbalanceado, hay 4 casos
        
        // Caso Left Left
        if (balance > 1 && key < node.left.key) {
            return rightRotate(node);
        }
        
        // Caso Right Right
        if (balance < -1 && key > node.right.key) {
            return leftRotate(node);
        }
        
        // Caso Left Right
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        
        // Caso Right Left
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        
        return node;
    }
    
    /**
     * Busca un elemento en el árbol
     * Complejidad: O(log n)
     */
    public String search(int key) {
        AVLNode node = searchHelper(root, key);
        return node == null ? null : node.value;
    }
    
    private AVLNode searchHelper(AVLNode node, int key) {
        if (node == null || node.key == key) {
            return node;
        }
        
        if (key < node.key) {
            return searchHelper(node.left, key);
        } else {
            return searchHelper(node.right, key);
        }
    }
    
    /**
     * Elimina un elemento del árbol
     * Complejidad: O(log n)
     */
    public boolean delete(int key) {
        int oldSize = size;
        root = deleteHelper(root, key);
        return size < oldSize;
    }
    
    private AVLNode deleteHelper(AVLNode node, int key) {
        // 1. Inserción estándar de BST
        if (node == null) {
            return node;
        }
        
        if (key < node.key) {
            node.left = deleteHelper(node.left, key);
        } else if (key > node.key) {
            node.right = deleteHelper(node.right, key);
        } else {
            // Nodo a eliminar encontrado
            size--;
            
            // Nodo con un hijo o sin hijos
            if (node.left == null || node.right == null) {
                AVLNode temp = (node.left != null) ? node.left : node.right;
                
                if (temp == null) {
                    temp = node;
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                // Nodo con dos hijos: obtener el sucesor in-order (mínimo en subárbol derecho)
                AVLNode temp = minValueNode(node.right);
                node.key = temp.key;
                node.value = temp.value;
                node.right = deleteHelper(node.right, temp.key);
            }
        }
        
        if (node == null) {
            return node;
        }
        
        // 2. Actualizar altura
        node.height = 1 + Math.max(height(node.left), height(node.right));
        
        // 3. Obtener factor de balance
        int balance = getBalance(node);
        
        // 4. Rebalancear si es necesario
        
        // Left Left
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }
        
        // Left Right
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        
        // Right Right
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }
        
        // Right Left
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        
        return node;
    }
    
    /**
     * Encuentra el nodo con el valor mínimo
     */
    private AVLNode minValueNode(AVLNode node) {
        AVLNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
    
    /**
     * Recorrido in-order (orden ascendente)
     * Complejidad: O(n)
     */
    public void inOrder() {
        System.out.print("In-order: ");
        inOrderHelper(root);
        System.out.println();
    }
    
    private void inOrderHelper(AVLNode node) {
        if (node != null) {
            inOrderHelper(node.left);
            System.out.print(node.key + "(" + node.value + ") ");
            inOrderHelper(node.right);
        }
    }
    
    /**
     * Recorrido pre-order
     */
    public void preOrder() {
        System.out.print("Pre-order: ");
        preOrderHelper(root);
        System.out.println();
    }
    
    private void preOrderHelper(AVLNode node) {
        if (node != null) {
            System.out.print(node.key + "(" + node.value + ") ");
            preOrderHelper(node.left);
            preOrderHelper(node.right);
        }
    }
    
    /**
     * Verifica si el árbol está vacío
     */
    public boolean isEmpty() {
        return root == null;
    }
    
    /**
     * Retorna el número de elementos
     */
    public int size() {
        return size;
    }
    
    /**
     * Retorna la altura del árbol
     */
    public int height() {
        return height(root);
    }
    
    /**
     * Demostración del árbol AVL
     */
    public static void demonstrate() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN: Árbol AVL - Mantenimiento de Datos Ordenados");
        System.out.println("=".repeat(70));
        
        AVLTree tree = new AVLTree();
        
        // Insertar elementos (simulando IDs de estudiantes con nombres)
        System.out.println("Insertando elementos...");
        tree.insert(50, "Ana");
        tree.insert(30, "Luis");
        tree.insert(70, "María");
        tree.insert(20, "Pedro");
        tree.insert(40, "Sofia");
        tree.insert(60, "Carlos");
        tree.insert(80, "Laura");
        tree.insert(10, "Juan");
        tree.insert(25, "Elena");
        
        System.out.println("✓ Total de elementos: " + tree.size());
        System.out.println("✓ Altura del árbol: " + tree.height());
        
        // Recorridos
        System.out.println("\n--- Recorridos ---");
        tree.inOrder();
        tree.preOrder();
        
        // Búsquedas
        System.out.println("\n--- Búsquedas ---");
        System.out.println("Buscar clave 30: " + tree.search(30));
        System.out.println("Buscar clave 45: " + tree.search(45));
        System.out.println("Buscar clave 70: " + tree.search(70));
        
        // Eliminaciones
        System.out.println("\n--- Eliminaciones ---");
        System.out.println("Eliminar clave 20: " + tree.delete(20));
        System.out.println("Eliminar clave 100: " + tree.delete(100));
        System.out.println("Total después de eliminar: " + tree.size());
        tree.inOrder();
        
        System.out.println("\n✓ Demostración completada\n");
    }
}

