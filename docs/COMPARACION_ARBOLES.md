# Comparación: Implementación Manual vs Librerías Nativas (TreeSet/TreeMap)

## Actividad 1: Protocolo Individual - Árboles

### Resumen Ejecutivo

Este documento compara la implementación manual de un Árbol Binario de Búsqueda (ABB) con las librerías nativas de Java `TreeSet` y `TreeMap`, que utilizan árboles rojo-negro balanceados.

---

## 1. Implementación Manual: BinarySearchTree<T>

### Características

- **Estructura**: Árbol Binario de Búsqueda estándar
- **Balanceo**: No automático (puede degenerar en lista enlazada)
- **Algoritmo**: ABB clásico con reglas:
  - Valores menores van al subárbol izquierdo
  - Valores mayores van al subárbol derecho
  - No permite duplicados

### Complejidad Temporal

| Operación | Mejor Caso | Caso Promedio | Peor Caso |
|-----------|------------|---------------|-----------|
| `insert(T value)` | O(log n) | O(log n) | O(n) |
| `search(T value)` | O(log n) | O(log n) | O(n) |
| `delete(T value)` | O(log n) | O(log n) | O(n) |
| `inOrder()` | O(n) | O(n) | O(n) |
| `height()` | O(n) | O(n) | O(n) |
| `isBalanced()` | O(n) | O(n) | O(n) |

**Nota**: El peor caso O(n) ocurre cuando el árbol degenera en una lista enlazada (valores insertados en orden creciente o decreciente).

### Complejidad Espacial

- **Almacenamiento**: O(n) para n nodos
- **Recursión**: O(h) donde h es la altura del árbol
  - Mejor caso: O(log n)
  - Peor caso: O(n)

### Métodos Implementados

#### Métodos Obligatorios
- ✅ `insert(T value)` - Inserta un valor
- ✅ `boolean search(T value)` - Busca un valor
- ✅ `void delete(T value)` - Elimina un valor
- ✅ `List<T> inOrder()` - Recorrido inorden
- ✅ `List<T> preOrder()` - Recorrido preorden
- ✅ `List<T> postOrder()` - Recorrido postorden
- ✅ `List<T> levelOrder()` - Recorrido por niveles
- ✅ `int height()` - Calcula la altura
- ✅ `boolean isBalanced()` - Verifica si está balanceado

#### Métodos Adicionales
- `int size()` - Tamaño del árbol
- `boolean isEmpty()` - Verifica si está vacío
- `void clear()` - Limpia el árbol
- `T getMin()` - Obtiene el valor mínimo
- `T getMax()` - Obtiene el valor máximo
- `String toString()` - Representación visual

---

## 2. Librerías Nativas: TreeSet y TreeMap

### TreeSet<E>

**Propósito**: Conjunto ordenado de elementos únicos

**Estructura**: Árbol rojo-negro balanceado

**Complejidad Garantizada**: O(log n) para todas las operaciones

### TreeMap<K, V>

**Propósito**: Mapa ordenado por clave

**Estructura**: Árbol rojo-negro balanceado

**Complejidad Garantizada**: O(log n) para todas las operaciones

### Características de Árboles Rojo-Negro

- **Balanceo Automático**: Se rebalancea después de cada inserción/eliminación
- **Altura Máxima**: 2 * log₂(n + 1) garantizado
- **Complejidad**: O(log n) en todos los casos
- **Overhead**: Ligeramente mayor uso de memoria (bit para color)

### Operaciones Disponibles

#### TreeSet
```java
// Básicas
boolean add(E e)
boolean remove(Object o)
boolean contains(Object o)
int size()
boolean isEmpty()
void clear()

// Navegación
E first()
E last()
E ceiling(E e)        // Menor elemento >= e
E floor(E e)          // Mayor elemento <= e
E higher(E e)         // Menor elemento > e
E lower(E e)          // Mayor elemento < e

// Rangos
SortedSet<E> headSet(E toElement)
SortedSet<E> tailSet(E fromElement)
SortedSet<E> subSet(E fromElement, E toElement)

// Vistas
NavigableSet<E> descendingSet()
Iterator<E> iterator()
Iterator<E> descendingIterator()
```

#### TreeMap
```java
// Básicas
V put(K key, V value)
V remove(Object key)
V get(Object key)
boolean containsKey(Object key)
boolean containsValue(Object value)
int size()
boolean isEmpty()
void clear()

// Navegación
Map.Entry<K,V> firstEntry()
Map.Entry<K,V> lastEntry()
K firstKey()
K lastKey()
K ceilingKey(K key)
K floorKey(K key)
K higherKey(K key)
K lowerKey(K key)

// Rangos
SortedMap<K,V> headMap(K toKey)
SortedMap<K,V> tailMap(K fromKey)
SortedMap<K,V> subMap(K fromKey, K toKey)

// Vistas
NavigableSet<K> keySet()
Collection<V> values()
Set<Map.Entry<K,V>> entrySet()
NavigableMap<K,V> descendingMap()
```

