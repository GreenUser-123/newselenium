package StandardPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class Duplicate_In_Array {

	public static void main(String[] args) {
		int[] arr = {1, 2, 2, 3, 3};
		Set<Integer> set = new LinkedHashSet<>();
		for (int num : arr) {
		    set.add(num);
		}
		System.out.println(set);

	}

}
