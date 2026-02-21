package javapractice;

import java.util.ArrayList;
import java.util.List;

public class Arraylistexampls2 {

	public static void main(String[] args) {
		ArrayList<String> sr = new ArrayList<String>();
		
		String sr2 = "Today is Saturday";

		for (int i = 0; i < sr2.length(); i++) {
			String sr5 = Character.toString(sr2.charAt(i)); 
			sr.add(i, sr5);
		}

		  for(String sr6 :sr.reversed()) {
		  
		  System.out.print(sr6); 
		  }
		 

		
	}

}
