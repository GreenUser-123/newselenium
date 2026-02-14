package StandardPrograms;

import java.util.HashMap;
import java.util.Map;

public class Occurence_of_EachCharacter {

	public static void main(String[] args) {
		String input = "apple";
		Map<Character, Integer> map = new HashMap<>();
		for (char ch : input.toCharArray()) {
		    map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		System.out.println(map);
	
	}

}
