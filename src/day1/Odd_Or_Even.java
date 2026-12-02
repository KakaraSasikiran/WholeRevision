package day1;

import java.util.Scanner;

public class Odd_Or_Even {

	void main() {
		
		/*
		 * I will take a value from user 
		 * and check is it even or not
		 * scanning:- 
		 * Scanner=> read values from keyboard
		 * */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any Value");
		int n = sc.nextInt();//25
		System.out.println("Entered Value:"+n);
		if (n%2==0) {
			System.out.println(n+" is Even");
		}
		else {
			System.out.println(n+" is Odd");
		}
	}
}
