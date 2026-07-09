# Ordenamiento y búsqueda sobre un catálogo musical

[English version](README.en.md)

Proyecto en Java que compara algoritmos de ordenamiento y búsqueda mediante un catálogo de canciones generado de forma reproducible. Cada ejecución mide el comportamiento de los algoritmos con volúmenes de datos crecientes y guarda los tiempos obtenidos en archivos CSV.

## Algoritmos incluidos

- Insertion Sort, Selection Sort, Merge Sort y Quick Sort.
- Búsqueda secuencial sobre datos sin ordenar.
- Búsqueda binaria sobre canciones ordenadas por artista.
- Comparadores por artista, género, año y cantidad de reproducciones.

Las implementaciones de ordenamiento fueron adaptadas para trabajar con `ArrayList<Song>` y `Comparator<Song>`, manteniendo la lógica de los algoritmos de referencia.

## Estructura

```text
src/
├── Song.java
├── SongDatabase.java
├── DataGenerator.java
├── Insertion.java
├── Selection.java
├── Merge.java
├── Quick.java
├── SequentialSearchST.java
├── BinarySearch.java
└── Experimento.java
```

`SongDatabase` reúne las operaciones disponibles, `DataGenerator` crea conjuntos de prueba repetibles y `Experimento` ejecuta las mediciones.

## Requisitos

- JDK 17 o posterior.
- Biblioteca [algs4.jar](https://algs4.cs.princeton.edu/code/algs4.jar) de Princeton.

Guarda `algs4.jar` en la raíz del proyecto.

## Ejecución por terminal

En macOS o Linux:

```bash
javac -cp algs4.jar -d out src/*.java
java -cp "out:algs4.jar" Experimento
```

En Windows:

```powershell
javac -cp algs4.jar -d out src/*.java
java -cp "out;algs4.jar" Experimento
```

La ejecución crea archivos `sort_<tamaño>.csv` y `search_<tamaño>.csv` en la raíz del proyecto. El experimento completo realiza numerosas repeticiones y puede tardar varios minutos.

## Ejecución en IntelliJ IDEA

1. Abre la carpeta del repositorio.
2. Ve a `File > Project Structure > Libraries`.
3. Presiona `+`, selecciona `Java` y agrega `algs4.jar`.
4. Comprueba que `src` esté marcado como `Sources Root`.
5. Ejecuta el método `main` de `Experimento`.

## Decisiones de implementación

- Las semillas dependen del tamaño y del número de instancia, de modo que las pruebas puedan repetirse.
- Cada algoritmo de ordenamiento recibe una copia de los mismos datos iniciales para evitar mediciones sobre listas previamente ordenadas.
- La búsqueda binaria localiza la primera coincidencia y recorre las posiciones siguientes para devolver todas las canciones del mismo artista.
- El tiempo de preparación de los datos no forma parte de las mediciones.

## Autoría

Desarrollado colaborativamente por:

- [Gabriel Cori](https://github.com/gabrielcori)
- [Martín Aguilera](https://github.com/martma89)
