package device.impl;

import device.AudioOutputDevice;
import device.DeviceFactory;
import device.api.HeadphonesAPI;

public class HeadphoneFactory implements DeviceFactory{
    @Override
    public AudioOutputDevice createDevice(){
        return new HeadphoneAdapter(new HeadphonesAPI());
    }
}
