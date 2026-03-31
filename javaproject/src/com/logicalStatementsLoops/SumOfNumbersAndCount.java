package com.logicalStatementsLoops;

public class SumOfNumbersAndCount {
     public static void main(String[] args) {
    	 System.out.println("Even Numbers");
    	 int count1 = 0;
    	 int sum = 0;
    	  for(int i = 1; i <= 50 ; i++) {
    		  if(i%2 == 0) {
    			  System.out.print(i+" ");
    			  sum = sum + i;
    			  count1++;
    			 
    			  
    		  }
    	  }
//    	  
    	  System.out.println("Odd Numbers");
    	  int sum1 = 0;
    	  int count2 = 0;
    	  for(int n = 1; n <= 50 ; n++) {
    		  if(n%2 == 1) {
    			  System.out.print(n+" ");
    			  sum1 = sum1 + n;
    			  count2++;
    			  
    		  }
    	  }
    	  System.out.println("-----------------------------");
    	  System.out.println("Sum of even numbers "+sum);
    	  System.out.println("Count is " +count1);
    	  
    	  System.out.println("-------------------------------------");
    	  System.out.println("Sum of odd numbers "+sum1);
    	  System.out.println("Count is " +count2);
    	  
     }
}
