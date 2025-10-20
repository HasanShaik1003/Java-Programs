package mypackage;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int number = 13, arm = 0, reminder, original;
		original = number;
		while (number > 0) {
			reminder = number % 10;
			arm = arm + reminder * reminder * reminder;
			number = number / 10;
		}
		if (original == arm) {
			System.out.println("It's Armstrong Number");
		}else {
			System.out.println("Not Armstrong Number");
		}

	}

}
