package StandardPrograms;

import java.util.HashMap;
import java.util.Map;

public class Find_Duplicate_in_String {

	public static void main(String[] args) {
		
		String input = "testing";
		Map<Character, Integer> map = new HashMap<>();
		for (char ch : input.toCharArray()) {
		    map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
		    if (entry.getValue() > 1) {
		        System.out.println(entry.getKey());
		    }
		}

	}

}
