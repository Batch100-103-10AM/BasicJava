package ConstructorsPack;

public class Rainbow {
	
	void violet()
	{
		System.out.println("Hai I am One of the Color in Rainbow");
	}
	
	String G = "Green";
	
	Rainbow()
	{
		System.out.println("Here G stands for : " +G);
		violet();
	}

	public static void main(String[] args) {
		new Rainbow();
		
	}

}
