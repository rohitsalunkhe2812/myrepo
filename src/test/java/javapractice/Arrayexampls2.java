package javapractice;

import java.util.ArrayList;

public class Arrayexampls2 {

	public static void main(String[] args) {
		//{"Krishna", "Ganga", "Koyana", "Yamuna", "Bhima"}. 
		
		ArrayList<String> Revers1=new ArrayList<String>();
		Revers1.add("Krishna");
		Revers1.add("Ganga");
		Revers1.add("Koyana");
		Revers1.add("Yamuna");
		Revers1.add("Bhima");
		
		for(String rev:Revers1) {
			
			if(Revers1.equals("Koyana")) {
				String sr=Revers1.get(2);
				
			for(int i=sr.length()-1;i>=0;i--) {
				System.out.print(sr.charAt(i));
				
			}
			}
			else {
				
				System.out.println(rev);
			}
			
		}
		
		
		
		
		
		
		
		
		

	}

}
