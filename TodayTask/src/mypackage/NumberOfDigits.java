package mypackage;

public class NumberOfDigits {

	public static void main(String[] args) {
		int number = -200, counter = 0;
		if (number < 0) {
			number *= -1;
		}else if (number == 0) {
			number = 1;
		}
		while (number > 0) {
			number = number / 10;
			counter++;
		}
		System.out.println("Number of Digits in given Number : " + counter);
	}

}
