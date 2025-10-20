package mypackage;

import java.util.HashMap;
import java.util.Map;

public class SameProgram {

	public static void main(String[] args) {
		// Given String
		String givenString = "Hello World";
		Map<Character, Integer> dict = new HashMap<Character, Integer>();
		char[] myCharArray = givenString.toCharArray();
		for (char myChar : myCharArray) {
			// remove the spaces
			if (myChar == ' ') {
				continue;
			}
			if(dict.containsKey(myChar)) {
				dict.put(myChar, dict.get(myChar) + 1);
			} else {
				dict.put(myChar, 1);
			}

		}
		
		for(Map.Entry<Character, Integer> ele : dict.entrySet()) {
			System.out.println(ele.getKey() +" => "+ ele.getValue());
		}
	}

}
