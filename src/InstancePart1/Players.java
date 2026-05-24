package InstancePart1;

public class Players {
	
	

	public static void main(String[] args) {
		Players Z = new Players();
		Z.cricket();  // here we are calling the method with object reference
		System.out.println(Z.score); // here we are accessing the instance variable with object reference
		
	}
	
	int score = 123;   //instance variable
	
	
	void cricket()
	{
		System.out.println("We have Won the Match");
	}
	
	

}
