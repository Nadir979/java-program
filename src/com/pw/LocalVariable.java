package com.pw;

class Calculator
{
	
	public void add(int a, int b) {
		int res = a + b;
		System.out.println("The sum is: " + res);
	}
}
public class LocalVariable {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		c.add(10,20);
	}

}
