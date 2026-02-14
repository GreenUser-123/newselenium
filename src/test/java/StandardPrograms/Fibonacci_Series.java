package StandardPrograms;

public class Fibonacci_Series {

	public static void main(String[] args) {
		int first = 0;
		int second = 1;
		for (int i = 1; i <= 5; i++) {
		    System.out.print(first + " ");
		    int sum = first + second;
		    first = second;
		    second = sum;

	}

}
}
