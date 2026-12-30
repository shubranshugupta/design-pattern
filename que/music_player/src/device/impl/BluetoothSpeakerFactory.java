package device.impl;

import device.AudioOutputDevice;
import device.DeviceFactory;
import device.api.BluetoothSpeakerAPI;

public class BluetoothSpeakerFactory implements DeviceFactory {
    @Override
    public AudioOutputDevice createDevice(){
        return new BluetoothSpeakerAdapter(new BluetoothSpeakerAPI());
    }
}
