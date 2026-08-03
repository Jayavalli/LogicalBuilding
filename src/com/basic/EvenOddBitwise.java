package com.basic;

public class EvenOddBitwise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number = 101;
		if((number&1) == 1) {
			System.out.println("Number is odd");
		}
		else
			System.out.println("number is even");
	}

}
