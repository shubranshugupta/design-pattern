package vehicleadapter;

import vehicle.CarSpeed;

public class CarSpeedClassAdapter extends CarSpeed implements VehicleSpeedAdapter {
    @Override
    public double getSpeed() {
        return (super.getSpeed() * 1000) / 3600;
    }
}
