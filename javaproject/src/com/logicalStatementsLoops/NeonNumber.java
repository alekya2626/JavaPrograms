package com.logicalStatementsLoops;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = sc.nextInt();
		int sum = 0;
		int r = 0;
		int sqr = n*n;
		while(sqr!= 0) {  
			r = sqr%10;
			sum= sum +r;
			sqr = sqr/10;
			
			
		}
		if(sum == n) {
			System.out.println("Number Is Neon");
		}else {
			System.out.println("Number is not Neon");
		}
		sc.close();

	}

}
