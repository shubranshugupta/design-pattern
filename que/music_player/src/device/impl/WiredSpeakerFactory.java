package device.impl;

import device.AudioOutputDevice;
import device.DeviceFactory;
import device.api.WiredSpeakerAPI;

public class WiredSpeakerFactory implements DeviceFactory{
    @Override
    public AudioOutputDevice createDevice(){
        return new WiredSpeakerAdapter(new WiredSpeakerAPI());
    }
}
