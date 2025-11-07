# PARTE D — Buenas Prácticas Mínimas

## 1. Inmutabilidad

### Vistas de Solo Lectura

**Implementación:**
```java
public List<Point> getVisitHistory() {
    return Collections.unmodifiableList(visitHistory);
}

public Set<Point> getUniqueVisitedCells() {
    return Collections.unmodifiableSet(uniqueVisitedCells);
}

public Map<String, Point> getPointIndex() {
    return Collections.unmodifiableMap(pointIndex);
}
```

**Justificación:**
- **Encapsulación**: Previene modificación accidental de estado interno
- **Thread-safety básica**: Aunque no garantiza thread-safety completa, previene cambios inesperados
- **API clara**: Indica que estos métodos solo devuelven vistas, no copias

**Alternativa considerada:**
- **Copias defensivas**: Se podría hacer `new ArrayList<>(visitHistory)`, pero consume más memoria. Las vistas son más eficientes.

### Inmutabilidad en Streams

**Implementación:**
```java
public List<String> transformPointsToString(List<Point> points) {
    return points.stream()
        .map(point -> String.format("(%d,%d)", point.row, point.col))
        .collect(Collectors.toList()); // Nueva lista inmutada del stream
}
```

**Justificación:**
- Los streams no modifican la colección original
- Cada operación devuelve una nueva colección transformada
- Previene efectos secundarios

## 2. Tipos Genéricos Correctos

### Uso de Genéricos en Todas las Colecciones

**Implementación:**
```java
private List<Point> visitHistory;           // ✅ Correcto
private Set<Point> uniqueVisitedCells;      // ✅ Correcto
private Map<String, Point> pointIndex;      // ✅ Correcto
private Map<Integer, List<Point>> pathsByLength; // ✅ Correcto (Map anidado)

// ❌ Evitado:
// private List visitHistory;  // Raw type - NO USAR
```

**Justificación:**
- **Type safety**: El compilador detecta errores de tipo en tiempo de compilación
- **Mejor IDE support**: Autocompletado y refactoring más confiables
- **Documentación**: El código es auto-documentado sobre qué tipos contiene

### Genéricos en Métodos

**Implementación:**
```java
public <T> List<T> transformPointsToString(List<T> points) {
    // Pero mejor específico:
    public List<String> transformPointsToString(List<Point> points) {
        // Tipos concretos cuando es posible
    }
}
```

**Cuándo usar genéricos en métodos:**
- Solo cuando el método necesita trabajar con múltiples tipos
- En este caso, usamos tipos concretos porque siempre trabajamos con `Point`

## 3. Comparadores Consistentes con equals/hashCode

### Point: equals() y hashCode()

**Implementación:**
```java
public class Point {
    int row;
    int col;
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Point point = (Point) obj;
        return row == point.row && col == point.col;
    }
    
    @Override
    public int hashCode() {
        return row * 1000 + col; // Simple pero efectivo para este caso
    }
}
```

**Justificación:**
- **Consistencia**: Dos objetos `Point` iguales según `equals()` tienen el mismo `hashCode()`
- **Funciona con HashSet/HashMap**: Necesario para que las colecciones basadas en hash funcionen correctamente
- **Regla**: Si `a.equals(b)`, entonces `a.hashCode() == b.hashCode()`

**Mejora posible (más robusta):**
```java
@Override
public int hashCode() {
    return Objects.hash(row, col); // Usa Arrays.hashCode internamente
}
```

### Comparadores en Streams

**Implementación:**
```java
public List<Point> sortPoints(List<Point> points) {
    return points.stream()
        .sorted(Comparator
            .comparingInt((Point p) -> p.row)
            .thenComparingInt(p -> p.col))
        .collect(Collectors.toList());
}
```

**Justificación:**
- **Comparación total**: Define un orden total consistente
- **Funcional**: Usa lambdas, más legible que clases anónimas
- **Chaining**: Permite múltiples criterios de ordenación

## 4. Evitar O(n) Accidental

### ❌ Evitar: List.contains() en bucles

**Código problemático:**
```java
// ❌ MALO: O(n²)
for (Point p : newPoints) {
    if (visitHistory.contains(p)) {  // O(n) por cada iteración
        // ...
    }
}
```

**✅ BUENO: Usar Set para verificación O(1)**
```java
// ✅ BUENO: O(n)
Set<Point> visitedSet = new HashSet<>(visitHistory);
for (Point p : newPoints) {
    if (visitedSet.contains(p)) {  // O(1)
        // ...
    }
}
```

### ✅ Usar Map para búsqueda indexada

**Antes (O(n)):**
```java
// ❌ MALO: Búsqueda lineal
public Point findPoint(int row, int col) {
    for (Point p : visitHistory) {  // O(n)
        if (p.row == row && p.col == col) {
            return p;
        }
    }
    return null;
}
```

