package stringjava;

public class MethodOverriding {

	public static void main(String[] args) {

		Child2 child2 = new Child2();

		MethodOverriding methodOverriding = new Child2();
		MethodOverriding Mridding =new MethodOverriding ();
		methodOverriding.testing(10, 20);
		Mridding.testing(10, 10);

	}

	public void testing(int a, int b) {

		System.out.println(a + b);

	}

	public void mul() {
		System.out.println(10 * 10);
	}

}

class Child2 extends MethodOverriding {

	public void testing(int a, int b) {

		System.out.println(a + b + a * b);

	}

}
