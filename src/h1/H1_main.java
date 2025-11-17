package h1;

public class H1_main {

	public static void main(String[] args) {
		int[] myArray = {5, 6, 7, 10, 0, 1, 2, 3, 80};
		int temp = 0;
		for (int i = 0; i < myArray.length / 2 ; i++) {
			temp = myArray[i];
			myArray[i] = myArray[myArray.length - 1 - i];
			myArray[myArray.length - 1 - i] = temp;
		}

		for (int i = 0; i < myArray.length; i++) {
			System.out.println(myArray[i]);
		}
	}

}
