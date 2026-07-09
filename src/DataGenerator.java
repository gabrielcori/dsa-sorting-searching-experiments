import java.util.ArrayList;
import edu.princeton.cs.algs4.StdRandom;

public class DataGenerator {

    public static ArrayList<Song> generateDataBase(int n, long seed) {
        // 1. Semilla
        StdRandom.setSeed(seed);
        ArrayList<Song> songs = new ArrayList<>();
        // 2. Definir arreglo fijo de artistas (tamaño n / 50)
        int numArtists = Math.max(1, n/50);
        String[] artists = new String[numArtists];
        for (int i = 0; i < numArtists; i++) {
            artists[i] = "Artista_" + i;
        }
        // 3. Generar 'n' objetos tipo Song
        String[] genres = {"Pop", "Rock", "Jazz", "Electronic", "Classical", "Hip-Hop"};
        for (int id = 1; id <= n; id++) {
            String title = "Song_" + id;
            String artist = artists[StdRandom.uniformInt(numArtists)]; // Selección aleatoria
            String genre = genres[StdRandom.uniformInt(genres.length)]; // Selección aleatoria de genres
            int year = StdRandom.uniformInt(1970, 2027); // [1970, 2027[
            long plays = (long) (StdRandom.uniformDouble() * 10000001); // [0, 10,000,000]
            songs.add(new Song(id, title, artist, genre, year, plays));
        }
        // 4. Retornar un ArrayList
        return songs;
    }
}
