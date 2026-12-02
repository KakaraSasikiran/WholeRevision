package rough;

import java.util.Scanner;

public class Even_Or_Odd {

	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Value");
		int n = sc.nextInt();
		if (n%2==0) {
			System.out.println(n+" is even");
		}
		else {
			System.out.println(n+" is odd");
		}
		
	}
}
