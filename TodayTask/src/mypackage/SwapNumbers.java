package mypackage;

public class SwapNumbers {

	public static void main(String[] args) {
		// Swap two numbers without using third variable
		int a = 5, b = 10;
		a = a + b; // 10+5 = 15
		b = a - b; // 15-10 = 5
		a = a - b; // 15-5 = 10
		System.out.println(" a : " + a + " and b : " + b);

		// Swap two numbers using temp variable
		int x = 20, y = 30, temp;
		temp = x;
		x = y;
		y = temp;
		System.out.println(" x : " + x + " and y : " + y);

		// using XOR operations
		
	}

}
