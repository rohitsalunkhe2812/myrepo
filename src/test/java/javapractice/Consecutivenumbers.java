package javapractice;

import java.util.TreeSet;

public class Consecutivenumbers {

	public static void main(String[] args) {
		 int[] arr = {2, 4, 7, 6, 7, 2, 5, 1, 4, 3};


		 TreeSet<Integer> set = new TreeSet<>();

	        for (int num : arr) {
	            set.add(num);
	        }

	        System.out.println("Consecutive numbers:");
	        for (int num : set) {
	            System.out.print(num + " ");
	        }
		}

	}


