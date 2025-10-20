package mypackage;

public class PrintSeriesOfEvenAndOdd {

	public static int Odd(int number) {
		return number;
	}

	public static boolean Even(int number) {
		if (number % 2 == 0) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		for (int i = 1; i <= 50; i++) {
			if (Even(i)) {
				System.out.println(i + " is Even number");
			}else {System.out.println(i + " is Odd number");}
			
		}

	}
}
