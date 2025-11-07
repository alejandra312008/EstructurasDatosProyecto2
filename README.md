# Proyecto: B�squeda de Rutas en Matriz con Estructuras de Datos Gen�ricas

## Descripci�n
Este proyecto implementa estructuras de datos gen�ricas personalizadas (Stack y Queue) y las integra en un algoritmo de b�squeda de rutas en matrices usando DFS (Depth-First Search) y BFS (Breadth-First Search).

## Estructuras de Datos Implementadas

### 1. StackManual<T> (Pila Gen�rica)
- **Implementaci�n**: Nodos enlazados
- **Complejidad**: O(1) para push, pop, peek
- **M�todos obligatorios**:
  - oid push(T value) - Agrega elemento al tope
  - T pop() - Remueve y retorna elemento del tope
  - T peek() - Retorna elemento del tope sin remover
  - oolean isEmpty() - Verifica si est� vac�a
  - int size() - Retorna n�mero de elementos
  - oid clear() - Vac�a la pila
- **M�todos opcionales**:
  - oolean contains(T value) - Verifica si contiene un elemento
  - T[] toArray() - Convierte a arreglo

### 2. QueueManual<T> (Cola Gen�rica)
- **Implementaci�n**: Arreglo circular redimensionable
- **Complejidad**: O(1) amortizado para enqueue, dequeue, front
- **M�todos obligatorios**:
  - oid enqueue(T value) - Agrega elemento al final
  - T dequeue() - Remueve y retorna elemento del frente
  - T front() - Retorna elemento del frente sin remover
  - oolean isEmpty() - Verifica si est� vac�a
  - int size() - Retorna n�mero de elementos
  - oid clear() - Vac�a la cola
- **M�todos opcionales**:
  - T back() - Retorna elemento del final sin remover
  - oolean contains(T value) - Verifica si contiene un elemento
  - T[] toArray() - Convierte a arreglo

## Integraci�n: B�squeda de Rutas en Matriz

### Algoritmos Implementados
1. **DFS (Depth-First Search)** usando StackManual<Point>
2. **BFS (Breadth-First Search)** usando QueueManual<Point>

### Caracter�sticas
- Busca rutas v�lidas del punto inicial al final
- Evita obst�culos marcados con '#'
- Retorna la ruta encontrada como lista de puntos
- Visualiza la matriz con la ruta marcada

## Archivos del Proyecto

- EmptyStackException.java - Excepci�n para operaciones en pila vac�a
- EmptyQueueException.java - Excepci�n para operaciones en cola vac�a
- Node.java - Nodo gen�rico para listas enlazadas
- StackManual.java - Implementaci�n de pila gen�rica
- QueueManual.java - Implementaci�n de cola gen�rica
- Point.java - Clase para representar coordenadas
- MatrixPathFinder.java - Algoritmos de b�squeda de rutas
- Main.java - Clase principal con pruebas y demostraci�n

## C�mo Compilar y Ejecutar

`ash
# Compilar todos los archivos
javac *.java

# Ejecutar el programa principal
java Main
`

## Casos de Prueba Incluidos

1. **Pruebas de Pila**: Operaciones b�sicas, casos borde, excepciones
2. **Pruebas de Cola**: Operaciones b�sicas, casos borde, excepciones
3. **Integraci�n**: B�squeda de rutas con matrices de ejemplo
4. **Comparaci�n**: DFS vs BFS en la misma matriz

## Requisitos de Calidad Cumplidos

- ? Documentaci�n completa con pre/postcondiciones
- ? Manejo de excepciones personalizadas
- ? Complejidad O(1) para operaciones principales
- ? Invariantes de estructura mantenidas
- ? Pruebas exhaustivas incluidas
- ? Integraci�n pr�ctica demostrada

## Ejemplo de Uso

El programa incluye una matriz de ejemplo:
`
S . # . .
. # . . #
. . . # .
# . # . .
. . . . E
`