---

## 3. Comparación Detallada

### Tabla Comparativa

| Característica | ABB Manual | TreeSet/TreeMap |
|----------------|------------|-----------------|
| **Estructura** | ABB simple | Árbol Rojo-Negro |
| **Balanceo** | Manual (no implementado) | Automático |
| **Complejidad inserción** | O(h) - O(n) peor caso | O(log n) garantizado |
| **Complejidad búsqueda** | O(h) - O(n) peor caso | O(log n) garantizado |
| **Complejidad eliminación** | O(h) - O(n) peor caso | O(log n) garantizado |
| **Altura máxima** | O(n) | O(log n) garantizado |
| **Control del código** | Total | Limitado |
| **Optimización** | Básica | Altamente optimizada |
| **Funcionalidades extra** | Básicas | Avanzadas (rangos, navegación) |
| **Uso de memoria** | O(n) | O(n) con overhead menor |
| **Thread-safe** | No | No (sincronización manual) |
| **Documentación** | Propia | Oficial Java |
| **Mantenimiento** | Propio | Oracle/OpenJDK |
| **Tiempo de desarrollo** | Alto | Bajo (solo uso) |
| **Aprendizaje** | Alto valor educativo | Bajo (API surface) |

---

## 4. Ventajas y Desventajas

### Implementación Manual

#### ✅ Ventajas

1. **Control Total**
   - Control completo sobre la implementación
   - Posibilidad de personalización según necesidades específicas
   - Sin limitaciones de API

2. **Aprendizaje**
   - Comprensión profunda de estructuras de datos
   - Entendimiento de algoritmos fundamentales
   - Experiencia en implementación de estructuras complejas

3. **Independencia**
   - Sin dependencias externas
   - No requiere librerías adicionales
   - Portabilidad total

4. **Flexibilidad**
   - Fácil de modificar y extender
   - Posibilidad de agregar funcionalidades específicas
   - Adaptable a casos de uso particulares

#### ❌ Desventajas

1. **Balanceo**
   - No está automáticamente balanceado
   - Puede degenerar en lista enlazada O(n)
   - Requiere implementación manual de balanceo (AVL, Rojo-Negro)

2. **Rendimiento**
   - Complejidad O(n) en peor caso
   - No optimizado por expertos
   - Posibles ineficiencias

3. **Funcionalidades**
   - Funcionalidades básicas solamente
   - Sin rangos, navegación avanzada, vistas
   - Más código para implementar features adicionales

4. **Mantenimiento**
   - Más código que mantener
   - Posibles bugs si no se implementa correctamente
   - Testing y debugging más complejos

5. **Tiempo**
   - Mayor tiempo de desarrollo
   - Reinventar la rueda
   - Menos tiempo para funcionalidades de negocio

### TreeSet/TreeMap (Librerías Nativas)

#### ✅ Ventajas

1. **Rendimiento Garantizado**
   - O(log n) en todos los casos
   - Altamente optimizado por Oracle
   - Probado en producción a gran escala

2. **Balanceo Automático**
   - Árbol rojo-negro automático
   - No puede degenerar
   - Altura máxima garantizada

3. **Funcionalidades Avanzadas**
   - Rangos (headSet, tailSet, subSet)
   - Navegación (ceiling, floor, higher, lower)
   - Vistas (descendingSet, keySet, values, entrySet)
   - Iteradores especializados

4. **Confiabilidad**
   - Probado exhaustivamente
   - Usado en millones de aplicaciones
   - Mantenido por Oracle/OpenJDK
   - Documentación oficial completa

5. **Productividad**
   - Menos código
   - Menos bugs potenciales
   - Más tiempo para funcionalidades de negocio
   - API estándar conocida

6. **Eficiencia**
   - Optimizaciones de bajo nivel
   - Manejo eficiente de memoria
   - Cache-friendly

#### ❌ Desventajas

1. **Control Limitado**
   - Menos control sobre la implementación interna
   - Limitado por la API pública
   - Difícil personalizar comportamiento interno

2. **Overhead de Memoria**
   - Ligeramente mayor (bit para color en rojo-negro)
   - Estructura más compleja

3. **Requisitos**
   - Elementos deben ser `Comparable<T>` o usar `Comparator`
   - No puede usar tipos sin orden natural

4. **Thread-Safety**
   - No es thread-safe
   - Requiere sincronización manual
   - `Collections.synchronizedSortedSet()` para thread-safety

5. **Aprendizaje**
   - Menos valor educativo
   - No se aprende la implementación interna
   - Solo uso de API

---

## 5. Casos de Uso

