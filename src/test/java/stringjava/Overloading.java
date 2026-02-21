package stringjava;

public class Overloading {

	public static void main(String[] args) {
		Atm atm =new Atm();
		atm.withdraw(10000);
		atm.withdraw(10000,"VISA","HDFC BANK");
		atm.withdraw(100000, "HDFC BANK");
	}
}
class Bank {

    void withdraw(int amount) {
        System.out.println("Withdraw amount: " + amount);
    }

    void withdraw(int amount,String bankName) {
        System.out.println("Withdraw using Cheque: " + amount);
    }
}
class Atm extends Bank {
	
	  void withdraw(int amount, String atmCard,String bankname) {
	        System.out.println("Withdraw using ATM: " + amount);
	    }
}
    