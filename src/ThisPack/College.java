package ThisPack;

public class College {
	
	String principlaname = "Josh";   //instance variable
	
	void stduents()
	{
		String toppername = "Praveen";   //local variable
		System.out.println("The Principle Name is : " +principlaname);
		System.out.println("My Class Topper Name is : " +toppername);
		
	}

	public static void main(String[] args) {
		College C = new College();
		C.stduents();

	}

}
