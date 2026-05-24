package DataTypes;

public class LongClass1 {

	public static void main(String[] args) {
		//range: -9223372036854775808 to 9223372036854775807
		short q = 89;
		
		long p = 78345;
		
		//long d = 2456789123;  //The literal 2456789123 of type int is out of range 
		
		long d = 2456789123L;
		
		long w = 2299199912L;
		
		//long q = 9223372036854775808;  //The literal 9223372036854775808 of type int is out of range 
		//long q = 9223372036854775808L;  //The literal 9223372036854775808L of type long is out of range
		long c = 581l;
		
		
		System.out.println(p);
		System.out.println(d);
		System.out.println(w);
		System.out.println(c);
		System.out.println(q);

	}

}
