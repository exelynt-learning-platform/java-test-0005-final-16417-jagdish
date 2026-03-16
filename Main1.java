abstract class Vehicle {

    protected int currentSpeed = 0;

    abstract void increaseSpeed();

    void show() {
        System.out.println("Vehicle speed control system");
    }
}

class Bike extends Vehicle {

    private final int MAX_SPEED = 120;

    void increaseSpeed() {
        while (currentSpeed < MAX_SPEED) {
            currentSpeed += 20;

            if (currentSpeed > MAX_SPEED) {
                currentSpeed = MAX_SPEED;
            }

            System.out.println("Bike Speed: " + currentSpeed);
        }

        System.out.println("Bike has reached maximum speed: " + MAX_SPEED);
    }
}

class Car extends Vehicle {

    private final int MAX_SPEED = 180;

    void increaseSpeed() {
        while (currentSpeed < MAX_SPEED) {
            currentSpeed += 20;

            if (currentSpeed > MAX_SPEED) {
                currentSpeed = MAX_SPEED;
            }

            System.out.println("Car Speed: " + currentSpeed);
        }

        System.out.println("Car has reached maximum speed: " + MAX_SPEED);
    }
}

class Main1 {
    public static void main(String[] args) {

        Vehicle bike = new Bike();
        Vehicle car = new Car();

        bike.increaseSpeed();
        System.out.println();
        car.increaseSpeed();
    }
}
