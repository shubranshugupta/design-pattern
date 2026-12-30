import java.util.Arrays;

import device.DeviceManager;
import device.impl.BluetoothSpeakerFactory;
import device.impl.HeadphoneFactory;
import device.impl.WiredSpeakerFactory;
import engine.AudioEngine;
import playback.impl.CustomQueuePlaybackStrategy;
import playback.impl.SequentialPlaybackStrategy;
import playback.impl.ShufflePlaybackStrategy;
import playlist.PlaylistManager;
import song.Song;
import song.SongManager;

public class MainClass {
    private static final Song KESARIYA=new Song("Kesariya", Arrays.asList("Arijit Singh"), "songs/kesariya.mp3");
    private static final Song ILAHI=new Song("Ilahi", Arrays.asList("Mohit Chauhan"), "songs/ilahi.mp3");
    private static final Song KUN_FAYA_KUN=new Song("Kun Faya Kun", Arrays.asList("A. R. Rahman"), "songs/kun_faya_kun.mp3");
    private static final Song ZINDA=new Song("Zinda", Arrays.asList("Siddharth Mahadevan"), "songs/zinda.mp3");
    private static final Song KABIRA=new Song("Kabira", Arrays.asList("Tochi Raina", "Rekha Bhardwaj"), "songs/kabira.mp3");
    private static final Song TUM_HI_HO=new Song("Tum Hi Ho", Arrays.asList("Arijit Singh"), "songs/tum_hi_ho.mp3");
    private static final Song CHANNA_MEREYA=new Song("Channa Mereya", Arrays.asList("Arijit Singh"), "songs/channa_mereya.mp3");
    private static final Song AGAR_TUM_SAATH_HO=new Song("Agar Tum Saath Ho", Arrays.asList("Alka Yagnik", "Arijit Singh"), "songs/agar_tum_saath_ho.mp3");

    public static void main(String[] args){
        MusicPlayerFacade app=new MusicPlayerFacade(
            SongManager.getInstance(),
            PlaylistManager.getInstance(),
            DeviceManager.getInstance(),
            new AudioEngine(),
            new SequentialPlaybackStrategy()
        );

        addSongs(app);
        createPlaylists(app);

        playWithoutDevice(app);

        playSingleSong(app);
        playWholePlaylist(app);
        playCustomQueue(app);

        playShuffled(app);
        queueInMiddleOfPlaylist(app);
        switchDeviceWhilePaused(app);
        playSingleSongInMiddleOfPlaylist(app);
        reachBothEndsOfPlaylist(app);
        switchPlaylist(app);
        handleInvalidActions(app);
    }

    private static void addSongs(MusicPlayerFacade app){
        app.addSong(KESARIYA);
        app.addSong(ILAHI);
        app.addSong(KUN_FAYA_KUN);
        app.addSong(ZINDA);
        app.addSong(KABIRA);
        app.addSong(TUM_HI_HO);
        app.addSong(CHANNA_MEREYA);
        app.addSong(AGAR_TUM_SAATH_HO);
    }

    private static void createPlaylists(MusicPlayerFacade app){
        app.createPlaylist("Road Trip");
        app.addSongToPlaylist("Road Trip", "Kesariya");
        app.addSongToPlaylist("Road Trip", "Ilahi");
        app.addSongToPlaylist("Road Trip", "Kun Faya Kun");

        app.createPlaylist("Evening Chill");
        app.addSongToPlaylist("Evening Chill", "Kabira");
        app.addSongToPlaylist("Evening Chill", "Kesariya");
        app.addSongToPlaylist("Evening Chill", "Tum Hi Ho");
        app.addSongToPlaylist("Evening Chill", "Channa Mereya");
        app.addSongToPlaylist("Evening Chill", "Ilahi");
        app.addSongToPlaylist("Evening Chill", "Agar Tum Saath Ho");

        app.createPlaylist("Empty");
    }

    private static void playWithoutDevice(MusicPlayerFacade app){
        printTitle("No device connected");
        app.playSong("Zinda");
        app.pause();
    }

    private static void playSingleSong(MusicPlayerFacade app){
        printTitle("Example: single song, pause and resume");
        app.connectDevice(new BluetoothSpeakerFactory());
        app.playSong("Zinda");
        app.pause();
        app.resume();
    }

    private static void playWholePlaylist(MusicPlayerFacade app){
        printTitle("Example: whole playlist in sequential mode");
        app.loadPlaylist("Road Trip");
        app.playAll();
    }

    private static void playCustomQueue(MusicPlayerFacade app){
        printTitle("Example: custom queue on headphones");
        app.connectDevice(new HeadphoneFactory());
        CustomQueuePlaybackStrategy customQueue=new CustomQueuePlaybackStrategy();
        app.setPlaybackStrategy(customQueue);
        customQueue.addToNext(ZINDA);
        app.playNext();
        app.playNext();
        app.playPrevious();
    }

    private static void playShuffled(MusicPlayerFacade app){
        printTitle("Shuffle mode, then previous");
        app.setPlaybackStrategy(new ShufflePlaybackStrategy());
        app.playAll();
        System.out.println("Previous:");
        app.playPrevious();
    }

    private static void queueInMiddleOfPlaylist(MusicPlayerFacade app){
        printTitle("Queue two songs in the middle of a playlist");
        CustomQueuePlaybackStrategy customQueue=new CustomQueuePlaybackStrategy();
        app.setPlaybackStrategy(customQueue);
        app.playNext();
        customQueue.addToNext(ZINDA);
        customQueue.addToNext(KUN_FAYA_KUN);
        System.out.println("Queued: Zinda, Kun Faya Kun");
        app.playNext();
        app.playNext();
        app.playNext();
    }

    private static void switchDeviceWhilePaused(MusicPlayerFacade app){
        printTitle("Switch device while paused, then continue the playlist");
        app.setPlaybackStrategy(new SequentialPlaybackStrategy());
        app.playNext();
        app.pause();
        app.connectDevice(new WiredSpeakerFactory());
        app.resume();
        app.playNext();
    }

    private static void playSingleSongInMiddleOfPlaylist(MusicPlayerFacade app){
        printTitle("Single song does not change the playlist position");
        app.setPlaybackStrategy(new SequentialPlaybackStrategy());
        app.playNext();
        app.playSong("Zinda");
        app.playNext();
    }

    private static void reachBothEndsOfPlaylist(MusicPlayerFacade app){
        printTitle("Previous on the first song, next on the last");
        app.setPlaybackStrategy(new SequentialPlaybackStrategy());
        app.playNext();
        app.playPrevious();
        app.playNext();
        app.playNext();
        app.playNext();
    }

    private static void switchPlaylist(MusicPlayerFacade app){
        printTitle("Switch to a playlist that shares two songs");
        app.loadPlaylist("Evening Chill");
        app.playAll();
        app.loadPlaylist("Road Trip");
        app.playAll();
    }

    private static void handleInvalidActions(MusicPlayerFacade app){
        printTitle("Invalid actions");
        app.resume();
        app.pause();
        app.pause();
        app.playSong("Unknown Song");
        app.loadPlaylist("Unknown Playlist");
        app.loadPlaylist("Empty");
        app.playAll();
    }

    private static void printTitle(String title){
        System.out.println("\n--- "+title+" ---");
    }
}
