package stringjava;

public class Overriding {

	public static void main(String[] args) {
		Payment p = new Payment();
		p.pay();

		CreditCard p1 = new CreditCard();
		p1.pay();

		UPI p2 = new UPI();
		p2.pay();
	}
}
class Payment {
	void pay() {
		System.out.println("Making payment");
	}
}
class CreditCard extends Payment {
	void pay() {
		System.out.println("Payment using Credit Card");
	}
}
class UPI extends Payment {
	void pay() {
		System.out.println("Payment using UPI");
	}
}