Donde:
- S = Punto de inicio
- E = Punto final
- # = Obst�culo
- . = Celda libre
- * = Ruta encontrada (se muestra en la salida)

---

## PARTE B - Implementacin con Libreras Nativas

### Mapeo de Operaciones

| Operacin | Manual | Nativa (ArrayDeque) |
|----------|--------|---------------------|
| **Pila** | | |
| Agregar | `push(T)` | `push(T)` |
| Remover | `pop()` | `pop()` |
| Ver tope | `peek()` | `peek()` |
| **Cola** | | |
| Agregar | `enqueue(T)` | `offer(T)` |
| Remover | `dequeue()` | `poll()` |
| Ver frente | `front()` | `peek()` |

### Anlisis de Complejidad
- **Teorica**: Ambas implementaciones mantienen O(1) amortizado
- **Emprica**: ArrayDeque generalmente ms rpido por optimizaciones del JDK

### Resultados Empricos
El programa incluye mediciones de rendimiento que comparan:
- Tiempo de ejecucin para operaciones masivas (10³–10⁵ elementos)
- Rendimiento en bsqueda de rutas con matrices de diferentes tamaos
- Uso de memoria y correctitud de resultados

### Conclusiones

#### 1. Complejidad Terica
- Ambas implementaciones mantienen O(1) amortizado para operaciones bsicas
- push/pop/enqueue/dequeue en tiempo constante

#### 2. Rendimiento Emprico
- ArrayDeque generalmente ms rpido por optimizaciones del JDK
- Diferencias ms notorias en operaciones masivas
- Implementacin nativa probada y optimizada por Oracle

#### 3. Claridad y Mantenibilidad
- **Código nativo**: ms conciso y legible
- Menos lneas de código, menos bugs potenciales
- Documentacin oficial y comunidad amplia

#### 4. Manejo de Errores
- **Nativa**: excepciones estndar del JDK
- **Manual**: excepciones personalizadas (ms control)

#### 5. Recomendacin para Produccin
- **USAR ArrayDeque** para la mayora de casos
- Implementacin manual solo si necesitas control especfico
- ArrayDeque est probado, optimizado y mantenido por Oracle

### Archivos Adicionales (PARTE B)
- MatrixPathFinderNative.java - Bsqueda de rutas con ArrayDeque
- PerformanceComparator.java - Comparacin de rendimiento

---

## ACTIVIDAD 3: Aplicaciones de Árboles y Grafos

### Descripción
Esta actividad implementa aplicaciones prácticas de árboles y grafos usando estructuras de datos modernas de Java y la librería JGraphT.

### PARTE A - Árboles

#### 1. Heap/PriorityQueue - Sistema de Atención de Emergencias
**Archivo:** `src/main/arboles/EmergencyPriorityQueue.java`

- **Implementación**: Usa `PriorityQueue` (Min-Heap) de Java
- **Aplicación**: Sistema de atención de emergencias médicas
- **Complejidad**: 
  - Insertar: O(log n)
  - Atender siguiente: O(log n)
  - Observar siguiente: O(1)
- **Características**:
  - Ordena emergencias por prioridad (CRITICAL, HIGH, MEDIUM, LOW)
  - En caso de igual prioridad, ordena por tiempo de llegada
  - Simula un sistema real de atención hospitalaria

**Ejemplo de uso:**
```java
EmergencyPriorityQueue system = new EmergencyPriorityQueue();
system.addEmergency(new Emergency(1, "Accidente", Emergency.Priority.CRITICAL));
Emergency next = system.attendNext(); // Atiende la de mayor prioridad
```

#### 2. Trie - Diccionario y Autocompletar
**Archivo:** `src/main/arboles/Trie.java`

- **Implementación**: Árbol de prefijos (Trie) personalizado
- **Aplicación**: Diccionario, búsqueda rápida de palabras, autocompletar
- **Complejidad**:
  - Insertar palabra: O(m) donde m es la longitud de la palabra
  - Buscar palabra: O(m)
  - Autocompletar: O(m + k) donde k es el número de palabras coincidentes
