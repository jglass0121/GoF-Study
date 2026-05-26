package factory_method.ex1.factory;

import factory_method.ex1.Vehicle;
import factory_method.ex1.products.Car;

public class CarFactory extends VehicleFactory {
    @Override
    Vehicle createVehicle() {
        return new Car();
    }
}
