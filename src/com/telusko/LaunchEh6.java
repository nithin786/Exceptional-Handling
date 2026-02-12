package com.telusko;

import java.util.Scanner;

class Demo2
{
	public void disp() 
	{
		try {
			System.out.println(" Appllication started");
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Enter the numerator for devision");
			int num1=scanner.nextInt();
			
			System.out.println("Enter the Denominator for devision");
			int num2=scanner.nextInt();
			
			int res=num1/num2;
			System.out.println("The Result is : "+res);
		}catch (ArithmeticException e) {
			System.out.println("caught at demo");
			throw e;

		}
		finally {
			System.out.println("demo ended ");

		}
	}	

}
public class LaunchEh6 
{

	public static void main(String[] args) 
	{
		try {
		Demo2 demo = new Demo2();
		demo.disp();
		}catch (Exception e) {
			System.out.println("handled in main method");

		}
		System.out.println("App terminated ");

	}

}
