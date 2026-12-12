package Workshop_2;
interface A {
    default void show() {
        System.out.println("This is interface A.");
    }
}

interface B {
    default void show() {
        System.out.println("This is interface B.");
    }
}

class C implements A, B {
    public void show() {
        A.super.show();
        B.super.show();
    }
}

public class q12 {
	 public static void main(String[] args) {
	        C obj = new C();
	        obj.show();
	    }
}
