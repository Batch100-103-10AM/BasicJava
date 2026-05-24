package LocalVariablesPart1;

public class Players {
	
	void ipl()
	{
		System.out.println("Hai I am IPL Method");
		String team = "SRH";
		System.out.println(team);
		
	}
		

	public static void main(String[] args) {
		Players Z = new Players();
		Z.cricket();  // here we are calling the method with object reference
		System.out.println(Z.score); // here we are accessing the instance variable with object reference
		Z.ipl();
	
	}
	
	int score = 123;   //instance variable
	
	
	void cricket()
	{
		String team = "India";    //local variable
		System.out.println("We have Won the Match");
		System.out.println(team);
	}
	
	

}
