# PARTE A — Selección y Modelado con Colecciones Modernas

## Mapeo de Entidades a Colecciones

| Entidad / Estructura | Colección Elegida | Alternativas Consideradas | Justificación Técnica |
|---------------------|-------------------|---------------------------|----------------------|
| **Rutas encontradas** | `ArrayList<List<Point>>` | `LinkedList<List<Point>>` | Acceso aleatorio rápido O(1) para obtener rutas por índice. Se necesitan operaciones de búsqueda y ordenación sobre las rutas. |
| **Celdas visitadas** | `HashSet<Point>` | `TreeSet<Point>`, `LinkedHashSet<Point>` | Búsqueda de existencia O(1) amortizado. No necesitamos orden, solo verificar si una celda ya fue visitada. |
| **Índice de puntos** | `HashMap<String, Point>` | `TreeMap<String, Point>`, `LinkedHashMap<String, Point>` | Acceso O(1) por clave (coordenadas "row,col"). No necesitamos orden, solo búsqueda rápida. |
| **Conteo de visitas** | `HashMap<Point, Integer>` | `TreeMap<Point, Integer>` | Búsqueda y actualización O(1) para contar cuántas veces se visitó cada punto. |
| **Agrupación por longitud** | `LinkedHashMap<Integer, List<Point>>` | `HashMap<Integer, List<Point>>`, `TreeMap<Integer, List<Point>>` | Mantiene orden de inserción útil para mostrar estadísticas. Agrupación rápida O(1). |
| **Cola BFS** | `LinkedList<List<Point>>` | `ArrayDeque<List<Point>>` | Operaciones add/poll en extremos son O(1). LinkedList es adecuada para colas. |

## Justificación Detallada por Categoría

### 1. Lista/Vector: `ArrayList` vs `LinkedList`

**Elegido: `ArrayList<List<Point>>` para almacenar rutas**

- **ArrayList**: ✅ Acceso aleatorio O(1), iteración rápida, mejor uso de memoria (cache locality)
- **LinkedList**: Útil solo si hay muchas inserciones/eliminaciones en el medio

**Justificación**: Las rutas se agregan al final y luego se acceden aleatoriamente para ordenar, filtrar, transformar. No hay eliminaciones frecuentes en el medio.

**Ejemplo de uso**:
```java
List<List<Point>> allPaths = new ArrayList<>();  // Almacena todas las rutas
allPaths.add(path);                              // O(1) al final
List<Point> firstPath = allPaths.get(0);         // O(1) acceso aleatorio
```

### 2. Set/Conjunto: `HashSet` vs `TreeSet` vs `LinkedHashSet`

**Elegido: `HashSet<Point>` para celdas visitadas**

- **HashSet**: ✅ O(1) búsqueda de existencia, mejor rendimiento
- **TreeSet**: O(log n) pero ordenado, innecesario aquí
- **LinkedHashSet**: Mantiene orden de inserción, pero no lo necesitamos

**Justificación**: Solo necesitamos verificar si una celda ya fue visitada rápidamente. No necesitamos orden.

**Ejemplo de uso**:
```java
Set<Point> visitedCells = new HashSet<>();       // Celdas visitadas
visitedCells.add(new Point(1, 2));               // O(1) inserción
boolean visited = visitedCells.contains(point);  // O(1) búsqueda
```

### 3. Map/Diccionario: `HashMap` vs `TreeMap` vs `LinkedHashMap`

**Elegido: `HashMap<String, Point>` para índice de puntos**

- **HashMap**: ✅ O(1) inserción y lookup, mejor rendimiento
- **TreeMap**: O(log n) pero ordenado, innecesario
- **LinkedHashMap**: Mantiene orden de inserción, útil solo para LRU cache

**Justificación**: El índice se usa para búsqueda rápida O(1) por coordenadas. No necesitamos orden.

**Elegido: `LinkedHashMap<Integer, List<Point>>` para agrupación por longitud**

- **LinkedHashMap**: ✅ Mantiene orden de inserción para estadísticas
- **HashMap**: Más rápido pero sin orden
- **TreeMap**: Ordenado pero O(log n)

**Justificación**: Al agrupar rutas por longitud, queremos mantener el orden natural para mostrar estadísticas ordenadas.

**Ejemplos de uso**:
```java
// Índice O(1)
Map<String, Point> pointIndex = new HashMap<>();
pointIndex.put("2,3", new Point(2, 3));
Point found = pointIndex.get("2,3");             // O(1) lookup

// Agrupación con orden
Map<Integer, List<Point>> pathsByLength = new LinkedHashMap<>();
pathsByLength.put(5, path1);                     // Mantiene orden
```

## Comparación de Complejidad Temporal

| Operación | ArrayList | LinkedList | HashSet | TreeSet | HashMap | TreeMap |
|-----------|-----------|------------|---------|---------|---------|---------|
| **Inserción al final** | O(1)* | O(1) | O(1)* | O(log n) | O(1)* | O(log n) |
| **Inserción al inicio** | O(n) | O(1) | - | - | - | - |
| **Búsqueda por valor** | O(n) | O(n) | O(1)* | O(log n) | - | - |
| **Lookup por clave** | - | - | - | - | O(1)* | O(log n) |
| **Acceso aleatorio** | O(1) | O(n) | - | - | - | - |
| **Ordenación** | O(n log n) | O(n log n) | - | Ya ordenado | - | Ya ordenado |

*Amortizado

## Decisión Final por Patrón de Acceso

| Patrón de Acceso | Colección Elegida | Razón |
|------------------|-------------------|-------|
| **Lectura intensiva** | ArrayList, HashSet, HashMap | Acceso O(1) |
| **Búsqueda de existencia** | HashSet | O(1) vs O(n) en List |
| **Indexado por clave** | HashMap | Acceso O(1) por clave |
| **Agrupación con orden** | LinkedHashMap | Orden de inserción útil |
| **Rutas ordenadas** | ArrayList + Stream.sorted() | Ordenación bajo demanda |

## Resumen Ejecutivo

Para el problema de búsqueda de rutas en matriz:
- ✅ **ArrayList** para secuencias ordenadas que se acceden aleatoriamente
- ✅ **HashSet** para verificación rápida de unicidad (celdas visitadas)
- ✅ **HashMap** para indexación O(1) por coordenadas
- ✅ **LinkedHashMap** para agrupaciones donde el orden importa
- ✅ **Stream API** para operaciones declarativas (transformar, filtrar, ordenar, agrupar)

Estas elecciones optimizan el rendimiento del algoritmo BFS y permiten análisis eficientes de las rutas encontradas.
