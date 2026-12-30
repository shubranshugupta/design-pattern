package playback.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

import playback.PlaybackStrategy;
import playlist.Playlist;
import song.Song;

public class ShufflePlaybackStrategy implements PlaybackStrategy{
    private List<Song> songs=new ArrayList<>();
    private int currentIndex=-1;

    @Override
    public void setPlaylist(Playlist playlist){
        songs=new ArrayList<>(playlist.getSongs());
        Collections.shuffle(songs);
        currentIndex=-1;
    }

    @Override
    public boolean hasNext(){
        return currentIndex+1<songs.size();
    }

    @Override
    public Song next(){
        if(!hasNext()){
            throw new NoSuchElementException("No next song");
        }
        currentIndex++;
        return songs.get(currentIndex);
    }

    @Override
    public boolean hasPrevious(){
        return currentIndex>0;
    }

    @Override
    public Song previous(){
        if(!hasPrevious()){
            throw new NoSuchElementException("No previous song");
        }
        currentIndex--;
        return songs.get(currentIndex);
    }
}
