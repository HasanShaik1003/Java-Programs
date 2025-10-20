package mypackage;

public class ReverseString {

	public static void main(String[] args) {
		String givenString = "Hello World";
		String result = "";
		for (int i = 0; i < givenString.length(); i++) {
			result = givenString.charAt(i) + result;
		}
		System.out.println("Reversed String : " + result);

	}

}
