package com.collection;
import java.util.*;

public class Demo1 {

	public static void main(String[] args) {
		System.out.println("Welcome to Java Collection");

		/*
		 * 1) Type Safe - same type of elements (objects) are added to collection
		 * 
		 * 2) Untype safe - different types of elements can be added to collection
		 */
		
		// Type safe collection
		ArrayList<String> names = new ArrayList<>();
		names.add("Nadir");
		names.add("Sitara");
		names.add("Roshni");
		names.add("Vandna");
		names.add("Vandna");
		System.out.println(names);
		
		System.out.println(names.get(0));
		System.out.println(names.get(1));
		
		// Untype safe
//		LinkedList list = new LinkedList();
//		list.add("Sachin");
//		list.add(456);
//		list.add(456.32);
//		list.add(true);
//		System.out.println(list);
		
		names.remove("Roshni");
		System.out.println(names);
		
		System.out.println("Size: " + names.size());
		
		// Type ka equals method call karta hai checking karne ke liye
		System.out.println(names.contains("Nadir"));
		
		// check for empty
		System.out.println(names.isEmpty());
		
		// setting value
		// names.set(1, "Tara");
		names.add(1, "Lara");
		System.out.println(names);
		
		
		Vector<String> vector = new Vector<>();
		vector.addAll(names);
		
		System.out.println("Vector: " +vector);
		
		System.out.println("_______________________\n");
		
		HashSet<Double> nms = new HashSet<>();
		nms.add(14.14);
		nms.add(34.123);
		nms.add(235.41);
		nms.add(99.3);
		nms.add(5.3);
		
		System.out.println("Hash Set: " +nms);
		
		TreeSet<Double> tset = new TreeSet<>();
		tset.addAll(nms);
		System.out.println("Tree Set: " + tset);
	}

}
