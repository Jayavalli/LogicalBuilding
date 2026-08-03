package com.basic;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 10;
		int result = 1;
		if(number==0) {
			System.out.println("factorial is: "+result);
		}
		else {
			for(int i=1; i<=number; i++) {
				result = result*i;
				//System.out.println(result);
			}
		System.out.println("factorial is: "+result);
		}

	}

}
