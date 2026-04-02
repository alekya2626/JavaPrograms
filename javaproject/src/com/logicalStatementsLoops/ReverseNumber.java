package com.logicalStatementsLoops;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();
		int temp = n;
		int r = 0;
		
		int rev = 0;
		int count = 0;
		int sum = 0;

		while (n != 0) {

			r = n % 10;
			n = n / 10;
			rev = rev * 10 + r;//reverse of number
			sum = sum +r;//Sum of Number
			count++;//Count of Number
		}
		System.out.println("Reverse Of Given Number =" + rev);
		System.out.println("Count Of Number "+count);
		
		if(temp == rev) {//Palindrome or not
			System.out.println(temp +" is Palindrome");
		}else {
			System.out.println(temp +" is Not Palindrome");
		}
		
		System.out.println("Sum Of the Number is :"+sum);
		sc.close();
	}
	

}
