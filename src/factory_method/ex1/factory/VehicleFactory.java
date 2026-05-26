package factory_method.ex1.factory;

import factory_method.ex1.Vehicle;

public abstract class VehicleFactory {
    abstract Vehicle createVehicle();

    public void deliverVehicle() {
        Vehicle vehicle = createVehicle(); //new Car();
        System.out.println("Delivering the vehicle");
        vehicle.drive();

    }
}
