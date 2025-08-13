class Person {
    private String name;
    private Car vehicle;

    public Person(String name, Car vehicle) {
        this.name = name;
        this.vehicle = vehicle;
    }

    public void showVehicle() {
        System.out.println(this.name + "'s vehicle is a " + vehicle.getMake() + " " + vehicle.getModel() + ".");
        System.out.print("The car says: ");
        vehicle.startEngine();
    }
}

abstract class Car {
    private String make;
    private String model;

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public Car(String make, String model) {
        this.make = make;
        this.model = model;
    }
    
    public void drive() {
        System.out.println("The car is driving on the road.");
    }

    public void drive(int speed) {
        System.out.println("The car is driving at " + speed + " mph.");
    }

    public abstract void startEngine();
}

class Sedan extends Car {
    private int numberOfDoors;

    public Sedan(String make, String model, int numberOfDoors) {
        super(make, model);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public void startEngine() {
        System.out.println("Vroom! The sedan engine starts.");
    }
}

public class Test {
    public static void main(String[] args) {
        Sedan mySedan = new Sedan("Honda", "Civic", 4);

        System.out.println("My car is a: " + mySedan.getMake() + " " + mySedan.getModel());
        System.out.println("It has " + mySedan.getNumberOfDoors() + " doors.");
        
        System.out.println("------------------------------------------");

        Car anotherCar = new Sedan("Toyota", "Camry", 4);
        
        mySedan.drive();
        anotherCar.drive(65);

        System.out.println("------------------------------------------");

        System.out.print(mySedan.getMake() + " " + mySedan.getModel() + " says: ");
        mySedan.startEngine();

        System.out.print(anotherCar.getMake() + " " + anotherCar.getModel() + " says: ");
        anotherCar.startEngine();
        
        System.out.println("------------------------------------------");
        
        Person owner = new Person("Shohini", mySedan);
        owner.showVehicle();
    }
}
