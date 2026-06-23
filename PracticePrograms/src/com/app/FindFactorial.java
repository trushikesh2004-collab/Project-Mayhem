package com.app;

import java.util.Scanner;

public class FindFactorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int i , fact=1;
     
     Scanner sc = new Scanner(System.in);
     
     System.out.println("Enter Any Number : ");
     int num = sc.nextInt();
     
     for(i=1; i<=num ; i++)
     {
    	    fact = fact * i ;
    	    
    	    System.out.println("The Factorial Of The Given Number :" +fact);
     }
	}

}
