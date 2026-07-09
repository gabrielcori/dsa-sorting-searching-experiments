import java.util.ArrayList;
import java.util.Comparator;

public class SongDatabase {
    private final ArrayList<Song> songs;
    public SongDatabase(ArrayList<Song> songs) {
        this.songs = songs;
    }

    // 2.2.1 Ordenamiento
    public ArrayList<Song> ordenarPorAlgoritmo(String algoritmo, String atributo){
        Comparator<Song> comparador = switch (atributo) {
            case "artist" -> Song.byArtist();
            case "genre" -> Song.byGenre();
            case "year" -> Song.byYear();
            default -> Song.byPlays();
        };
        switch (algoritmo) {
            case "insertionSort" -> Insertion.sort(songs, comparador);
            case "selectionSort" -> Selection.sort(songs, comparador);
            case "mergeSort" -> Merge.sort(songs, comparador);
            case "quickSort" -> Quick.sort(songs, comparador);
            default -> songs.sort(comparador); // Collections.sort()
        }
        return songs;
    }

    // 2.2.2. Búsqueda Lineal
    public ArrayList<Song> sequentialSearch(String artist) {
        return SequentialSearchST.search(this.songs, artist);
    }
    // 2.2.2. Búsqueda Binaria
    public ArrayList<Song> binarySearch(String artist) {
        return BinarySearch.search(this.songs, artist);
    }
}
