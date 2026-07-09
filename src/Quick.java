import edu.princeton.cs.algs4.StdRandom;

import java.util.ArrayList;
import java.util.Comparator;

public class Quick {

    private Quick() { }

    public static void sort(ArrayList<Song> songs, Comparator<Song> comparator) {
        Song[] arr = songs.toArray(new Song[0]);
        StdRandom.shuffle(arr);
        for (int i = 0; i < arr.length; i++) songs.set(i, arr[i]);
        sort(songs, 0, songs.size() - 1, comparator);
        assert isSorted(songs, comparator);
    }

    private static void sort(ArrayList<Song> songs, int lo, int hi, Comparator<Song> comparator) {
        if (hi <= lo) return;
        int j = partition(songs, lo, hi, comparator);
        sort(songs, lo, j - 1, comparator);
        sort(songs, j + 1, hi, comparator);
        assert isSorted(songs, comparator, lo, hi);
    }

    private static int partition(ArrayList<Song> songs, int lo, int hi, Comparator<Song> comparator) {
        int i = lo;
        int j = hi + 1;
        Song v = songs.get(lo);
        while (true) {
            while (less(comparator, songs.get(++i), v)) {
                if (i == hi) break;
            }
            while (less(comparator, v, songs.get(--j))) {
                if (j == lo) break;
            }
            if (i >= j) break;
            exch(songs, i, j);
        }
        exch(songs, lo, j);
        return j;
    }

    private static boolean less(Comparator<Song> comparator, Song v, Song w) {
        return comparator.compare(v, w) < 0;
    }

    private static void exch(ArrayList<Song> songs, int i, int j) {
        Song swap = songs.get(i);
        songs.set(i, songs.get(j));
        songs.set(j, swap);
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