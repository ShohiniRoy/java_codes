public class Car {
    private String make;
    private String model;
    private Engine engine;

    public Car(String make, String model) {
        this.make = make;
        this.model = model;
        this.engine = new Engine();
    }

    public void start() {
        System.out.println("Starting the " + make + " " + model);
        engine.startEngine();
    }

    private class Engine {
        public void startEngine() {
            System.out.println("The engine is now running.");
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car("Honda", "Civic");
        myCar.start();
    }
}
