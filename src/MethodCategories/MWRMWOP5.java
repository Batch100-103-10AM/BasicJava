package MethodCategories;

public class MWRMWOP5 {
	
	int add()    //int is a returntype which returns int value and without parameters
	{
		int H = 81;
		
		int J = 52;
		
		String R = "No Rain Today";
		System.out.println("The Sum of H and J is : " +(H + J));
		return H;
		//return J;   //Unreachable code
		
	}

	public static void main(String[] args) {
		MWRMWOP5 M = new MWRMWOP5();
		System.out.println(M.add());   //first method calls and second it gets return value	

	}

}
