package Workshop_2;
class Person{
	void displayInfo() {
		System.out.println("Person information");
	}
	
}
class Employee extends Person{
	void displayRole() {
		System.out.println("Role: Employee");
	}
	
}
class Manager extends Employee{
	void displayDepartment() {
		System.out.println("Department: IT");
	}
	
}
public class q2 {
	public static void main(String[]arg) {
		Manager m = new Manager();
		m.displayDepartment();
		m.displayInfo();
		m.displayRole();
	}

}
