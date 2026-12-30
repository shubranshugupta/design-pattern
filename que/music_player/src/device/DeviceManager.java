package device;

public class DeviceManager {
    private static volatile DeviceManager instance;
    private AudioOutputDevice activeDevice;

    private DeviceManager(){}

    public static DeviceManager getInstance(){
        if(instance==null){
            synchronized(DeviceManager.class){
                if(instance==null){
                    instance=new DeviceManager();
                }
            }
        }

        return instance;
    }


    public void connect(DeviceFactory factory){
        activeDevice=factory.createDevice();
    }

    public boolean isConnected(){
        return activeDevice!=null;
    }

    public AudioOutputDevice getActiveDevice(){
        if(activeDevice==null){
            throw new IllegalStateException("No device connected");
        }
        return activeDevice;
    }
}
