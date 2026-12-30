package device;

import song.Song;

public interface AudioOutputDevice {
    public void playAudio(Song song);
    public String getName();
}
