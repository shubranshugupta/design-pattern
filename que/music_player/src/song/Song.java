package song;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Song {
    private final String title;
    private final List<String> artists;
    private final String path;

    public Song(String title, List<String> artists, String path){
        this.title=title;
        this.artists=new ArrayList<>(artists);
        this.path=path;
    }

    public String getTitle(){
        return title;
    }

    public List<String> getArtists(){
        return Collections.unmodifiableList(artists);
    }

    public String getArtistsAsString() {
        return String.join(", ", artists);
    }

    public String getPath(){
        return path;
    }
}
