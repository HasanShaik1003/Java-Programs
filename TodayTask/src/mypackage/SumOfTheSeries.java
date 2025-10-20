package mypackage;

public class SumOfTheSeries {

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			sum += i;
			System.out.print(sum+" ");
		}
		System.out.println("\n Total sum is : " + sum);
	}
}
