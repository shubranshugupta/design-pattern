package song;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SongManager {
    private static volatile SongManager instance;
    private final List<Song> songs;
    
    private SongManager(){
        songs=new ArrayList<>();
    }

    public static SongManager getInstance(){
        if(instance==null){
            synchronized(SongManager.class){
                if(instance==null){
                    instance=new SongManager();
                }
            }
        }

        return instance;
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

    public Song findSongByTitle(String title){
        return songs.stream()
            .filter(song -> song.getTitle().equalsIgnoreCase(title))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No song with this title"));
    }
}
