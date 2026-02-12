package com.telusko;
class Telusko
{
	public void disp() 
	{
		disp();
		System.out.println("Hello Aliens ");

	}
}
public class LaunchRuntimeError 
{

	public static void main(String[] args) 
	{
		Telusko telusko = new Telusko();
		telusko.disp();


	}

}
