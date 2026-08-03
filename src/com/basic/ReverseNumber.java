package com.basic;

public class ReverseNumber {

	public static void main(String[] args) {
	
		int number= -120;
		int reverseNumber=0;
		int lastDigit;
		
		while(number!=0) {
			lastDigit = number%10;
			System.out.println(lastDigit);
			reverseNumber = reverseNumber *10 + lastDigit;
			number= number/10;
		}
		
		System.out.println(reverseNumber);

	}

}
