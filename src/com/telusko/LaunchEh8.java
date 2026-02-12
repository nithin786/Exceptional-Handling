package com.telusko;

import java.util.Scanner;
class InvalidCustomerException extends Exception{
	
}
class Atm
{
	int accNum=1111;
	int password=2222;
	
	int acc;
	int pws;
	
	public void input() 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the account number for login");
		acc=scanner.nextInt();
		
		System.out.println("Enter the password to login");
		pws=scanner.nextInt();
		
	}
	public void verify() throws InvalidCustomerException 
	{
		if(accNum==acc && password==pws) 
		{
			System.out.println("Login successfull Enjoy with the transactions");

		}
		else 
		{	//InvalidCustomerException ice=new InvalidCustomerException();
			System.out.println("Credentials are incorrect ");
			throw new InvalidCustomerException();

		}
	}
	
}
class Bank
{
	public void iniate()
	{
		Atm atm = new Atm();
		try 
		{
			atm.input();
			atm.verify();
		}
		catch (InvalidCustomerException ice) 
		{
			try 
			{
				atm.input();
				atm.verify();
			}
			catch (InvalidCustomerException ie) 
			{
				try 
				{
					atm.input();
					atm.verify();
				}
				catch (InvalidCustomerException ic) 
				{
					System.out.println("Your a legend! come back with credentials");

				}
			}
		}
	}
}

public class LaunchEh8 
{

	public static void main(String[] args) 
	{
		Bank bank = new Bank();
		bank.iniate();

	}

}
