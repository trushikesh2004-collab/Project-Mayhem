package com.app;

import java.util.Scanner;

public class NestedIfElseClause {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the value of A :");
        int a = sc.nextInt();
        
        System.out.println("Enter the value of B :");
        int b = sc.nextInt();
        
        System.out.println("Enter the value of C :");
        int c = sc.nextInt();
        
        if(a>b&&a>c) {
        	
        	 System.out.println("A is Greater");
        }
        else if(b>a&&b>c)
        {
        	System.out.println("B is Greater");
        }
        else {
        	
        	System.out.println("C is Greater");
        }
	}

}