- **Características**:
  - Búsqueda rápida de palabras
  - Autocompletar basado en prefijos
  - Eliminación de palabras
  - Recorrido completo del diccionario

**Ejemplo de uso:**
```java
Trie dictionary = new Trie();
dictionary.insert("casa");
dictionary.insert("casamiento");
boolean exists = dictionary.search("casa"); // true
List<String> suggestions = dictionary.autocomplete("cas"); // ["casa", "casamiento"]
```

#### 3. AVL Tree - Datos Ordenados
**Archivo:** `src/main/arboles/AVLTree.java`

- **Implementación**: Árbol binario de búsqueda auto-balanceado (AVL)
- **Aplicación**: Mantener datos ordenados con búsquedas rápidas
- **Complejidad**:
  - Insertar: O(log n)
  - Buscar: O(log n)
  - Eliminar: O(log n)
  - Recorrido in-order: O(n)
- **Características**:
  - Auto-balanceo automático
  - Mantiene altura logarítmica garantizada
  - Recorridos in-order y pre-order
  - Búsquedas eficientes

**Ejemplo de uso:**
```java
AVLTree tree = new AVLTree();
tree.insert(50, "Ana");
tree.insert(30, "Luis");
String name = tree.search(30); // "Luis"
tree.inOrder(); // Recorre en orden ascendente
```

### PARTE B - Grafos

#### 1. Dijkstra - Ruta Más Corta
**Archivo:** `src/main/grafos/DijkstraShortestPath.java`

- **Implementación**: Algoritmo de Dijkstra usando `PriorityQueue`
- **Aplicación**: Encontrar la ruta más corta en grafos ponderados (mapas, redes, navegación GPS)
- **Complejidad**: O((V + E) log V) donde V es el número de vértices y E el número de aristas
- **Características**:
  - Encuentra el camino más corto desde un origen a todos los nodos
  - Soporta grafos dirigidos y no dirigidos
  - Reconstruye el camino completo
  - Maneja pesos no negativos

**Ejemplo de uso:**
```java
DijkstraShortestPath graph = new DijkstraShortestPath(5);
graph.addUndirectedEdge(0, 1, 4); // Ciudad A -> B: 4km
int[] distances = graph.shortestPath(0); // Distancias desde ciudad 0
PathResult result = graph.shortestPathTo(0, 4); // Camino de 0 a 4
```

#### 2. Detección de Ciclos
**Archivo:** `src/main/grafos/CycleDetection.java`

- **Implementación**: DFS (Depth-First Search) para detectar back edges
- **Aplicación**: Detectar dependencias circulares, deadlocks, validar dependencias de tareas
- **Complejidad**: O(V + E) donde V es el número de vértices y E el número de aristas
- **Características**:
  - Detecta ciclos en grafos dirigidos
  - Encuentra todos los ciclos en el grafo
  - Ordenamiento topológico (si no hay ciclos)
  - Soporte para grafos no dirigidos

**Ejemplo de uso:**
```java
CycleDetection graph = new CycleDetection(4);
graph.addEdge(0, 1);
graph.addEdge(1, 2);
graph.addEdge(2, 0); // Ciclo!
boolean hasCycle = graph.hasCycle(); // true
List<Integer> topoOrder = graph.topologicalSort(); // Lanza excepción si hay ciclos
```

#### 3. Componentes Conexos
**Archivo:** `src/main/grafos/ConnectedComponents.java`

- **Implementación**: DFS y BFS para encontrar componentes conexos
- **Aplicación**: Análisis de redes sociales, detección de grupos, clustering
- **Complejidad**: O(V + E) donde V es el número de vértices y E el número de aristas
- **Características**:
  - Encuentra todos los componentes conexos
  - Verifica si dos nodos están conectados
  - Encuentra el componente más grande
  - Simulación de redes sociales

**Ejemplo de uso:**
```java
ConnectedComponents network = new ConnectedComponents(10);
network.addEdge(0, 1); // Persona 0 es amiga de persona 1
network.addEdge(1, 2);
List<List<Integer>> groups = network.findConnectedComponents(); // Grupos de amigos
boolean connected = network.areConnected(0, 2); // true
```

