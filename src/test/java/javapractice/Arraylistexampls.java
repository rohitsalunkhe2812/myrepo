package javapractice;

public class Arraylistexampls {

	public static void main(String[] args) {

        String[] rivers = {"Krishna", "Ganga", "Koyana", "Yamuna", "Bhima"};

        for (String river : rivers) {

            if (river.equals("Koyana")) {
                
                String reversed = "";
                for (int i = river.length() - 1; i >= 0; i--) {
                    reversed = reversed + river.charAt(i);
                }
                System.out.println(reversed);
            } else {
               
                System.out.println(river);
            }

        }
	}
}


