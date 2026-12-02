package rough;

public class Prime {

	void main() {
		
		int n = 17;
		int count = 0;
		for(int i=1;i<=n;i++) {
			if (n%i==0) {
				count++;
			}
		}
		System.out.println(count==2?"Prime":"Not prime");
	}
}
