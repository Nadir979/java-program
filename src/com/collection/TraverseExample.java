package com.collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.TreeSet;

public class TraverseExample {

	public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>();
		names.add("Nadir");
		names.add("Sitara");
		names.add("Roshni");
		names.add("Vandna");
		names.add("Vishant");
		
		// for each loop
		for(String str: names) {
			System.out.print(str +"\t" + str.length()+ "\t");
			StringBuffer sbr = new StringBuffer(str);
			System.out.println(sbr.reverse());
		}
		
		System.out.println("_____________________");
		
		// traversing using ITERATOR: forward traversing
		Iterator<String> itr = names.iterator();
		
		while(itr.hasNext()) {
			String next = itr.next();
			System.out.println(next);
		}
		
		System.out.println("+++++++++++++++++++++");
		
		// backward traversing of collection List Iterator
		ListIterator<String> litr = names.listIterator(names.size());
		
		while(litr.hasPrevious()) {
			String previous = litr.previous();
			System.out.println(previous);
		}
		
		System.out.println("+++++++FOR EACH METHOD++++++++++");
		
		// forEach method
		names.forEach(e->{
			System.out.println(e);
		});
		
		
		System.out.println("+++++++TREE SET (Sorting of element)++++++++");
		
		TreeSet<String> set = new TreeSet<>();
		set.addAll(names);
		set.forEach(e->{
			System.out.println(e);
		});

	}

}
