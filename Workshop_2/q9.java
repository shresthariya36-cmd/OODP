package Workshop_2;
interface Runnable {
    void run();
}

class Car implements Runnable {
    public void run() {
        System.out.println("Car is running.");
    }
}
public class q9 {
	 public static void main(String[] args) {
	        Car c = new Car();
	        c.run();
	    }

}
