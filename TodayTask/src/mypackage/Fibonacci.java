package mypackage;

public class Fibonacci {

	public static void main(String[] args) {
		// 0 1 1 2 3 5 8 13
		int first = 0, second = 1, next;
		int number = 10;
		for (int i = 0; i <= number; i++) {
			System.out.println(first);
			next = first + second;
			first = second;
			second = next;
		}

	}

}
