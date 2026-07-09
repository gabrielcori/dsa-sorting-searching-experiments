# Sorting and searching a music catalog

[Versión en español](README.md)

Java project that compares sorting and searching algorithms using a reproducibly generated song catalog. Each run measures the algorithms across increasing input sizes and writes the resulting execution times to CSV files.

## Included algorithms

- Insertion Sort, Selection Sort, Merge Sort, and Quick Sort.
- Sequential search over unsorted data.
- Binary search over songs sorted by artist.
- Comparators for artist, genre, year, and play count.

The sorting implementations were adapted to work with `ArrayList<Song>` and `Comparator<Song>` while preserving the logic of the reference algorithms.

## Structure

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

`SongDatabase` provides the available operations, `DataGenerator` creates repeatable datasets, and `Experimento` runs the measurements.

## Requirements

- JDK 17 or later.
- Princeton's [`algs4.jar`](https://algs4.cs.princeton.edu/code/algs4.jar) library.

Place `algs4.jar` in the project root.

## Running from the terminal

On macOS or Linux:

```bash
javac -cp algs4.jar -d out src/*.java
java -cp "out:algs4.jar" Experimento
```

On Windows:

```powershell
javac -cp algs4.jar -d out src/*.java
java -cp "out;algs4.jar" Experimento
```

The program creates `sort_<size>.csv` and `search_<size>.csv` files in the project root. The complete experiment performs many repetitions and may take several minutes.

## Running in IntelliJ IDEA

1. Open the repository folder.
2. Go to `File > Project Structure > Libraries`.
3. Select `+`, choose `Java`, and add `algs4.jar`.
4. Make sure `src` is marked as a `Sources Root`.
5. Run the `main` method in `Experimento`.

## Implementation decisions

- Seeds depend on the input size and instance number, making each test reproducible.
- Every sorting algorithm receives a copy of the same initial data, preventing measurements over previously sorted lists.
- Binary search finds the first match and scans subsequent positions to return every song by the same artist.
- Dataset preparation is kept outside the timed sections.

## Authors

Developed collaboratively by:

- [Gabriel Cori](https://github.com/gabrielcori)
- [Martín Aguilera](https://github.com/martma89)
