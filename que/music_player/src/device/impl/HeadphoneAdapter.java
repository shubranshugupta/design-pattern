package device.impl;

import device.AudioOutputDevice;
import device.api.HeadphonesAPI;
import song.Song;

public class HeadphoneAdapter implements AudioOutputDevice{
    private final HeadphonesAPI api;

    public HeadphoneAdapter(HeadphonesAPI api){
        this.api=api;
    }

    @Override
    public void playAudio(Song song){
        api.playSoundViaJack(song.getTitle()+" by "+song.getArtistsAsString());
    }

    @Override
    public String getName(){
        return "Headphone";
    }
}
