package day1;

public class Swap {

	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		System.out.println("Before A:"+a+" "+"Before B:"+b);
		a = a+b;//a=30
		b = a-b;//b=30-20=10=>b=10
		a = a-b;//a=30-10=20=>a
		System.out.println("After A:"+a+" "+"After B:"+b);
		
	}
}
