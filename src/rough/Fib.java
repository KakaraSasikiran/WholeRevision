package rough;

public class Fib {

	int fib(int n) {
		if (n<=1) {
			return  n;
		}
		return  fib(n-1)+fib(n-2);
		/*
		 * fib(3-1)+fib(3-2)=> fib(2)+fib(1)=>fib(1)+fib(0)
		 * 
		 * 
		 * */
	}
	void main() {
		System.out.println(fib(3));
		
	}
}
