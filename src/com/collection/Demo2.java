package com.collection;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;

public class Demo2 {

	public static void main(String[] args) {
		
		ArrayList<String> studentsName = new ArrayList<>();
		studentsName.add("Raghav");
		
		System.out.println("===== LIST INTERFACE =====");
		
		// Array List
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		System.out.println("ArrayList: "+list);
		
		list.add(50);
		System.out.println("\nArray list after adding 50: " +list);
		
		list.add(5, 60);
		System.out.println("\nAdding 60 at 5th position: " +list);
		
		List<Integer> newList = new ArrayList<>();
		newList.add(150);
		newList.add(160);
		
		list.addAll(newList);
		System.out.println("\nCreating new list and adding all elements of list in new list: " +list);
		
		System.out.println("\nGetting element which is on first index: "+list.get(1));
		
		list.set(2, 130);
		System.out.println("\nSet 130 on 2nd index: " +list);
		
		// Linked List
		List<String> linkedList = new LinkedList<>();
		linkedList.add("Java");
		linkedList.add("Python");
		linkedList.add("C++");
		linkedList.add("JavaScript");
		System.out.println("\nLinkedList: " + linkedList);
		
		// Vector
		Vector<Integer> vector = new Vector<>();
		vector.add(10);
		vector.add(20);
		vector.add(30);
		System.out.println("Vector: " + vector);
		
		
		System.out.println("\n===== SET INTERFACE =====");
		
		// Hash Set
		Set<String> hashSet = new HashSet<>();
		hashSet.add("Netlink");
		hashSet.add("Netseed");
		hashSet.add("Lumenore");
		hashSet.add("Netlink"); // duplicate ignored
		System.out.println("HashSet: " + hashSet); // unordered, no duplicate
		
		
		// LinkedHashSet
		Set<String> linkedHashSet = new LinkedHashSet<>();
		linkedHashSet.add("One");
		linkedHashSet.add("Two");
		linkedHashSet.add("Three");
		linkedHashSet.add("Four");
		System.out.println("LinkedHashSet: " + linkedHashSet); // maintains insertion order
		
		
		// TreeSet
		Set<Integer> treeSet = new TreeSet<>();
		treeSet.add(50);
		treeSet.add(10);
		treeSet.add(30);
		treeSet.add(20);
		treeSet.add(40);
		System.out.println("TreeSet (sorted): " + treeSet);
		
		
		System.out.println("\n===== QUEUE INTERFACE =====");
		
		// PriorityQueue
		Queue<Integer> pq = new PriorityQueue<>();
		pq.add(40);
		pq.add(10);
		pq.add(30);
		pq.add(20);
		System.out.println("PriorityQueue: " + pq);
		System.out.println("PriorityQueue poll method: " + pq.poll());
		System.out.println("PriorityQueue after poll: " + pq);
		
		
		// ArrayDeque
		Deque<String> deque = new ArrayDeque<>();
		deque.add("First");
		deque.add("Second");
		deque.addFirst("Zero"); 
		deque.addLast("Third");
		System.out.println("ArrayDeque: " + deque);
		deque.removeFirst();
		System.out.println("ArrayDeque after remove first element: " + deque);
		
	}

}
