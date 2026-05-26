package factory_method.ex1;

public class MotorcycleFactory extends VehicleFactory{
    @Override
    Vehicle createVehicle() {
        return new Motorcycle();
    }
}
