package com.telusko;

import java.util.Scanner;
class UnderAgeException extends Exception
{
	public UnderAgeException(String msg) {
		super(msg);
	}
}
class OverAgeException extends Exception
{
	public OverAgeException(String msg) {
		super(msg);
	}
}
class Applicant
{
	int age;
	public void input() 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Kindly enter the age");
		age=scanner.nextInt();

	}
	public void verify() throws UnderAgeException, OverAgeException 
	{
		if(age<18) 
		{
			UnderAgeException uae = new UnderAgeException("you are too young have patiece");
			System.out.println(uae.getMessage());

			throw uae;
					
		}
		else if(age>60) 
		{
			OverAgeException oae = new OverAgeException("your old rest at home");
			System.out.println(oae.getMessage());

			throw oae;

		}
		else 
		{
			System.out.println("You can procced with the application");

		}
	}
}
class Rto{
	public void initiate() 
	{
		Applicant ap = new Applicant();
		try 
		{
		ap.input();
		ap.verify();
		}
		catch (UnderAgeException | OverAgeException e) 
		{
			try 
			{
			ap.input();
			ap.verify();
			}
			catch (UnderAgeException | OverAgeException q) 
			{
				System.out.println("please reach out to rto for further instigtion");

			}
		}
	}
}
public class LaunchEh9 
{

	public static void main(String[] args) 
	{
		Rto rto = new Rto();
		rto.initiate();

	}

}
