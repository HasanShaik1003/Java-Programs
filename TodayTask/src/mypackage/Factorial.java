package mypackage;

public class Factorial {

	public static void main(String[] args) {
		// Factorial
		int number = 3;
		int fact = 1;
		for (int i = 1; i <= number; i++) {
//			System.out.println(i);
			fact = fact * i;
		}
		System.out.println("factorial of "+ number + " is " + fact);

	}
}