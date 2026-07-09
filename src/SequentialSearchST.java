import java.util.ArrayList;

public class SequentialSearchST {
    public static ArrayList<Song> search(ArrayList<Song> songs, String artist) {
        ArrayList<Song> matches = new ArrayList<>();
        // Inicio a fin, busca coincidencias exactas
        for (Song song : songs) {
            if (song.getArtist().equals(artist)) {
                matches.add(song);
            }
        }
        return matches;
    }
}
