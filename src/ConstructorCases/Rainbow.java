package ConstructorCases;

public class Rainbow {
	
	String C = "Colors";
	
	Rainbow(String h)
	{
		this(); //default constructor
		this.raining();
		System.out.println("Here C stands for : " +this.C);
	}

	public static void main(String[] args) {
		new Rainbow("good");
	}
	
	Rainbow()
	{
		System.out.println("Hai I am Default Constructor");
	}
	
	void raining()
	{
		System.out.println("Hai I am Raining Method");
	}

}
