package factory_method.ex1.factory;

import factory_method.ex1.Vehicle;
import factory_method.ex1.products.Motorcycle;

public class MotorcycleFactory extends VehicleFactory{

    @Override
    Vehicle createVehicle() {
        return new Motorcycle();
    }
}
