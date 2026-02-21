package stringjava;

public class Stringimutable {

	public static void main(String[] args) {
		String s="Rohit";
		System.out.println(s);
		String ss=s.concat(" Salunkhe");
		System.out.println(ss);
		System.out.println(s.hashCode());
		System.out.println(ss.hashCode());
		
		//String Method.
		String s1="Welcome to Java";
		char s2=s1.charAt(5);
		
		System.out.println("----------------------");
	
		System.out.println(s2);
		
		System.out.println(s1.length());
		
        System.out.println(s1.compareTo("Welcome to world of Java"));;
	}

}
