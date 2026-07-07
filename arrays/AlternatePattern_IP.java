package arrays;

public class AlternatePattern_IP {

	public static void main(String[] args) {
		int high = 100;
		int low = 10;
		while (high > low) {
			System.out.print(high + " " + low + " ");
			high -= 10;
			low += 10;
			if (high == low) {
				System.out.print(high + " ");
			}
		}

	}

}
