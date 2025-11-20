package h3;

public class H3_main {
	public static void main(String[] args) {

		int[][] einheiten = new int[2][15];

		einheiten[0] = new int[] { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1 };

		int input = 6279;
		int index = 0;

		while (index < 15 && input > 0) {

			if (einheiten[0][index] <= input) {
				einheiten[1][index]++;
				input -= einheiten[0][index];
			} else {
				index++;
			}
		}

		System.out.print("Zeile 0: [ ");
		for (int y : einheiten[0]) {
			System.out.print(y + " ");
		}
		System.out.println("]");

		System.out.print("Zeile 1: [ ");
		for (int y : einheiten[1]) {
			System.out.print(y + " ");
		}
		System.out.println("]");

	}
}
