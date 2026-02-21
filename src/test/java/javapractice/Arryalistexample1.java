package javapractice;

import java.util.ArrayList;


public class Arryalistexample1 {

	public static void main(String[] args) {
		 ArrayList<Integer> list = new ArrayList<>();
	        list.add(10);
	        list.add(20);
	        list.add(30);
	        list.add(20);
	        list.add(50);
	        list.add(20);
	        list.add(80);

	        int count = 0;

	        for (int num : list) {
	            if (num == 20) {
	                count++;
	            }
	        }

	        System.out.println("Occurrence of 20: " + count);
	        System.out.println(list);
	    }
	
		
		
	}


