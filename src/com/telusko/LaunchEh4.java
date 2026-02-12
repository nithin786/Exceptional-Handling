package com.telusko;

import java.util.Scanner;

class Demo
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
		}catch (Exception e) {
			System.out.println("caught in demo it self");

		}

	}
	public void show() {
		disp();
	}
}
public class LaunchEh4 
{

	public static void main(String[] args) 
	{
		
		Demo demo = new Demo();
		demo.disp();
	}

}
