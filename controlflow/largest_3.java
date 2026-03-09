package com.controlflow;

public class largest_3 {
	public static void main(String[] args) {
		int a= 23;
		int b=34;
		int c=45;
		if(a>b && a>c){
			System.out.println("A is greater  "+a);
		}
		else if(b>a && b>c) {
			System.out.println("B is greater  "+b);
		}	
		else {
			System.out.println("C is greater  "+c);
		}
	}

}
