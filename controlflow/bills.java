package com.controlflow;

public class bills {
	public static void main(String[] args) {
		double bill=150;
		if(bill<=100) {
			System.out.println(bill*5+" Rupees");
		}
		else if(bill<=200) {
			System.out.println(bill*7+" Rupees");
		}
		else {
			System.out.println(bill*10+" Rupees");
		}
	}

}
