package stringjava;

public class Interface {

	public static void main(String[] args) {
		
		Payments p1 = new CreditCardPayment();
        p1.pay(5000);
        Payments p2=new UPIPayment();
        p2.pay(10000);
	}

}

interface Payments{
    void pay(int amount);  
}

class CreditCardPayment implements Payments {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
class UPIPayment implements Payments {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}


