package StandardPrograms;

public class Check_Prime_Number {

	public static void main(String[] args) {
		int number = 7;
		boolean isPrime = true;
		for (int i = 2; i <= number / 2; i++) {
		    if (number % i == 0) {
		        isPrime = false;
		        break;
		    }
		}
		System.out.println(isPrime);
		

	}

}
