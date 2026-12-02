package day1;

public class Prime {

	void main() {
		int min = 1;
		int max = 10;
		int count = 0;
		for(int i=min;i<=max;i++) {
			if (max%i==0) {
				count+=1;
			}
			
		}
		for(int i=min;i<=max;i++) {
			if (count==2) {
				System.out.println(i);
			}
		}
	}
}