### Librerías Utilizadas

- **Java Collections Framework**: 
  - `PriorityQueue` - Para heaps y algoritmos de grafos
  - `TreeSet`, `HashMap`, `ArrayList` - Para estructuras auxiliares
- **JGraphT** (opcional, para futuras extensiones):
  - Librería poderosa para trabajar con grafos
  - Versión: 1.5.2

### Estructura del Proyecto

```
src/main/
├── arboles/
│   ├── EmergencyPriorityQueue.java  # Heap/PriorityQueue
│   ├── Trie.java                    # Trie para diccionario
│   └── AVLTree.java                 # Árbol AVL
├── grafos/
│   ├── DijkstraShortestPath.java    # Algoritmo de Dijkstra
│   ├── CycleDetection.java          # Detección de ciclos
│   └── ConnectedComponents.java     # Componentes conexos
└── logica/
    └── TreesAndGraphsMain.java      # Clase principal de demostración
```

### Compilación y Ejecución

#### Con Maven:
```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la demostración
mvn exec:java -Dexec.mainClass="logica.TreesAndGraphsMain"
```

#### Con Java directamente:
```bash
# Compilar (desde la raíz del proyecto)
javac -d build -sourcepath src/main src/main/arboles/*.java src/main/grafos/*.java src/main/logica/TreesAndGraphsMain.java

# Ejecutar
java -cp build logica.TreesAndGraphsMain
```

### Casos de Prueba Incluidos

Cada implementación incluye un método `demonstrate()` que muestra:

1. **EmergencyPriorityQueue**: Simulación de sistema de emergencias con diferentes prioridades
2. **Trie**: Búsqueda de palabras y autocompletar con prefijos
3. **AVLTree**: Inserción, búsqueda, eliminación y recorridos
4. **DijkstraShortestPath**: Encuentra rutas más cortas en un grafo de ciudades
5. **CycleDetection**: Detecta dependencias circulares en sistemas de tareas
6. **ConnectedComponents**: Analiza grupos de amigos en una red social

### Requisitos Cumplidos

- ✅ Implementación de al menos 1 estructura de árbol (implementadas 3)
- ✅ Implementación de al menos 1 algoritmo de grafos (implementados 3)
- ✅ Uso de librerías modernas de Java (PriorityQueue, TreeSet, etc.)
- ✅ Aplicaciones prácticas demostradas
- ✅ Documentación completa con complejidades
- ✅ Ejemplos de uso incluidos
- ✅ Código versionado con Git

### Análisis de Complejidades

| Estructura/Algoritmo | Operación | Complejidad |
|---------------------|-----------|-------------|
| PriorityQueue (Heap) | Insertar | O(log n) |
| PriorityQueue (Heap) | Atender | O(log n) |
| Trie | Insertar | O(m) |
| Trie | Buscar | O(m) |
| Trie | Autocompletar | O(m + k) |
| AVL Tree | Insertar | O(log n) |
| AVL Tree | Buscar | O(log n) |
| AVL Tree | Eliminar | O(log n) |
| Dijkstra | Ruta más corta | O((V + E) log V) |
| Detección de Ciclos | DFS | O(V + E) |
| Componentes Conexos | DFS/BFS | O(V + E) |

Donde:
- **n**: número de elementos
- **m**: longitud de la palabra
- **k**: número de palabras coincidentes
- **V**: número de vértices
- **E**: número de aristas

### Notas Adicionales

- Todas las implementaciones incluyen manejo de casos edge
- El código está documentado con JavaDoc
- Se incluyen ejemplos prácticos para cada estructura
- Las implementaciones son educativas y listas para producción

---

## ACTIVIDAD: Comparación de Rendimiento - Búsqueda y Ordenamiento

### Descripción
Esta actividad compara el rendimiento de diferentes algoritmos de búsqueda y ordenamiento para arreglos y matrices, incluyendo comparaciones con métodos nativos de Java.

