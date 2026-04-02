package com.logicalStatementsLoops;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int n = sc.nextInt();
		int sum = 0;
		
		int temp = n;
		
		while(n!=0) {//153 = 1*1*1 + 5*5*5 + 3*3*3
			int digit = n%10;
			sum = digit*digit*digit +sum;
			n = n/10;
		}
		
		if(temp == sum) {
			System.out.println(" Armstrong");
		}else {
			System.out.println("Not Armstrong");
		}
		sc.close();
	}

}
