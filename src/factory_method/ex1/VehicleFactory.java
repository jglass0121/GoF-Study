package factory_method.ex1;

abstract class VehicleFactory {
    abstract Vehicle createVehicle();

    public void deliveryVehicle() {
        Vehicle vehicle = createVehicle();
        System.out.println("Delivering the vehicle");
        vehicle.drive();
    }

}
