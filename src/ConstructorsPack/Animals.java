package ConstructorsPack;

public class Animals {
	
	Animals()
	{
		System.out.println("Hai I am Default Constructor");
	}

	public static void main(String[] args) {
	     new Animals(80, "Tiger");
	     new Animals("Lion");
	     new Animals();

	}
	
	
	
	
	
	
	
	
	
	
	Animals(int h)
	{
		System.out.println("Hai I am Animal and Kids I have are : " +h);
	}
	
	Animals(String k)
	{
		System.out.println("Hai I am Animal , I am king of the Forest and My Name is " +k);
	}
	
	Animals(String x, int y)
	{
		System.out.println("Hai I am Animal , My name is " +x +" Legs I have are : " +y) ;
	}
	
	Animals(int a, String b)
	{
		System.out.println("Hai I am Animal , My running speed is " +a +" and My Name is " +b) ;
	}
	
	

}
