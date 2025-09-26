package com.pw;

class Person  // Base class/Parent class/Super class
{
	// instance variable
	public String name;
	public String address;
	public int age;
}

class Students extends Person  // Derived class/Child class/Sub class
{
	public int marks;
	public String grade;
	
	//Constructor
	Students(String name, String address, int age, int marks, String grade){
		this.name = name;
		this.address = address;
		this.age = age;
		this.marks = marks;
		this.grade = grade;
	}
	
	
	// Normal method
	public void disp() {
		System.out.println("Name is: " + name);
		System.out.println("Address is: " + address);
		System.out.println("Age is: " + age);
		System.out.println("Marks is: " + marks);
		System.out.println("Grade is: " + grade);
	}
}

public class Inheritance {

	public static void main(String[] args) {
		
		Students stud = new Students("nadir", "abc", 24, 25, "B");
		stud.disp();
	}

}
