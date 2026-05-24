package MethodTypes;

public class Animals1 {
	String h = "Hungry";  //instance variable
	static int legs = 4;  //static variable
	
	void cat()   //non-static / instance method
	{
		System.out.println("Hai I am Cat Non-Static Method");
		System.out.println("Hai I am Cat I am very : " +h);
		System.out.println("Hai I am Cat, Legs I have : " +legs);
	}

	public static void main(String[] args) {
		Animals1 A = new Animals1();
		A.cat();   //non-static method needs an OBJECT REFERENCE
	    System.out.println("---------------------------------------------");
		horse();
	}
	
	static void horse()
	{
		System.out.println("Hai I am Horse Static Method");
		//System.out.println("Hai I am Horse I am very : " +h);  //Cannot make a static reference to the non-static field h
		System.out.println("Hai I am Horse, Legs I have : " +legs);
	}
	
	

}
