package device.impl;

import device.AudioOutputDevice;
import device.api.WiredSpeakerAPI;
import song.Song;

public class WiredSpeakerAdapter implements AudioOutputDevice{
    private final WiredSpeakerAPI api;

    public WiredSpeakerAdapter(WiredSpeakerAPI api){
        this.api=api;
    }

    @Override
    public void playAudio(Song song){
        api.playSoundViaCable(song.getTitle()+" by "+song.getArtistsAsString());
    }

    @Override
    public String getName(){
        return "Wired speaker";
    }
}
