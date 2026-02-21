package javapractice;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapMethods {

	public static void main(String[] args) {
		HashMap<Integer, String> city = new HashMap<>();
		city.put(1, "Pune");
		city.put(2, "Mumbai");
		city.put(3, "Delhi");
		city.put(4, "Hydrabad");
		city.put(4, "Bangalore"); 
		city.put(5, "Chennai"); 
		System.out.println(city);
		System.out.println("**********************************************");
		System.out.println("Returns value for the given key(2)="+ city.get(2));
		System.out.println("**********************************************");
		city.remove(5);
		System.out.println("Returns value for the Map Entries after Remove Method Key(5) :");
		System.out.println(city);
		System.out.println("**********************************************");
		System.out.println("Returns value for the given key(1)="+ city.containsKey(1)); 
		System.out.println("Returns value for the given key(6)="+ city.containsKey(6)); 
		System.out.println("**********************************************");
		System.out.println("Checks whether value exists:Pune ="+ city.containsValue("Pune")); // true
		System.out.println("**********************************************");
	
		System.out.println("Returns number of entries ="+ city.size());
		System.out.println("**********************************************");
		System.out.println("Checks whether map is empty = "+city.isEmpty());
		System.out.println("**********************************************");
		Set<Integer> keys = city.keySet();
		System.out.println("Returns all keys ="+keys);
		System.out.println("**********************************************");
		Collection<String> values = city.values();
		System.out.println("Returns all values ="+values);
		System.out.println("**********************************************");
		System.out.println("Returns key–value pairs = ");
		for (Entry<Integer, String> entry : city.entrySet()) {
		System.out.println(entry.getKey() + " = " + entry.getValue());
		}
		System.out.println("**********************************************");   
		System.out.println("Replaces value for given Key (4) " + city.replace(4, "Ahmedabad"));
		System.out.println("Returns value for the given key(4)="+ city.get(4));
		System.out.println("**********************************************");
		    
		}

		
		
	}


