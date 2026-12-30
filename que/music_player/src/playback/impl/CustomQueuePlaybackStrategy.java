package playback.impl;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;

import playback.PlaybackStrategy;
import playlist.Playlist;
import song.Song;

public class CustomQueuePlaybackStrategy implements PlaybackStrategy {
    private List<Song> songs=new ArrayList<>();
    private int nextSongIndex=0;

    private final Queue<Song> queue=new ArrayDeque<>();
    private final List<Song> history=new ArrayList<>();
    private int historyIndex=-1;

    public void addToNext(Song song){
        queue.add(song);
    }

    @Override
    public void setPlaylist(Playlist playlist){
        songs=new ArrayList<>(playlist.getSongs());
        nextSongIndex=0;
        history.clear();
        historyIndex=-1;
    }

    @Override
    public boolean hasNext(){
        return !queue.isEmpty() || 
            nextSongIndex<songs.size() ||
            historyIndex+1<history.size();
    }

    @Override
    public Song next(){
        if(!hasNext()){
            throw new NoSuchElementException("No next song");
        }

        historyIndex++;
        if(!queue.isEmpty()){
            history.add(historyIndex, queue.poll());
        }else if(historyIndex==history.size()){
            history.add(songs.get(nextSongIndex));
            nextSongIndex++;
        }
        return history.get(historyIndex);
    }

    @Override
    public boolean hasPrevious(){
        return historyIndex>0;
    }

    @Override
    public Song previous(){
        if(!hasPrevious()){
            throw new NoSuchElementException("No previous song");
        }
        historyIndex--;
        return history.get(historyIndex);
    }
}
