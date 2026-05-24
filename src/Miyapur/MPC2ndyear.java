package Miyapur;

public class MPC2ndyear {
	
	void kiran()
	{
		System.out.println("Hai Iam Kiran method and good morning to all");
	}
	
	public static void main(String[] args)
	{
		System.out.println("Hai I am Important person in the class");
		MPC2ndyear M = new MPC2ndyear();
		M.praveen();   //here we are calling praveen method with object reference as M
		M.kiran();
		System.out.println("----------------------------------------------");
		MPC2ndyear Rowdy = new MPC2ndyear();
		Rowdy.kiran();
	}
	
	
	void praveen()
	{
		System.out.println("Hai I am Praveen method and still I am sleeping");
	}
	

}
