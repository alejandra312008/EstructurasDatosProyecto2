# Instrucciones Git para Actividad 3

## Comandos Git para la Actividad 3

Ejecuta los siguientes comandos en orden para versionar la Actividad 3:

### 1. Cambiar a la rama main
```bash
git switch main
```

### 2. Actualizar la rama main con cambios remotos
```bash
git pull
```

### 3. Crear y cambiar a una nueva rama para la Actividad 3
```bash
git switch -c rama-actividad3
```

### 4. Verificar el estado de los archivos
```bash
git status
```

### 5. Agregar todos los archivos nuevos y modificados
```bash
git add .
```

### 6. Hacer commit con mensaje descriptivo
```bash
git commit -m "feat(actividad3): implementación de árboles y grafos

- Parte A - Árboles:
  * Heap/PriorityQueue para sistema de emergencias
  * Trie para búsqueda rápida de palabras y autocompletar
  * AVL Tree para mantener datos ordenados

- Parte B - Grafos:
  * Dijkstra para encontrar ruta más corta
  * Detección de ciclos en grafos
  * Componentes conexos para redes sociales

- Actualización de pom.xml con dependencia JGraphT
- Documentación completa en README.md"
```

### 7. Subir la rama al repositorio remoto
```bash
git push origin rama-actividad3
```

### 8. Volver a la rama main
```bash
git switch main
```

### 9. Actualizar main nuevamente
```bash
git pull
```

## Archivos Nuevos Creados para Actividad 3

### Árboles (Parte A):
- `src/main/arboles/EmergencyPriorityQueue.java`
- `src/main/arboles/Trie.java`
- `src/main/arboles/AVLTree.java`

### Grafos (Parte B):
- `src/main/grafos/DijkstraShortestPath.java`
- `src/main/grafos/CycleDetection.java`
- `src/main/grafos/ConnectedComponents.java`

### Otros:
- `src/main/logica/TreesAndGraphsMain.java` - Clase principal
- `pom.xml` - Actualizado con dependencias
- `README.md` - Actualizado con documentación de Actividad 3

## Notas Importantes

⚠️ **IMPORTANTE**: Asegúrate de:
1. ✅ Hacer commits reales (no subir archivos comprimidos)
2. ✅ El repositorio debe ser público (no privado)
3. ✅ Todos los cambios deben estar versionados con Git
4. ✅ Los commits deben tener mensajes descriptivos

## Verificación

Después de hacer push, verifica que:
- La rama `rama-actividad3` existe en el repositorio remoto
- Todos los archivos están presentes
- Los commits aparecen en el historial