### Cuándo Usar Implementación Manual

1. **Educación y Aprendizaje**
   - Estudiar estructuras de datos
   - Entender algoritmos fundamentales
   - Práctica de programación

2. **Casos Específicos**
   - Necesidades de personalización extremas
   - Requisitos de memoria muy estrictos
   - Optimizaciones específicas del dominio

3. **Prototipado Rápido**
   - Implementación simple sin balanceo
   - Pruebas de concepto
   - Desarrollo inicial

4. **Sin Dependencias**
   - Entornos con restricciones de librerías
   - Sistemas embebidos
   - Codebases legacy

### Cuándo Usar TreeSet/TreeMap

1. **Producción**
   - Aplicaciones reales
   - Sistemas en producción
   - Cualquier caso donde importa el rendimiento

2. **Ordenamiento y Búsqueda**
   - Necesidad de elementos ordenados
   - Búsquedas frecuentes
   - Rangos y consultas

3. **Conjuntos/Mapeos Ordenados**
   - Mantener elementos únicos ordenados
   - Mapeos ordenados por clave
   - Navegación y rangos

4. **Rendimiento Crítico**
   - Garantía de O(log n)
   - Operaciones frecuentes
   - Datasets grandes

5. **Desarrollo Rápido**
   - Menos código
   - Menos bugs
   - Más productividad

---

## 6. Ejemplos Prácticos

### Ejemplo 1: Sistema de Gestión de Estudiantes

**Requisito**: Mantener estudiantes ordenados por ID, búsqueda rápida, rangos de IDs.

**Solución Recomendada**: `TreeMap<Integer, Student>`
```java
TreeMap<Integer, Student> students = new TreeMap<>();
students.put(1001, new Student("Ana"));
students.put(1003, new Student("Carlos"));
// Búsqueda O(log n)
Student s = students.get(1002);
// Rangos O(log n)
students.subMap(1000, 2000);
```

**Por qué no manual**: Necesita balanceo automático y rangos eficientes.

### Ejemplo 2: Diccionario de Palabras

**Requisito**: Palabras únicas ordenadas alfabéticamente.

**Solución Recomendada**: `TreeSet<String>`
```java
TreeSet<String> dictionary = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
dictionary.add("Apple");
dictionary.add("Banana");
// Orden automático, búsqueda O(log n)
```

**Por qué no manual**: Balanceo automático y ordenamiento garantizado.

### Ejemplo 3: Aprendizaje de Estructuras de Datos

**Requisito**: Entender cómo funcionan los árboles binarios.

**Solución Recomendada**: Implementación manual
```java
BinarySearchTree<Integer> bst = new BinarySearchTree<>();
// Aprender insert, search, delete, recorridos
```

**Por qué manual**: Valor educativo, comprensión profunda.

---

## 7. Conclusiones y Recomendaciones

### Conclusiones Principales

1. **Para Producción**: Siempre usar `TreeSet`/`TreeMap`
   - Rendimiento garantizado O(log n)
   - Balanceo automático
   - Funcionalidades avanzadas
   - Código más limpio y mantenible

2. **Para Aprendizaje**: Implementación manual es valiosa
   - Comprensión profunda de conceptos
   - Habilidades fundamentales
   - Base para estructuras más complejas

3. **Balanceo es Crítico**: Sin balanceo, el ABB puede degenerar
   - Árbol rojo-negro garantiza O(log n)
   - ABB simple puede ser O(n) en peor caso
   - Diferencia significativa en datasets grandes

4. **Funcionalidades Avanzadas**: TreeSet/TreeMap ofrecen mucho más
   - Rangos, navegación, vistas
   - Menos código para escribir
   - Más productividad

### Recomendación Final

**Usar TreeSet/TreeMap en producción** a menos que:
- Se esté aprendiendo estructuras de datos
- Se tenga un caso de uso muy específico que requiera personalización
- Se tenga restricciones que impidan usar librerías estándar

**Implementación manual** es valiosa para:
- Educación y aprendizaje
- Entender conceptos fundamentales
- Casos muy específicos con requisitos únicos

---

## 8. Referencias

- **Java Documentation**: 
  - [TreeSet](https://docs.oracle.com/javase/8/docs/api/java/util/TreeSet.html)
  - [TreeMap](https://docs.oracle.com/javase/8/docs/api/java/util/TreeMap.html)

- **Estructuras de Datos**:
  - Árbol Binario de Búsqueda (BST)
  - Árbol Rojo-Negro (Red-Black Tree)
  - Árbol AVL
  - Árbol Trie
  - Heap (Min/Max)

- **Complejidad Algorítmica**:
  - Big O Notation
  - Análisis de complejidad temporal y espacial

---

**Fecha**: 2024
**Autor**: EstructurasDatosProyecto
**Versión**: 1.0

