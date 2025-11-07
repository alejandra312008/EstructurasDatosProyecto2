# PARTE A — Selección y Modelado con Colecciones

## Mapeo de Entidades → Colecciones Elegidas

### Tabla de Selección

| Entidad | Colección Elegida | Justificación Técnica | Alternativa Considerada |
|---------|-------------------|----------------------|------------------------|
| **Historial de visitas** | `ArrayList<Point>` | Acceso aleatorio rápido O(1) cuando necesitamos obtener el i-ésimo punto visitado. Mantiene orden de inserción. | LinkedList - descartado porque no necesitamos inserciones frecuentes en extremos |
| **Celdas visitadas únicas** | `HashSet<Point>` | Búsqueda de existencia O(1) amortizado. Garantiza unicidad automáticamente. Perfecto para evitar procesar celdas duplicadas. | TreeSet - descartado porque no necesitamos orden natural y TreeSet es O(log n) |
| **Índice de coordenadas → Point** | `HashMap<String, Point>` | Lookup O(1) amortizado por clave (coordenadas). Reemplaza búsqueda lineal O(n) en List. Clave: "row,col" como String. | TreeMap - descartado porque no necesitamos claves ordenadas |
| **Rutas agrupadas por longitud** | `HashMap<Integer, List<Point>>` | Agrupación eficiente O(1) para insertar por clave. Permite acceso rápido a todas las rutas de una longitud específica. | TreeMap - podría usarse si necesitáramos recorrer por orden de longitud |
| **Lista de todas las rutas** | `ArrayList<List<Point>>` | Secuencia ordenada de rutas encontradas. Acceso aleatorio para obtener la ruta i-ésima. | LinkedList - descartado porque no necesitamos inserciones frecuentes en extremos |

## Justificación Detallada por Categoría

### LIST: ArrayList vs LinkedList

**Elección: ArrayList**

**Razones:**
- **Acceso aleatorio**: O(1) para `get(index)` vs O(n) en LinkedList
- **Memoria**: Más eficiente en memoria (array contiguo vs nodos con punteros)
- **Cache-friendly**: Mejor localidad de datos
- **Operaciones principales**: Lectura intensiva, acceso aleatorio, agregar al final

**Cuándo usar LinkedList:**
- Si necesitáramos inserciones/eliminaciones frecuentes en el medio de la lista
- Si necesitáramos inserciones al inicio muy frecuentes (aunque ArrayDeque sería mejor)

### SET: HashSet vs TreeSet vs LinkedHashSet

**Elección: HashSet**

**Razones:**
- **Búsqueda rápida**: O(1) amortizado para `contains()` vs O(log n) en TreeSet
- **Sin orden requerido**: No necesitamos orden natural ni orden de inserción
- **Unicidad garantizada**: Perfecto para eliminar duplicados automáticamente

**Cuándo usar las alternativas:**
- **TreeSet**: Si necesitáramos recorrer en orden natural
- **LinkedHashSet**: Si necesitáramos mantener orden de inserción y tener O(1) contains

### MAP: HashMap vs TreeMap vs LinkedHashMap

**Elección: HashMap**

**Razones:**
- **Lookup rápido**: O(1) amortizado para `get(key)` vs O(log n) en TreeMap
- **Sin orden requerido**: No necesitamos claves ordenadas
- **Agrupación eficiente**: `computeIfAbsent()` y `groupingBy()` son muy eficientes

**Cuándo usar las alternativas:**
- **TreeMap**: Si necesitáramos recorrer claves en orden
- **LinkedHashMap**: Si necesitáramos mantener orden de inserción (útil para implementar LRU cache)

## Diagrama de Relaciones

```
MatrixPathFinderModern
│
├── ArrayList<Point> visitHistory
│   └── Razón: Acceso aleatorio rápido, mantiene orden
│
├── HashSet<Point> uniqueVisitedCells
│   └── Razón: Unicidad O(1), verificación rápida de existencia
│
├── HashMap<String, Point> pointIndex
│   └── Razón: Búsqueda indexada O(1) por coordenadas
│   └── Clave: "row,col" → Valor: Point
│
├── HashMap<Integer, List<Point>> pathsByLength
│   └── Razón: Agrupación eficiente por longitud
│   └── Clave: longitud → Valor: Lista de rutas
│
└── ArrayList<List<Point>> allPaths
    └── Razón: Secuencia ordenada, acceso aleatorio a rutas
```

## Ventajas de la Selección

1. **Rendimiento**: Todas las operaciones críticas son O(1) amortizado o O(1) directo
2. **Simplicidad**: No hay overhead de ordenamiento innecesario (TreeSet/TreeMap)
3. **Memoria**: Estructuras eficientes sin información adicional (orden) cuando no se necesita
4. **Compatibilidad Streams API**: Todas las colecciones elegidas funcionan perfectamente con Java Streams

## Complejidad de Operaciones Principales

| Operación | Colección | Complejidad | Notas |
|-----------|-----------|-------------|-------|
| Agregar punto visitado | ArrayList | O(1) amortizado | Agregar al final |
| Verificar si punto fue visitado | HashSet | O(1) amortizado | `contains()` |
| Buscar punto por coordenadas | HashMap | O(1) amortizado | Lookup por clave |
| Agrupar rutas por longitud | HashMap | O(1) amortizado | `put()` o `computeIfAbsent()` |
| Obtener ruta i-ésima | ArrayList | O(1) | `get(index)` |
| Acceso aleatorio a punto visitado | ArrayList | O(1) | `get(index)` |

## Conclusión

La selección prioriza **rendimiento** y **simplicidad**. Todas las operaciones críticas son O(1) amortizado, lo cual es esencial para algoritmos de búsqueda en grafos/matrices donde se procesan muchas celdas.
