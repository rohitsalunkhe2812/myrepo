package stringjava;

public class ThrowsExample {
	void test() throws ArithmeticException,ArrayIndexOutOfBoundsException{

        int arr[] = {10,20,30,40};
        try {
        System.out.println(arr[5]);
        }
        catch (Exception e) {
            System.out.println("Exception handled");
        }
    }
	public static void main(String[] args) {
		ThrowsExample ThrowsExample=new ThrowsExample();
			
	    ThrowsExample.test();
        }
	}

