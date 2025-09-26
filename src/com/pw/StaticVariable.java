package com.pw;

class LoanApp
{
	// static variable
	static float rateOfInterest = 9.5f;
}

public class StaticVariable {

	public static void main(String[] args) {
		
		System.out.println(LoanApp.rateOfInterest); // using class name -> it is good practice
		System.out.println(new LoanApp().rateOfInterest);  // using reference of the object
		
	}

}
