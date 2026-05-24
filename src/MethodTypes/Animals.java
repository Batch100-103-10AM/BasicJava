package MethodTypes;

public class Animals {
	String h = "Hungry";  //instance variable
	static int legs = 4;  //static variable
	
	void cat()   //non-static / instance method
	{
		System.out.println("Hai I am Cat Non-Static Method");
		System.out.println("Hai I am Cat I am very : " +h);
		System.out.println("Hai I am Cat, Legs I have : " +legs);
	}

	public static void main(String[] args) {
		Animals A = new Animals();
		A.cat();

	}
	
	

}
