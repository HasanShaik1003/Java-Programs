package mypackage;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// 123 --> 321
//		Scanner scan = new Scanner(System.in);
//		int number = scan.nextInt();
		int number = 987654321, reminder, reverse = 0, duplicate;
		while (number > 0) {
			reminder = number % 10;
			reverse = reverse * 10 + reminder; 
			// number 123 0+3 = 3, number 12 3*10+2 32, number 1 32*10+ 1 321 , number 0
			number = number / 10;
		}
		System.out.println("Reverse Number of given Number: "+reverse);

	}

}
