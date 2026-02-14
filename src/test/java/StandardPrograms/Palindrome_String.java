package StandardPrograms;

public class Palindrome_String {

	public static void main(String[] args) {
		String input = "madam";
		
		String reversed = new StringBuilder(input).reverse().toString();
		
		if (input.equals(reversed))
		{
		    System.out.println("Palindrome");
		}
		else {
		    System.out.println("Not Palindrome");
		}

	}

}
