package com.controlflow;

public class char_vowel_consonant {
	public static void main(String[] args){
		char ch='@';
		if(ch>='a' && ch<='z') {
			if(ch =='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				System.out.println("the character is vowel");
			}
			else {
				System.out.println("the character is consonant");
			} 
		}
		else if(ch>='0' && ch<='9') {
			System.out.println("the character is digit");
		}
		else {
			System.out.println("it is a special charachter");
		}
			
	}

}
