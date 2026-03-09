package com.controlflow;

public class eligible_loan {
	public static void main(String[] args) {
		int age= 50;
		int salary=50000;
		if(age >= 21 && salary >= 25000) {
            System.out.println("eligible for a loan");
        }
        else {
            System.out.println("You are not eligible for a loan");
        }
	}

}