**Después (O(1)):**
```java
// ✅ BUENO: Búsqueda indexada
private Map<String, Point> pointIndex;

public void buildPointIndex(List<Point> points) {
    pointIndex = points.stream()
        .collect(Collectors.toMap(
            point -> point.row + "," + point.col,
            Function.identity()
        ));
}

public Point getPointByCoordinates(int row, int col) {
    String key = row + "," + col;
    return pointIndex.get(key); // O(1)
}
```

### ✅ Usar ArrayDeque en lugar de LinkedList para Queue

**Implementación:**
```java
Queue<Point> queue = new LinkedList<>(); // OK, pero ArrayDeque es mejor
// O mejor:
Queue<Point> queue = new ArrayDeque<>(); // Más eficiente en memoria
```

**Justificación:**
- `ArrayDeque` es más eficiente en memoria que `LinkedList`
- Para colas y pilas, `ArrayDeque` es generalmente mejor que `LinkedList`

## 5. Liberación/Alcance: Colecciones Locales vs Campos

### Alcance Adecuado

**Campos de clase (estado persistente):**
```java
private List<Point> visitHistory;          // Estado que persiste entre llamadas
private Set<Point> uniqueVisitedCells;     // Estado compartido
private Map<String, Point> pointIndex;     // Índice que se reutiliza
```

**Variables locales (alcance limitado):**
```java
public List<Point> findPathBFS(Point start, Point end) {
    Queue<Point> queue = new LinkedList<>();        // Local: solo para este método
    boolean[][] visited = new boolean[rows][cols];  // Local: solo para este método
    Point[][] parent = new Point[rows][cols];       // Local: solo para este método
    
    // ... uso ...
    
    // Se liberan automáticamente cuando el método termina
}
```

**Justificación:**
- **Memoria**: Variables locales se liberan cuando el método termina
- **Estado**: Solo campos que necesitan persistir entre llamadas son campos de clase
- **Thread-safety**: Variables locales no comparten estado entre hilos

### Evitar Fugas de Referencias Mutables

**✅ BUENO: Retornar copias o vistas inmutables**
```java
public List<Point> getVisitHistory() {
    return Collections.unmodifiableList(visitHistory); // Vista inmutable
}
```

**❌ MALO: Retornar referencia directa**
```java
public List<Point> getVisitHistory() {
    return visitHistory; // Peligro: el caller puede modificar el estado interno
}
```

**Ejemplo de problema:**
```java
List<Point> history = finder.getVisitHistory();
history.clear(); // ❌ Modifica el estado interno si retornamos referencia directa
```

## 6. Otras Buenas Prácticas

### Uso de Streams API (Programación Funcional)

**Ventajas:**
- **Legibilidad**: Código más declarativo y fácil de leer
- **Inmutabilidad**: No modifica colecciones originales
- **Lazy evaluation**: Algunas operaciones se evalúan solo cuando es necesario
- **Pipeline**: Permite encadenar operaciones de forma natural

**Ejemplo:**
```java
public Map<Integer, List<String>> createPathReport() {
    return allPaths.stream()
        .filter(path -> !path.isEmpty())           // Filtra
        .filter(path -> path.size() > 5)           // Filtra
        .map(this::transformPointsToString)        // Transforma
        .sorted(Comparator.comparingInt(List::size)) // Ordena
        .collect(Collectors.groupingBy(List::size)); // Agrupa
}
```

### Manejo de Duplicados en Map

**Implementación:**
```java
pointIndex = points.stream()
    .collect(Collectors.toMap(
        point -> point.row + "," + point.col,
        Function.identity(),
        (existing, replacement) -> existing  // En caso de duplicados, mantener el primero
    ));
```

**Justificación:**
- Previene `IllegalStateException` si hay claves duplicadas
- Define comportamiento explícito ante duplicados

### Inicialización con Capacidad Estimada

**Cuando se conoce el tamaño aproximado:**
```java
// Si sabemos que habrá ~1000 puntos:
private List<Point> visitHistory = new ArrayList<>(1000); // Evita redimensionamientos
private Set<Point> uniqueVisitedCells = new HashSet<>(1000);
```

**Justificación:**
- Reduce redimensionamientos internos
- Mejora rendimiento cuando se conoce el tamaño aproximado

## Resumen de Buenas Prácticas Aplicadas

| Práctica | Implementado | Ubicación |
|----------|--------------|-----------|
| Inmutabilidad (vistas) | ✅ | Getters en `MatrixPathFinderModern` |
| Tipos genéricos | ✅ | Todas las declaraciones de colecciones |
| equals/hashCode consistente | ✅ | Clase `Point` |
| Evitar O(n) accidental | ✅ | Uso de Set/Map en lugar de List.contains() |
| Alcance adecuado | ✅ | Variables locales vs campos |
| Sin fugas de referencias | ✅ | Retornar vistas inmutables |
| Streams API | ✅ | Todas las operaciones transformacionales |
| Manejo de duplicados | ✅ | `Collectors.toMap()` con merge function |
