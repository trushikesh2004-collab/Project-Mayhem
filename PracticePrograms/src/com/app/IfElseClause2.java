package com.app;

import java.util.Scanner;

public class IfElseClause2 {

	public static void main(String args[])
	{
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.println("Enter age : ");
	    int i = sc.nextInt();
	    
	    if(i>=18)
	    {
	    	System.out.println("Adult");
	    }
	    else {
	    	   System.out.println("Teenager");
	    }
	}
}
