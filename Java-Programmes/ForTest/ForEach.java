public class ForEach {

	public static void main(String[] args) {
		int[] arr = new int[5];
		arr[0] = 3;
		arr[1] = 5;

		for (int i : arr) {
			System.out.println("i is " + i);
		}
	}

}
