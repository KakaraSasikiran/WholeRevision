package day1;

public class Fib {

	static int fib(int n) {
		if(n<=1) return n;
		return  fib(n-1)+fib(n-2);
	}
	public static void main(String[] args) {
		
		/*
		 * 0 1 1 2 3 5 8
		 * 
		 * */
		for(int i=0;i<=5;i++) {
			System.out.print(fib(i)+" ");
		}
	}
}
