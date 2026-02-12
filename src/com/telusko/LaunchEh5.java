package com.telusko;

import java.util.Scanner;

class Demo1
{
	public void disp() throws ArithmeticException
	{
	
			System.out.println(" Appllication started");
			Scanner scanner = new Scanner(System.in);
			
			System.out.println("Enter the numerator for devision");
			int num1=scanner.nextInt();
			
			System.out.println("Enter the Denominator for devision");
			int num2=scanner.nextInt();
			
			int res=num1/num2;
			System.out.println("The Result is : "+res);
	}	

}
public class LaunchEh5 
{

	public static void main(String[] args) 
	{
		try {
		Demo1 demo = new Demo1();
		demo.disp();
		}catch (Exception e) {
			System.out.println("handled in main method");

		}
	}

}
