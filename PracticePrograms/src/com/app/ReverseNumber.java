package com.app;

import java.util.Scanner;

public class ReverseNumber 
{
     public static void main(String args[])
     {
	       int i , rev=0,rem;	
	       
	       Scanner sc = new Scanner(System.in);
	       System.out.println("Enter Number : ");
	       i=sc.nextInt();
	       
	       while(i!=0)
	       {
	    	      rem= i % 10;
	    	      rev= rev*10 + rem;
	    	      i= i/10;
	    		       }
	       System.out.println("Reverse Number :"+rev);

	}
}
