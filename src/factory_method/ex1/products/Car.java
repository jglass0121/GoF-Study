package factory_method.ex1.products;

import factory_method.ex1.Vehicle;

public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a Car");
    }
}

