package playlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PlaylistManager {
    private static volatile PlaylistManager instance;
    private final List<Playlist> playlists;
    
    private PlaylistManager(){
        playlists=new ArrayList<>();
    }

    public static PlaylistManager getInstance(){
        if(instance==null){
            synchronized(PlaylistManager.class){
                if(instance==null){
                    instance=new PlaylistManager();
                }
            }
        }

        return instance;
    }

    public void add(Playlist playlist){
        playlists.add(playlist);
    }

    public void remove(Playlist playlist){
        playlists.remove(playlist);
    }

    public List<Playlist> getPlaylists(){
        return Collections.unmodifiableList(playlists);
    }

    public Playlist findPlaylistByName(String name){
        return playlists.stream()
            .filter(playlist -> playlist.getName().equalsIgnoreCase(name))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No Playlist with this name"));
    }
}
