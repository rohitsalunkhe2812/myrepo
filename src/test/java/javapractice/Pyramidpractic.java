package javapractice;

public class Pyramidpractic {

	public static void main(String[] args) {
		int x=7;
		for(int i=1;i<=x;i++) {
			for(int j=1;j<=x-i;j++) {//6
				System.out.print(" $ ");
				}
				for(int k=1;k<=2*i-1;k++) {
					System.out.print(" * ");
				}
				for(int l=1;l<=x-i;l++) {//6
					System.out.print(" $ ");
				}
					System.out.println();
				}
			}
		

	}


