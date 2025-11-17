package p3;

public class P3_main {

	public static void main(String[] args) {
		int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		int sum = 0;
		int[][] matrix2 = matrix;
		
		//a
		/*
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				matrix[i][j] ++;
				System.out.println(matrix[i][j]);
			}
			System.out.println();
		}*/
		//b
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				sum += matrix[i][j];
			}
		}
		System.out.println(sum);

		//c
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				matrix[i][j] = matrix2[j][i];
			}
		}
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.println(matrix[i][j]);
			}
			System.out.println();
		}
	}

}
