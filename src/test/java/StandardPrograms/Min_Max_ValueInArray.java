package StandardPrograms;

public class Min_Max_ValueInArray {

	public static void main(String[] args) {
		
		int[] numbers = {3, 5, 1, 9};
		int min = numbers[0];
		int max = numbers[0];
		
		for (int num : numbers) {
		    if (num < min) min = num;
		    if (num > max) max = num;
		}
		System.out.println("Min = " + min + ", Max = " + max);

	}

}
