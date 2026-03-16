abstract class Vehicle {
    abstract void increaseSpeed();

    void show() {
        System.out.println("vehicle has implemented");
    }
}

class Bike extends Vehicle {
    void increaseSpeed() {
        int maxspeed[] = {20, 40, 60, 80, 100, 120, 140, 160};

        for (int speed = 0; speed < maxspeed.length; speed++) {
            System.out.println("Speed is fine now " + maxspeed[speed]);
            if ( maxspeed[speed]>120) {
                System.out.println("Speed is exceeding limit");
                break;
            }
        }
    }
}

class Car1 extends Vehicle {
    void increaseSpeed() {
        int maxspeed[] = {20, 40, 60, 80, 100, 120, 140, 160, 180,200};

        for (int speed = 0; speed < maxspeed.length; speed++) {
            System.out.println("Speed is fine now " + maxspeed[speed]);
            if (maxspeed[speed]>180) {
                System.out.println("Speed is Exceeding limit");
                break;
            }
        }
    }
}

class Main {
    public static void main(String args[]) {
        Vehicle car = new Car1();
        Vehicle bike = new Bike();

        System.out.println();

        bike.increaseSpeed();
        car.increaseSpeed();

    }
}

