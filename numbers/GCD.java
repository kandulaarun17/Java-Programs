package numbers;

public class GCD {

	public static void main(String[] args) {
		int a = 12;
		int b = 30;
		int hcf = 0;
		int lcm = 0;
		for (int i = 1; i < Math.max(a, b); i++) {
			if ((a % i == 0) && (b % i == 0)) {
				hcf = i;
			}
		}
		lcm = (a * b) / hcf;
		System.out.println(lcm);
		System.out.println(hcf);
	}

}
