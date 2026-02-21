package stringjava;

public class Stringmethodexample {

	private static final char Output = 0;

	public static void main(String[] args) {
		
		 String str = "KolHApur";
	        int count = 0;

	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            
	            if (Character.isUpperCase(ch)) {
	                count++;
	            }
	        }

	        //System.out.println("Number of capital letters: " + count);
	        
	       
	        
	   
	        
	        String str1 = "india";
	        String Output = "";

	        for (int i = 0; i < str1.length(); i++) {
	            char ch = str1.charAt(i);

	            if (ch == 'i') {
	            	Output = Output + Character.toUpperCase(ch);
	            } else {
	                Output = Output + ch;
	            }
	        }

	        System.out.println(Output);
	        
	       
	        
	        
	        
	        
	        
	        
	        
	        String str2 = "INDia";
	        String output1 = "";

	        for (int i = 0; i < str2.length(); i++) {
	            char ch = str2.charAt(i);

	            if (Character.isUpperCase(ch)) {
	            	output1 = output1 + Character.toLowerCase(ch);
	            } else if (Character.isLowerCase(ch)) {
	            	output1 = output1 + Character.toUpperCase(ch);
	            } else {
	            	output1 = output1 + ch;
	            }
	        }
	        //System.out.println(output1);
	        
	        
	        
	        
	        
	        
	        
	        String str3 = "This is India";
	        int count1 = 0;

	        for (int i = 0; i < str3.length(); i++) {
	            char ch = str3.charAt(i);

	            if (ch == 'i') {
	                count1++;
	            }
	        }
	       // System.out.println("Occurrence of 'i' is: " + count1);
	}

}
