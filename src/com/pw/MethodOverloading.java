package com.pw;

class Calculator1
{
	public void add(int a, int b) {
		System.out.println("int-int argument");
	}
	
	public void add(float a, float b) {
		System.out.println("float-float argument");
	}
	
	public void add(double a, double b) {
		System.out.println("double-double argument");
	}
}
public class MethodOverloading {

	public static void main(String[] args) {
		
		Calculator1 calc = new Calculator1();
		
		calc.add(10, 20);
		calc.add(5.3f, 2.5f);
		calc.add(5.5, 8.0);
	}

}
