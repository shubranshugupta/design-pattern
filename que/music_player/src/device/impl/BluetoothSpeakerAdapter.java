package device.impl;

import device.AudioOutputDevice;
import device.api.BluetoothSpeakerAPI;
import song.Song;

public class BluetoothSpeakerAdapter implements AudioOutputDevice{
    private final BluetoothSpeakerAPI api;

    public BluetoothSpeakerAdapter(BluetoothSpeakerAPI api){
        this.api=api;
    }

    @Override
    public void playAudio(Song song){
        api.playSoundViaBluetooth(song.getTitle()+" by "+song.getArtistsAsString());
    }

    @Override
    public String getName(){
        return "Bluetooth speaker";
    }
}
