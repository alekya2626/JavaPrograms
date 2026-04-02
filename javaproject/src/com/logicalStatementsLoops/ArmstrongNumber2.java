package com.logicalStatementsLoops;

import java.util.Scanner;

//Armstrong Number 153 = 1^3 + 5^3 + 3^3 number == sum
//153,370,1,0,371,407,1634,8208,9474
public class ArmstrongNumber2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number");
		int num = sc.nextInt();

		String s = Integer.toString(num);
		int count = s.length();
		int r = 0;
		int sum = 0;
		int num2 = num;

		while (num != 0) {
			r = num % 10;
			num = num / 10;
			sum = (int) (sum + Math.pow(r, count));

		}
		if (num2 == sum) {
			System.out.println("Given Number is Armstrong Number");
		} else {
			System.out.println("Given Number is Not Armstrong Number");

		}
		System.out.println("Count is :" + count);
		sc.close();

	}

}
