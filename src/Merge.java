import java.util.ArrayList;
import java.util.Comparator;

public class Merge {

    private Merge() { }

    private static void merge(ArrayList<Song> songs, ArrayList<Song> aux, int lo, int mid, int hi, Comparator<Song> comparator) {
        assert isSorted(songs, comparator, lo, mid);
        assert isSorted(songs, comparator, mid + 1, hi);

        for (int k = lo; k <= hi; k++) {
            aux.set(k, songs.get(k));
        }

        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if      (i > mid)                                      songs.set(k, aux.get(j++));
            else if (j > hi)                                       songs.set(k, aux.get(i++));
            else if (less(comparator, aux.get(j), aux.get(i)))     songs.set(k, aux.get(j++));
            else                                                   songs.set(k, aux.get(i++));
        }
        assert isSorted(songs, comparator, lo, hi);
    }

    private static void sort(ArrayList<Song> songs, ArrayList<Song> aux, int lo, int hi, Comparator<Song> comparator) {
        if (hi <= lo) return;
        int mid = lo + (hi - lo) / 2;
        sort(songs, aux, lo, mid, comparator);
        sort(songs, aux, mid + 1, hi, comparator);
        merge(songs, aux, lo, mid, hi, comparator);
    }

    public static void sort(ArrayList<Song> songs, Comparator<Song> comparator) {
        ArrayList<Song> aux = new ArrayList<>(songs);
        sort(songs, aux, 0, songs.size() - 1, comparator);
        assert isSorted(songs, comparator);
    }

    private static boolean less(Comparator<Song> comparator, Song v, Song w) {
        return comparator.compare(v, w) < 0;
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