import java.util.ArrayList;

public class BinarySearch {
    public static ArrayList<Song> search(ArrayList<Song> songs, String artist) {
        ArrayList<Song> matches = new ArrayList<>();
        int lo = 0;
        int hi = songs.size() - 1;
        int primerEncontrado = -1;

        // Se busca primera aparición del artista
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int comparado = artist.compareTo(songs.get(mid).getArtist());

            if (comparado < 0) {
                hi = mid - 1;
            } else if (comparado > 0) {
                lo = mid + 1;
            } else {
                primerEncontrado = mid;
                hi = mid - 1;
            }
        }

        // Si se encuentra y se buscan coincidencias
        if (primerEncontrado != -1) {
            for (int i = primerEncontrado; i < songs.size(); i++) {
                if (songs.get(i).getArtist().equals(artist)) {
                    matches.add(songs.get(i));
                } else {
                    // Lista ordenada, si no aplica, no hay más
                    break;
                }
            }
        }
        return matches;
    }
}
