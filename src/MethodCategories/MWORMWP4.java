package MethodCategories;

public class MWORMWP4 {
	
	void Student(int stdid , String name, String email, int pho, float marks)
	{
		System.out.println("Hai I am Calculating Student Data");
		System.out.println("The Sum of Stdtid, Pho, Marks : " +(stdid+pho+marks));
	}
	

	public static void main(String[] args) {
		MWORMWP4 M = new MWORMWP4();
		M.Student(45, "Yogi", "Idontknow@gmail.com", 123456, 99);
		
		

	}

}
