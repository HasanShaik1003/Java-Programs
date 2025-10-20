package mypackage;

public class CheckPalindromeNumber {

	public static void main(String[] args) {
		// 121 --> 121
		int number = 125, reverse = 0, reminder, duplicate, original;
		original = number;
		while (number > 0) {
			reminder = number % 10;
			reverse = reverse * 10 + reminder;
			number = number / 10;
		}
		
		if(original == reverse) {
			System.out.println("Given number is Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}

	}

}
