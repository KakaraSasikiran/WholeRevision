package rough;

public class Swap {

	int fact(int n) {
		if(n==0||n==1) {
			return 1;
		}
		return n*fact(n-1);
	}
	void main() {
		int a = 10;
		int b = 2;
		int last,rev = 0;
		System.out.println("Before:"+"A:"+a+"B:"+b);
		a = a+b;
		b = a-b;
		a = a-b;
		System.out.println("A: "+a+" B: "+b);
		System.out.println(fact(5));
		int n = 121;
		while(n!=0) {
			last = n%10;
			rev = rev*10+last;
			n/=10;
		}
		System.out.println(rev);
		
	}
}
