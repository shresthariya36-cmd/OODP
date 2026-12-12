package Workshop_2;
class Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car1 extends Vehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}
public class q6 {
	public static void main(String[] args) {
        Car1 c = new Car1();
        c.start();
    }

}
