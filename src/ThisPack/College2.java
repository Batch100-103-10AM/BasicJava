package ThisPack;

public class College2 {
	
	String name = "Josh";   //instance variable
	
	void stduents()
	{
		String name = "Praveen";   //local variable
		System.out.println("The Principle Name is : " +name);
		System.out.println("My Class Topper Name is : " +name);
		
	}

	public static void main(String[] args) {
		College2 C = new College2();
		C.stduents();

	}

}
