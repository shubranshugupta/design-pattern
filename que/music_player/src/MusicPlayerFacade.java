import java.util.NoSuchElementException;

import device.AudioOutputDevice;
import device.DeviceFactory;
import device.DeviceManager;
import engine.AudioEngine;
import playback.PlaybackStrategy;
import playlist.Playlist;
import playlist.PlaylistManager;
import song.Song;
import song.SongManager;

public class MusicPlayerFacade {
    private final SongManager songManager;
    private final PlaylistManager playlistManager;
    private final DeviceManager deviceManager;
    private final AudioEngine audioEngine;
    private PlaybackStrategy playbackStrategy;
    private Playlist currentPlaylist;

    public MusicPlayerFacade(SongManager songManager, PlaylistManager playlistManager, DeviceManager deviceManager, AudioEngine audioEngine, PlaybackStrategy playbackStrategy){
        this.songManager=songManager;
        this.playlistManager=playlistManager;
        this.deviceManager=deviceManager;
        this.audioEngine=audioEngine;
        this.playbackStrategy=playbackStrategy;
    }

    public void addSong(Song song){
        songManager.add(song);
    }

    public void createPlaylist(String name){
        playlistManager.add(new Playlist(name));
    }

    public void addSongToPlaylist(String playlistName, String songTitle){
        run(() -> {
            Song song=songManager.findSongByTitle(songTitle);
            playlistManager.findPlaylistByName(playlistName).add(song);
        });
    }

    public void connectDevice(DeviceFactory factory){
        deviceManager.connect(factory);
        System.out.println("Connected: "+deviceManager.getActiveDevice().getName());
    }

    public void setPlaybackStrategy(PlaybackStrategy strategy){
        playbackStrategy=strategy;
        if(currentPlaylist!=null){
            playbackStrategy.setPlaylist(currentPlaylist);
        }
    }

    public void loadPlaylist(String name){
        run(() -> {
            currentPlaylist=playlistManager.findPlaylistByName(name);
            playbackStrategy.setPlaylist(currentPlaylist);
            System.out.println("Loaded playlist: "+currentPlaylist.getName());
        });
    }

    public void playSong(String title){
        run(() -> {
            Song song=songManager.findSongByTitle(title);
            audioEngine.play(deviceManager.getActiveDevice(), song);
        });
    }

    public void pause(){
        run(() -> audioEngine.pause());
    }

    public void resume(){
        run(() -> audioEngine.resume(deviceManager.getActiveDevice()));
    }

    public void playAll(){
        run(() -> {
            AudioOutputDevice device=deviceManager.getActiveDevice();
            if(currentPlaylist==null){
                throw new IllegalStateException("No playlist loaded");
            }
            playbackStrategy.setPlaylist(currentPlaylist);
            if(!playbackStrategy.hasNext()){
                throw new IllegalStateException("Playlist is empty");
            }
            while(playbackStrategy.hasNext()){
                audioEngine.play(device, playbackStrategy.next());
            }
        });
    }

    public void playNext(){
        run(() -> {
            AudioOutputDevice device=deviceManager.getActiveDevice();
            audioEngine.play(device, playbackStrategy.next());
        });
    }

    public void playPrevious(){
        run(() -> {
            AudioOutputDevice device=deviceManager.getActiveDevice();
            audioEngine.play(device, playbackStrategy.previous());
        });
    }

    private void run(Runnable action){
        try{
            action.run();
        }catch(IllegalStateException | IllegalArgumentException | NoSuchElementException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
