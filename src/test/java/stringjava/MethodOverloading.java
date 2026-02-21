package stringjava;

public class MethodOverloading {

	public static void main(String[] args) {

		MethodOverloading methodOverloading = new MethodOverloading();
		methodOverloading.addition(10.5f, 10);

		Child3 child3 = new Child3();
		child3.addition();

		child3.addition(10.3f, 10.6f, 20);
		child3.addition(10);

	}

	public void addition() {
		System.out.println(10 + 20);

	}

	public void addition(int a) {

		System.out.println(a + 10);
	}

	public void addition(int a, int b) {

		System.out.println(a + b);
	}

	public void addition(float a, int b) {

		System.out.println(a + b);
	}

	public void addition(float a, float b) {

		System.out.println(a + b);
	}

}

class Child3 extends MethodOverloading {

	public void addition(float a, float b, int c) {

		System.out.println(a + b + c);
	}

}
