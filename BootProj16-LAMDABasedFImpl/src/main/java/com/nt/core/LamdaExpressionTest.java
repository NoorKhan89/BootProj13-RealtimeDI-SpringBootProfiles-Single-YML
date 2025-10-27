package com.nt.core;

interface Arithemtic{
	public int add(int a , int b);
}
public class LamdaExpressionTest
{
public static void main(String args[]) 
{
	Arithemtic ar=(int a, int b)->
	{
		int c=0;
		c=a+b;
		return c;
	};
	System.out.println("Result1 "+ar.add(10, 20));
	
	System.out.println("------------------------");
	
	Arithemtic ar1=(int a, int b)->
	{
		int c=0;
		c=a+b;
		return a+b;
	};
	System.out.println("Result2 "+ar1.add(10, 20));
	System.out.println("------------------------");
	Arithemtic ar2=(int a, int b)->a+b;
	
	System.out.println("Result3 "+ar2.add(10, 20));
System.out.println("---------------");
	
	Arithemtic ar3=(int a, int b)->
	{
		return a+b;
	};
	System.out.println("Result4 "+ar3.add(10, 20));
	
System.out.println("---------------");
	
	Arithemtic ar4= (x, y)->
	{
		return x +y;
	};
	System.out.println("Result5 "+ar4.add(10, 20));
	
}
}
