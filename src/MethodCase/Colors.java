package MethodCase;

public class Colors {
	
	void yellow()
	{
		blue();
		System.out.println("Hai I am Yellow - Non-Static Method");  
	}

	public static void main(String[] args) {
		brown();
		Colors C = new Colors();
		C.yellow();

	}
	
	static void brown()
	{
		System.out.println("Hai I am Brown - Static Method");  
	}
	
	void blue()
	{
		pink();
		System.out.println("Hai I am Blue - Non-Static Method");  
	
	}
	
	static void pink()
	{
		System.out.println("Hai I am Pink - Static Method");  
	}

}
