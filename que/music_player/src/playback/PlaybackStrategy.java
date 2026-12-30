package playback;

import playlist.Playlist;
import song.Song;

public interface PlaybackStrategy {
    void setPlaylist(Playlist playlist);
    boolean hasNext();
    Song next();
    boolean hasPrevious();
    Song previous();
}