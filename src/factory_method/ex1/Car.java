package factory_method.ex1;

public class Car implements Vehicle{
    @Override
    public void drive() {
        System.out.println("Driving a car");
    }
}

class Motorcycle implements Vehicle{

    @Override
    public void drive() {
        System.out.println("Riding a motorcycle");
    }
}
