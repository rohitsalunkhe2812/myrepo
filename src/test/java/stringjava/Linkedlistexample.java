package stringjava;

import java.util.LinkedList;

public class Linkedlistexample {

	public static void main(String[] args) {
		LinkedList<String> ar1=new LinkedList();
		ar1.add("Rohit");
		ar1.add("Govind");
		ar1.add("Akshay");
		ar1.add("Ganesh");
		
		
		System.out.println("ArrayList Elements :");
		
		System.out.println(ar1);
		
		System.out.println("ArrayList Elements after using  remove  Method :");
		ar1.remove(3);
		ar1.add(3, "Yogesh");
		
		System.out.print(ar1);
	
	}

}

