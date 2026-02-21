package stringjava;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListexampls {

	public static void main(String[] args) {
		ArrayList<Integer> ar=new ArrayList();	
		ar.add(10);
		ar.add(100);
		ar.add(100);
		ar.add(null);
		ar.add(50);
		ar.add(30);
		
		System.out.println("ArrayList Elements :");
		System.out.println(ar);
		System.out.println("ArrayList Elements after Remove Method :");
		ar.remove(3);
		ar.add(3,30);
		System.out.println(ar);
		
		Iterator it=ar.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}

}
