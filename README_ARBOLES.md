# Actividad 1: Protocolo Individual - Árboles

## Descripción

Este proyecto implementa y compara estructuras de datos de árboles:
- **Implementación Manual**: Árbol Binario de Búsqueda (ABB) desde cero
- **Librerías Nativas**: TreeSet y TreeMap de Java (árboles rojo-negro balanceados)

## Estructura del Proyecto

```
src/main/
├── estructuras/
│   ├── Node.java                    # Nodo genérico para árboles
│   └── BinarySearchTree.java        # Implementación manual de ABB
└── logica/
    ├── TreeMain.java                # Clase principal con menú interactivo
    └── TreeSetTreeMapDemo.java      # Demostración de librerías nativas

docs/
└── COMPARACION_ARBOLES.md           # Documentación de comparación detallada
```

## Conceptos Implementados

### 1. Árbol Binario de Búsqueda (ABB) Manual

#### Clase Node<T>
- `T value` - Valor almacenado
- `Node<T> left` - Referencia al hijo izquierdo
- `Node<T> right` - Referencia al hijo derecho

#### Clase BinarySearchTree<T>
**Métodos Obligatorios:**
- ✅ `boolean insert(T value)` - Inserta un valor
- ✅ `boolean search(T value)` - Busca un valor
- ✅ `boolean delete(T value)` - Elimina un valor (opcional, implementado)
- ✅ `List<T> inOrder()` - Recorrido inorden
- ✅ `List<T> preOrder()` - Recorrido preorden
- ✅ `List<T> postOrder()` - Recorrido postorden
- ✅ `List<T> levelOrder()` - Recorrido por niveles
- ✅ `int height()` - Calcula la altura
- ✅ `boolean isBalanced()` - Verifica si está balanceado (opcional, implementado)

**Métodos Adicionales:**
- `int size()` - Tamaño del árbol
- `boolean isEmpty()` - Verifica si está vacío
- `void clear()` - Limpia el árbol
- `T getMin()` - Obtiene el valor mínimo
- `T getMax()` - Obtiene el valor máximo
- `String toString()` - Representación visual

### 2. Librerías Nativas

#### TreeSet<E>
- Conjunto ordenado de elementos únicos
- Árbol rojo-negro balanceado
- Complejidad O(log n) garantizada

#### TreeMap<K, V>
- Mapa ordenado por clave
- Árbol rojo-negro balanceado
- Complejidad O(log n) garantizada

## Cómo Compilar y Ejecutar

### Opción 1: Usando Maven (Recomendado)

```bash
# Compilar el proyecto
mvn compile

# Ejecutar la clase principal de árboles
mvn exec:java -Dexec.mainClass="logica.TreeMain"

# O compilar y ejecutar directamente
cd src/main
javac estructuras/*.java logica/TreeMain.java logica/TreeSetTreeMapDemo.java
java logica.TreeMain
```

### Opción 2: Compilación Manual

```bash
# Desde el directorio raíz del proyecto
cd src/main

# Compilar todas las clases
javac estructuras/Node.java estructuras/BinarySearchTree.java logica/TreeMain.java logica/TreeSetTreeMapDemo.java

# Ejecutar
java logica.TreeMain
```

### Opción 3: Usando IDE

1. Abrir el proyecto en NetBeans, Eclipse, IntelliJ IDEA o VSCode
2. Configurar el proyecto como proyecto Java/Maven
3. Ejecutar `TreeMain.java` desde el IDE

## Uso del Programa

Al ejecutar `TreeMain`, se muestra un menú interactivo con las siguientes opciones:

1. **Demostración ABB Manual** - Operaciones básicas (insert, search, delete)
2. **Recorridos del árbol** - inOrder, preOrder, postOrder, levelOrder
3. **Operaciones avanzadas** - height, isBalanced, min, max
4. **Demostración TreeSet** - Uso de la librería nativa TreeSet
5. **Demostración TreeMap** - Uso de la librería nativa TreeMap
6. **Comparación Manual vs Librerías** - Análisis comparativo
7. **Comparación de Rendimiento** - Pruebas de rendimiento
8. **Ejemplos Prácticos** - Casos de uso reales
9. **Casos de Prueba Completos** - Pruebas exhaustivas

## Características del ABB Manual

### Complejidad Temporal

| Operación | Mejor Caso | Caso Promedio | Peor Caso |
|-----------|------------|---------------|-----------|
| `insert()` | O(log n) | O(log n) | O(n) |
| `search()` | O(log n) | O(log n) | O(n) |
| `delete()` | O(log n) | O(log n) | O(n) |
| `inOrder()` | O(n) | O(n) | O(n) |
| `height()` | O(n) | O(n) | O(n) |
| `isBalanced()` | O(n) | O(n) | O(n) |

**Nota**: El peor caso O(n) ocurre cuando el árbol degenera en una lista enlazada.

### Recorridos Implementados

1. **Inorden (Left, Root, Right)**: Valores ordenados de menor a mayor
2. **Preorden (Root, Left, Right)**: Útil para copiar la estructura
3. **Postorden (Left, Right, Root)**: Útil para eliminar el árbol
4. **Por Niveles (BFS)**: Visita nodos nivel por nivel

## Comparación: Manual vs Librerías

### Ventajas de la Implementación Manual
- ✅ Control total sobre la implementación
- ✅ Aprendizaje de conceptos fundamentales
- ✅ Personalizable según necesidades
- ✅ Sin dependencias externas

### Desventajas de la Implementación Manual
- ❌ No está automáticamente balanceado
- ❌ Complejidad O(n) en peor caso
- ❌ Menos funcionalidades
- ❌ Requiere más código y mantenimiento

### Ventajas de TreeSet/TreeMap
- ✅ Balanceo automático (árbol rojo-negro)
- ✅ Complejidad O(log n) garantizada
- ✅ Funcionalidades avanzadas (rangos, navegación)
- ✅ Altamente optimizado y probado

### Desventajas de TreeSet/TreeMap
- ❌ Menos control sobre implementación
- ❌ Overhead de memoria ligeramente mayor
- ❌ Requiere elementos Comparable

**Recomendación**: Usar TreeSet/TreeMap en producción, implementación manual para aprendizaje.

## Documentación Adicional

Ver `docs/COMPARACION_ARBOLES.md` para un análisis detallado de:
- Comparación exhaustiva de características
- Tablas de complejidad
- Casos de uso recomendados
- Ejemplos prácticos
- Conclusiones y recomendaciones

## Estructuras de Datos de Árboles Estudiadas

1. ✅ **Árbol Binario** - Implementado (Node, BinarySearchTree)
2. ✅ **Árbol Binario de Búsqueda (ABB)** - Implementado manualmente
3. 📚 **AVL** - Estudiado (no implementado en esta actividad)
4. 📚 **Trie** - Estudiado (no implementado en esta actividad)
5. 📚 **Heap (Min/Max)** - Estudiado (no implementado en esta actividad)

## Requisitos de la Actividad

- ✅ Investigación de conceptos fundamentales de árboles
- ✅ Implementación manual de ABB con Node<T> y BinarySearchTree<T>
- ✅ Métodos obligatorios implementados
- ✅ Recorridos implementados (inOrder, preOrder, postOrder, levelOrder)
- ✅ Operaciones avanzadas (height, isBalanced)
- ✅ Uso de librerías nativas (TreeSet, TreeMap)
- ✅ Comparación manual vs librerías
- ✅ Documentación completa

## Autores

Proyecto de Estructuras de Datos - Actividad 1: Árboles

## Licencia

Proyecto académico

