package com.pw;

// Exposing the set of services but hiding the internal implementation
abstract class Persons
{
	String name;
	int age;
	float height;
	
	Persons(String name, int age, float height){
		this.name = name;
		this.age = age;
		this.height = height;
	}	
}

class Students1 extends Persons
{
	int marks;
	float avg;
	
	Students1(String name,int age,float height,int marks, float avg){
		// to call parameterized constructor of parent from child class
		super(name,age,height);
		
		this.marks = marks;
		this.avg = avg;
	}
	
	public void display() {
		System.out.println("Name is: " + name);
		System.out.println("Age is: " + age);
		System.out.println("Height is: " + height);
		System.out.println("Marks is: " + marks);
		System.out.println("Avg is: " + avg);
	}
}

public class Abstract {

	public static void main(String[] args) {
		Students1 student = new Students1("nadir",51,5.0f,85,53.5f);
		student.display();
	}

}
