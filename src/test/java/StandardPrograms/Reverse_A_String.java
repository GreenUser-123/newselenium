package StandardPrograms;

public class Reverse_A_String {

	public static void main(String[] args) {
		
	/*	//Step1: Store a string in a string varaible ;
		String input = "Java";
		//Step2: Store a empty string variable in a string variable ;
		String reversed = "";
		
		int len=input.length();
		//Step3: Reverse the string using for loop using variable.length()-1;i-- 
		for (int i = len -1; i >= 0; i--) {
		    reversed = reversed + input.charAt(i);
		}
		System.out.println(reversed);

	}
*/
		String val="java";
		String empty="";
		
		int len=val.length();
		
		for(int i=len-1;i>=0;i++) {
			
			empty=empty+val.charAt(i);
			System.out.println(empty);
		}
		
		
}
}