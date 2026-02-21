package stringjava;

public class Encapsulation {

	public static void main(String[] args) {
		
		 BankAccount account = new BankAccount();

	        account.deposit(5000);  

	        System.out.println("Account Balance: " + account.getBalance());
	}

}
class BankAccount {

    
    private int balance;
   
    public void deposit(int amount) {
        
            balance = balance + amount;      
    }
    public double getBalance() {
        return balance;
    }
}

 