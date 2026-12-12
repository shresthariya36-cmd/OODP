package Workshop_2;
class vehicle{
	void start() {
		System.out.println("Vehicle started");	}
}
class car extends vehicle{
	@Override
	void start() {
		System.out.println("Car started");
	}
	
}
public class q1 {
	public static void main(String[]arg) {
		car C = new car();
		C.start();
	}

}
