package basicjava;

public class StringMethods {

	public static void main(String[] args) {
		
		// String Methods
		
		String s="Hello";
		String s1="Feb Batch";
		String s2="hello";
		
		//concat()
		System.out.println(s.concat(s1));
		
		//equals()
		System.out.println(s.equals(s1));
		System.out.println(s.equalsIgnoreCase(s1));
		
		//contain()
		System.out.println(s1.contains("Feb"));
		
		//toUppercase()
		System.out.println(s1.toUpperCase());
		
		//length
		System.out.println(s.length());
		
		//startsWith & endsWith
		System.out.println(s1.startsWith("Feb"));
		System.out.println(s1.endsWith("Batch"));
		
		//trim
		String s3="          hi";
		System.out.println(s3.trim());
		
		//replace
		System.out.println(s1.replace("Feb", "March"));
		
		//toCharArray
		String s4="Testing";
		char[] c=s4.toCharArray();
		for(char temp:c) {
			System.out.println(temp);
		}
		
		//split
		String s5="Welcome to luminar";
		String[] st=s5.split(" ");
		
		for(String temp1:st) {
			
		}
	}

}
