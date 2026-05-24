package ThisPack;

public class College3 {
	
	String name = "Josh";   //instance variable
	
	void stduents()
	{
		String name = "Praveen";   //local variable
		System.out.println("The Principle Name is : " +this.name);
		System.out.println("My Class Topper Name is : " +name);
		
	}

	public static void main(String[] args) {
		College3 C = new College3();
		C.stduents();

	}

}
