import java.util.ArrayList;
import java.util.Comparator;

public class Selection {

    private Selection() { }

    public static void sort(ArrayList<Song> songs, Comparator<Song> comparator) {
        int n = songs.size();
        for (int i = 0; i < n; i++) {
            int min = i;
            for (int j = i+1; j < n; j++) {
                if (less(comparator, songs.get(j), songs.get(min))) min = j;
            }
            exch(songs, i, min);
            assert isSorted(songs, comparator, 0, i);
        }
        assert isSorted(songs, comparator);
    }

    private static boolean less(Comparator<Song> comparator, Song v, Song w) {
        return comparator.compare(v, w) < 0;
    }

    private static void exch(ArrayList<Song> a, int i, int j) {
        Song swap = a.get(i);
        a.set(i, a.get(j));
        a.set(j, swap);
    }

    private static boolean isSorted(ArrayList<Song> songs, Comparator<Song> comparator) {
        return isSorted(songs, comparator, 0, songs.size() - 1);
    }

    private static boolean isSorted(ArrayList<Song> songs, Comparator<Song> comparator, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++)
            if (less(comparator, songs.get(i), songs.get(i-1))) return false;
        return true;
    }
}