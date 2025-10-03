package com.collection;

import java.util.HashMap;

public class MapExample {

	public static void main(String[] args) {
		
		HashMap<String,Integer> courses = new HashMap<>();

		// adding elements
		courses.put("Core Java", 4000);
		courses.put("Basic Python", 3500);
		courses.put("Spring", 8000);
		courses.put("Android", 4000);
		courses.put("Android", 6000);
		courses.put("PHP", 2000);
		
//		System.out.println(courses);
		
		for(HashMap.Entry<String, Integer> c : courses.entrySet()) {
			System.out.println(c.getValue());
		}
	}

}
