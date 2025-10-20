package mypackage;

public class PrimeNumber {

	public static boolean isPrime(int number) {
		for(int i=3; i<=number/2 ; i++) {
			if(number % i == 0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		System.out.println(isPrime(2));

	}

}
