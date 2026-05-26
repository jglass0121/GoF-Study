package factory_method.ex1;


import factory_method.ex1.factory.CarFactory;
import factory_method.ex1.factory.MotorcycleFactory;
import factory_method.ex1.factory.VehicleFactory;

public class Main {
    public static void main(String[] args) {
        VehicleFactory carFactory = new CarFactory();
        carFactory.deliverVehicle();

        VehicleFactory motorcycleFactory = new MotorcycleFactory();
        motorcycleFactory.deliverVehicle();

    }
}
