package stringjava;

public class Demo {

	public static void main(String[] args) {
		String r="Rohit";
		try {
		for(int i=r.length()-1;i>=0; i--){
			
		System.out.print(r.charAt(i));
		}
		}
		catch (Exception e){
			System.out.println("Eneter the Lenght-1 for get intex lenth" );
			
		}
		finally {
			System.out.println("Finaly Excuted");
		}
			
			

	
	}
}
		


