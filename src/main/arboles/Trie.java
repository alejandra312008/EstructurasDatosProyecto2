package arboles;

import java.util.*;

/**
 * PARTE A - Árboles: Trie para búsqueda rápida de palabras
 * Implementación de un Trie (árbol de prefijos) para diccionario y autocompletar
 * 
 * Complejidades:
 * - Insertar palabra: O(m) donde m es la longitud de la palabra
 * - Buscar palabra: O(m)
 * - Autocompletar: O(m + k) donde k es el número de palabras que coinciden
 */
public class Trie {
    
    /**
     * Nodo interno del Trie
     */
    private static class TrieNode {
        private final Map<Character, TrieNode> children;
        private boolean isEndOfWord;
        private String word; // Para almacenar la palabra completa en el nodo final
        
        public TrieNode() {
            this.children = new HashMap<>();
            this.isEndOfWord = false;
            this.word = null;
        }
    }
    
    private final TrieNode root;
    private int wordCount;
    
    public Trie() {
        this.root = new TrieNode();
        this.wordCount = 0;
    }
    
    /**
     * Inserta una palabra en el Trie
     * Complejidad: O(m) donde m es la longitud de la palabra
     */
    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }
        
        TrieNode current = root;
        String lowerWord = word.toLowerCase();
        
        for (char ch : lowerWord.toCharArray()) {
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }
        
        if (!current.isEndOfWord) {
            current.isEndOfWord = true;
            current.word = word; // Guardar la palabra original (con mayúsculas)
            wordCount++;
        }
    }
    
    /**
     * Busca si una palabra existe en el Trie
     * Complejidad: O(m) donde m es la longitud de la palabra
     */
    public boolean search(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        
        TrieNode node = findNode(word.toLowerCase());
        return node != null && node.isEndOfWord;
    }
    
    /**
     * Verifica si existe algún prefijo en el Trie
     * Complejidad: O(m)
     */
    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return false;
        }
        return findNode(prefix.toLowerCase()) != null;
    }
    
    /**
     * Encuentra el nodo correspondiente a un prefijo
     */
    private TrieNode findNode(String prefix) {
        TrieNode current = root;
        for (char ch : prefix.toCharArray()) {
            if (!current.children.containsKey(ch)) {
                return null;
            }
            current = current.children.get(ch);
        }
        return current;
    }
    
    /**
     * Autocompletar: retorna todas las palabras que comienzan con el prefijo dado
     * Complejidad: O(m + k) donde m es la longitud del prefijo y k el número de palabras
     */
    public List<String> autocomplete(String prefix) {
        List<String> results = new ArrayList<>();
        if (prefix == null || prefix.isEmpty()) {
            return results;
        }
        
        TrieNode node = findNode(prefix.toLowerCase());
        if (node != null) {
            collectWords(node, results);
        }
        
        return results;
    }
    
    /**
     * Recorre el Trie desde un nodo y recolecta todas las palabras
     */
    private void collectWords(TrieNode node, List<String> results) {
        if (node.isEndOfWord && node.word != null) {
            results.add(node.word);
        }
        
        for (TrieNode child : node.children.values()) {
            collectWords(child, results);
        }
    }
    
    /**
     * Retorna todas las palabras en el Trie
     */
    public List<String> getAllWords() {
        List<String> words = new ArrayList<>();
        collectWords(root, words);
        return words;
    }
    
    /**
     * Retorna el número de palabras en el Trie
     */
    public int size() {
        return wordCount;
    }
    
    /**
     * Verifica si el Trie está vacío
     */
    public boolean isEmpty() {
        return wordCount == 0;
    }
    
    /**
     * Elimina una palabra del Trie
     * Complejidad: O(m)
     */
    public boolean delete(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        return deleteHelper(root, word.toLowerCase(), 0);
    }
    
    private boolean deleteHelper(TrieNode node, String word, int index) {
        if (index == word.length()) {
            if (!node.isEndOfWord) {
                return false;
            }
            node.isEndOfWord = false;
            node.word = null;
            wordCount--;
            return node.children.isEmpty();
        }
        
        char ch = word.charAt(index);
        TrieNode child = node.children.get(ch);
        if (child == null) {
            return false;
        }
        
        boolean shouldDeleteChild = deleteHelper(child, word, index + 1);
        
        if (shouldDeleteChild) {
            node.children.remove(ch);
            return node.children.isEmpty() && !node.isEndOfWord;
        }
        
        return false;
    }
    
    /**
     * Demostración del Trie
     */
    public static void demonstrate() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMOSTRACIÓN: Trie - Diccionario y Autocompletar");
        System.out.println("=".repeat(70));
        
        Trie dictionary = new Trie();
        
        // Insertar palabras comunes
        String[] words = {
            "casa", "casar", "casamiento", "casado",
            "perro", "perro", "perrito", "perros",
            "gato", "gatos", "gatito",
            "árbol", "arboleda", "arbóreo",
            "programar", "programa", "programación", "programador"
        };
        
        System.out.println("Insertando palabras en el diccionario...");
        for (String word : words) {
            dictionary.insert(word);
        }
        System.out.println("✓ Total de palabras insertadas: " + dictionary.size());
        
        // Búsqueda de palabras
        System.out.println("\n--- Búsqueda de palabras ---");
        System.out.println("¿Existe 'casa'? " + dictionary.search("casa"));
        System.out.println("¿Existe 'casita'? " + dictionary.search("casita"));
        System.out.println("¿Existe 'perro'? " + dictionary.search("perro"));
        
        // Autocompletar
        System.out.println("\n--- Autocompletar ---");
        String[] prefixes = {"cas", "per", "pro", "gat", "arb"};
        for (String prefix : prefixes) {
            List<String> suggestions = dictionary.autocomplete(prefix);
            System.out.println("Prefijo '" + prefix + "': " + suggestions);
        }
        
        // Verificar prefijos
        System.out.println("\n--- Verificación de prefijos ---");
        System.out.println("¿Existe prefijo 'pro'? " + dictionary.startsWith("pro"));
        System.out.println("¿Existe prefijo 'xyz'? " + dictionary.startsWith("xyz"));
        
        System.out.println("\n✓ Demostración completada\n");
    }
}

