package numbers;

public class PowerOf_2 {

	public static void main(String[] args) {
		int num = 8;
		String result = ((num & num - 1) == 0) ? "Power of 2" : "Not power of 2";
		System.out.println(result);
	}

}
