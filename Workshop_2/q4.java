package Workshop_2;
interface Flyable{
	void fly();
}
class Bird implements Flyable{
	public void fly() {
		System.out.println("Bird is flying");
	}
}
class animal{
	void eat() {
		System.out.println("Animal is eating.");
	}
}
class eagle extends animal implements Flyable{
	public void fly() {
		System.out.println("Eagle is flying");
	}
	void eat() {
		System.out.println("Eagle is eating");
	}
}
public class q4 {
	public static void main(String[]args) {
		eagle e = new eagle();
		e.eat();
		e.fly();
	}

}