### Algoritmos de Ordenamiento Implementados

#### 1. Bubble Sort (Ordenamiento Burbuja)
**Archivo:** `src/main/algoritmos/SortAlgorithms.java`

- **Complejidad**: O(n²) en tiempo, O(1) en espacio
- **Características**: Simple pero lento, solo recomendado para arreglos pequeños
- **Optimización**: Detecta si el arreglo ya está ordenado

#### 2. Insertion Sort (Ordenamiento por Inserción)
**Archivo:** `src/main/algoritmos/SortAlgorithms.java`

- **Complejidad**: O(n²) en el peor caso, O(n) en el mejor caso (ya ordenado)
- **Espacio**: O(1)
- **Características**: Eficiente para arreglos pequeños o casi ordenados

#### 3. Selection Sort (Ordenamiento por Selección)
**Archivo:** `src/main/algoritmos/SortAlgorithms.java`

- **Complejidad**: O(n²) siempre
- **Espacio**: O(1)
- **Características**: Siempre O(n²), no recomendado para arreglos grandes

#### 4. Merge Sort (Ordenamiento por Mezcla)
**Archivo:** `src/main/algoritmos/SortAlgorithms.java`

- **Complejidad**: O(n log n) siempre
- **Espacio**: O(n)
- **Características**: Consistente, estable, usa espacio extra

#### 5. Quick Sort (Ordenamiento Rápido)
**Archivo:** `src/main/algoritmos/SortAlgorithms.java`

- **Complejidad**: O(n log n) en promedio, O(n²) en el peor caso
- **Espacio**: O(log n) debido a la recursión
- **Características**: Muy rápido en la práctica, divide y vencerás

#### 6. Arrays.sort() (Método Nativo de Java)
- **Complejidad**: O(n log n) - usa TimSort (variante optimizada de merge sort)
- **Características**: Optimizado, RECOMENDADO para producción

### Algoritmos de Búsqueda Implementados

#### 1. Linear Search (Búsqueda Lineal)
**Archivo:** `src/main/algoritmos/SearchAlgorithms.java`

- **Complejidad**: O(n) en el peor caso
- **Características**: Funciona en arreglos no ordenados
- **Aplicación**: Útil cuando el arreglo no está ordenado o es pequeño

#### 2. Binary Search (Búsqueda Binaria)
**Archivo:** `src/main/algoritmos/SearchAlgorithms.java`

- **Complejidad**: O(log n)
- **Requisito**: El arreglo debe estar ordenado
- **Características**: Muy eficiente, divide y vencerás
- **Implementaciones**: Iterativa y recursiva

#### 3. Arrays.binarySearch() (Método Nativo de Java)
- **Complejidad**: O(log n)
- **Características**: Optimizado, RECOMENDADO para producción

### Búsqueda y Ordenamiento en Matrices

#### Búsqueda en Matrices
- **Búsqueda Lineal**: O(n * m) donde n es filas y m es columnas
- **Búsqueda Optimizada**: O(n + m) para matrices ordenadas (filas y columnas ordenadas)

#### Ordenamiento en Matrices
- **Por Filas**: Ordena cada fila de la matriz usando el algoritmo seleccionado
- **Por Columnas**: Ordena cada columna de la matriz usando el algoritmo seleccionado

### Comparador de Rendimiento

**Archivo:** `src/main/algoritmos/SearchSortPerformanceComparator.java`

El comparador de rendimiento mide:
- Tiempo de ejecución en nanosegundos y milisegundos
- Correctitud de los resultados (verificación de ordenamiento)
- Comparación entre algoritmos manuales y nativos
- Rendimiento con diferentes tamaños de datos
- Rendimiento en diferentes casos (ordenado, reverso, aleatorio)

### Estructura del Proyecto

