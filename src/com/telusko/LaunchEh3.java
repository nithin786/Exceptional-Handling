package com.telusko;

import java.util.Scanner;

public class LaunchEh3 
{

	public static void main(String[] args) 
	{
		System.out.println(" Appllication started");
		Scanner scanner = new Scanner(System.in);
		try {
			System.out.println("Enter the numerator for devision");
			int num1=scanner.nextInt();
			
			System.out.println("Enter the Denominator for devision");
			int num2=scanner.nextInt();
			
			int res=num1/num2;
			System.out.println("The Result is : "+res);
			
			System.out.println("Enter the size of an Array");
			int size=scanner.nextInt();
			int arr[]=new int[size];
			
			
			System.out.println("Enter the element to be added");
			int elem=scanner.nextInt();
			
			System.out.println("Enter the index / position of the array");
			int index=scanner.nextInt();
			arr[index]=elem;
			System.out.println("Date entered successfully");
		}catch (ArithmeticException e) {
			System.out.println("enter the value above zero");

		}
		catch (NegativeArraySizeException e) {
			System.out.println("enter the positive array size");

		}
		catch (IndexOutOfBoundsException e) {
			System.out.println("enter the number within the index");

		}
		catch (Exception e) {
			
		}
		System.out.println("Appllication ended");

	}

}
