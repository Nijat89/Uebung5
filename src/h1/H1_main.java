package h1;

public class H1_main {

	public static void main(String[] args) {

		int[] myArray = { 4, 5, 6, 7, 10 };
		int[] rückwärts = new int[myArray.length];

		int j = 0;
		for (int i = myArray.length - 1; i >= 0; i--) {
			rückwärts[j] = myArray[i];
			j++;
		}
		System.out.print("Reversed Array: [ ");
		for (int newArray : rückwärts) {
			System.out.print(newArray + " ");
		}
		System.out.println("]");
	}

}
