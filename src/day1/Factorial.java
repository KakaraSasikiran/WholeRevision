package day1;

public class Factorial {

	static int Factorial(int n) {
		if (n==0||n==1) {
			return 1;
		}
		return n*Factorial(n-1);
	}
	public static void main(String[] args) {
		/*
		 * 3!=> n*(n-1)=>3*(3-1)=>3*2*1
		 * */
		int n = 3;
		System.out.println(Factorial(2));
	}
}
