package MethodCategories;

public class MWRMWOP4 {
	
	String add()    //String is a returntype which returns String value and without parameters
	{
		int h = 81;
		int b = 52;
		String R = "No Rain Today";
		System.out.println("The Sum of H and B is : " +(h+b));
		return R;
		
	}

	public static void main(String[] args) {
		MWRMWOP4 M = new MWRMWOP4();
		System.out.println(M.add());   //first method calls and second it gets return value	

	}

}
