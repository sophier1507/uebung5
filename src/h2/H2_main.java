package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		int n = 33, digits = 9;
		int[] a = new int[9];
		int n_copy = n;
		//System.out.println(Arrays.toString(a));
		digits = 1;
		while (n_copy / 10 != 0) {
			digits++;
			n_copy /= 10;
		}
		System.out.println(digits);
		for (int i = a.length - 1; i > (a.length - digits - 1); i--) {
			a[i] = n % 10;
			n /= 10;
		}
		System.out.println(Arrays.toString(a));
	}

}
