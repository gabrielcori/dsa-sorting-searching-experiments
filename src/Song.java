import java.util.Comparator;

public class Song {
    private final String title, artist, genre;
    private final int id, year;
    private final long plays;
    Song(int id, String title, String artist, String genre, int year, long plays){
        this.id=id;
        this.title=title;
        this.artist=artist;
        this.genre=genre;
        this.year=year;
        this.plays=plays;
    }
    public String getTitle() {
        return title;
    }
    public String getArtist() {
        return artist;
    }
    public String getGenre() {
        return genre;
    }
    public int getId() {
        return id;
    }
    public int getYear() {
        return year;
    }
    public long getPlays() {
        return plays;
    }
    // Comparator Song
    public static Comparator<Song> byArtist(){
        return Comparator.comparing(Song::getArtist);
    }
    public static Comparator<Song> byGenre(){
        return Comparator.comparing(Song::getGenre);
    }
    public static Comparator<Song> byYear(){
        return Comparator.comparing(Song::getYear);
    }
    public static Comparator<Song> byPlays(){
        return Comparator.comparing(Song::getPlays);
    }
}