```
src/main/
├── algoritmos/
│   ├── SearchAlgorithms.java              # Algoritmos de búsqueda
│   ├── SortAlgorithms.java                # Algoritmos de ordenamiento
│   └── SearchSortPerformanceComparator.java # Comparador de rendimiento
└── logica/
    └── SearchSortPerformanceMain.java     # Clase principal de demostración
```

### Compilación y Ejecución

#### Con Maven:
```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la comparación de rendimiento
mvn exec:java -Dexec.mainClass="logica.SearchSortPerformanceMain"
```

#### Con Java directamente:
```bash
# Compilar (desde la raíz del proyecto)
javac -encoding UTF-8 -d build -cp "src/main" src/main/algoritmos/*.java src/main/logica/SearchSortPerformanceMain.java

# Ejecutar
java -cp build logica.SearchSortPerformanceMain
```

### Casos de Prueba Incluidos

La clase principal incluye:

1. **Ordenamiento de Arreglos**:
   - Arreglo pequeño (100 elementos)
   - Arreglo mediano (1,000 elementos)
   - Arreglo grande (10,000 elementos)
   - Arreglo ya ordenado (mejor caso)
   - Arreglo ordenado en reversa (peor caso)

2. **Búsqueda en Arreglos**:
   - Búsqueda en arreglo ordenado (10,000 elementos)
   - Búsqueda de elemento al inicio
   - Búsqueda de elemento al final
   - Búsqueda de elemento en el medio

3. **Búsqueda en Matrices**:
   - Búsqueda lineal en matriz pequeña (10x10)
   - Búsqueda optimizada en matriz ordenada (20x20)

4. **Ordenamiento de Matrices**:
   - Ordenamiento por filas (matriz 50x50)
   - Ordenamiento por columnas (matriz 50x50)

### Resultados Esperados

#### Algoritmos de Ordenamiento (tiempo relativo):
1. **Más rápido**: Arrays.sort() y Quick Sort (para datos aleatorios)
2. **Consistente**: Merge Sort (siempre O(n log n))
3. **Para datos casi ordenados**: Insertion Sort
4. **Más lento**: Bubble Sort y Selection Sort

#### Algoritmos de Búsqueda (tiempo relativo):
1. **Más rápido**: Binary Search y Arrays.binarySearch() (O(log n))
2. **Más lento**: Linear Search (O(n))

### Análisis de Complejidades

| Algoritmo | Mejor Caso | Caso Promedio | Peor Caso | Espacio |
|-----------|-----------|---------------|-----------|---------|
| **Ordenamiento** | | | | |
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) |
| Arrays.sort() | O(n) | O(n log n) | O(n log n) | O(n) |
| **Búsqueda** | | | | |
| Linear Search | O(1) | O(n) | O(n) | O(1) |
| Binary Search | O(1) | O(log n) | O(log n) | O(1) |
| Arrays.binarySearch() | O(1) | O(log n) | O(log n) | O(1) |

### Conclusiones y Recomendaciones

1. **Para Producción**:
   - ✅ Usar `Arrays.sort()` para ordenamiento
   - ✅ Usar `Arrays.binarySearch()` para búsqueda
   - ✅ Estos métodos están altamente optimizados

2. **Para Aprendizaje**:
   - ✅ Implementar Merge Sort y Quick Sort
   - ✅ Entender Binary Search
   - ✅ Comparar complejidades teóricas vs. rendimiento real

3. **Cuándo Usar Cada Algoritmo**:
   - **Bubble/Insertion/Selection**: Solo para arreglos muy pequeños (< 50 elementos)
   - **Merge Sort**: Cuando necesitas estabilidad y consistencia
   - **Quick Sort**: Cuando necesitas velocidad en datos aleatorios
   - **Binary Search**: Siempre que el arreglo esté ordenado
   - **Linear Search**: Solo si el arreglo no está ordenado y es pequeño

### Notas Adicionales

- Todas las implementaciones incluyen manejo de casos edge
- El código está documentado con JavaDoc
- Se incluyen mediciones de tiempo precisas (nanosegundos)
- Las comparaciones incluyen verificación de correctitud
- Los resultados pueden variar según el hardware y JVM
