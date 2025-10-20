package mypackage;

import java.util.HashMap;
import java.util.Map;

public class MapTheCharsWithCount {

	public static void main(String[] args) {
		String s  = "Hello World";
	    Map<Character,Integer> mapping = new HashMap<>();
	    char[] mychar = s.toCharArray();
	    for(char charecter : mychar){
	    	if (charecter == ' ') {
	    		continue;
	    	}
	    	if(mapping.containsKey(charecter)) {
	    		
	    		mapping.put(charecter, mapping.get(charecter)+1);
	    	}
	    	else {
	    		
	    		mapping.put(charecter, 1);
	    	}
	    	
	   //System.out.println(mapping);
	    }
	   //printing it using entry map
	   for(Map.Entry<Character, Integer> element : mapping.entrySet()) {
		   System.out.println(element.getKey()+" = > "+ element.getValue());
		   
	   }
	    

	}

}
