package javapractice;

import java.util.ArrayList;

public class Pyramidpattern {

	public static void main(String[] args) {
	       
		int x = 5;

		for (int i = 1; i <= x; i++) {            // row loop

		    for (int j = 1; j <=x-i; j++) {    // space loop x - i
		        System.out.print("   ");
		    }

		    for (int k = 1; k <= (2 * i - 1); k++) { // star loop
		        System.out.print(" * ");
		    }

		    System.out.println();                 // new line
		}


	}	      
}
	

	


