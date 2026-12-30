package playlist;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import song.Song;

public class Playlist {
    private final String name;
    private final List<Song> songs;

    public Playlist(String name){
        this.name=name;
        this.songs=new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public void add(Song song){
        songs.add(song);
    }

    public void remove(Song song){
        songs.remove(song);
    }

    public List<Song> getSongs(){
        return Collections.unmodifiableList(songs);
    }
}
