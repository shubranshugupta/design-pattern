package engine;

import device.AudioOutputDevice;
import song.Song;

public class AudioEngine {
    private Song currentSong;
    private boolean paused;

    public void play(AudioOutputDevice device, Song song){
        device.playAudio(song);
        currentSong=song;
        paused=false;
    }

    public void pause(){
        if(currentSong==null){
            throw new IllegalStateException("No song is playing");
        }
        if(paused){
            throw new IllegalStateException("Song is already paused");
        }
        paused=true;
        System.out.println("Paused: "+currentSong.getTitle());
    }

    public void resume(AudioOutputDevice device){
        if(!paused){
            throw new IllegalStateException("No song is paused");
        }
        System.out.println("Resuming: "+currentSong.getTitle());
        device.playAudio(currentSong);
        paused=false;
    }

    public Song getCurrentSong(){
        return currentSong;
    }

    public boolean isPaused(){
        return paused;
    }
}
