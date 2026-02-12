package com.telusko;

import java.util.Scanner;

public class LaunchEh1 {

	public static void main(String[] args) 
	{
		System.out.println("Maths Appllication started");
		Scanner scanner = new Scanner(System.in);
		try {
			System.out.println("Enter the numerator for devision");
			int num1=scanner.nextInt();
			
			System.out.println("Enter the Denominator for devision");
			int num2=scanner.nextInt();
			
			int res=num1/num2;
			System.out.println("The Result is : "+res);
		}catch (ArithmeticException e) {
			System.out.println("enter the denominator above 0");

		}
		
		System.out.println("Maths Appllication ended");


	}

}
