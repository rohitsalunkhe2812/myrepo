package stringjava;

public class StringExample {

	public static void main(String[] args) {
	
		
		String s="ganesh";

     
	   char countG=s.charAt(0);
	   int count = 0;
	   for (int i=0; i<=s.length()-1;i++){
		   if (s.charAt(i)==countG)
		   count++;
		   
	   }
	 
	System.out.println(count);

	}
	
}
