package stringjava;

// Polymorphism withover riding 
public class Polymorphism {

	public static void main(String[] args) {
		Child Child=new Child();
		
		//Polymorphism Polymorphism=new Polymorphism();
		
		
		Child.testing(10,20);
		
		//Polymorphism.testing(10, 20);

	}
	
	void testing(int a,int b) {
		System.out.println(a+b); 
	}

}
class Child extends Polymorphism
{
	void testing(int a) {
		System.out.println(a); 
}
}
