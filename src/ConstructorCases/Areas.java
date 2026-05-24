package ConstructorCases;

public class Areas {
	String R = "Rose";
	Areas()
	{
		this(6);
		this.house();
		System.out.println("Here R stands for : " +this.R);
	}
	
	Areas(int w)
	{
		this(8, 19);
		System.out.println("The Area of the Square is : "+(w*w));
	}
	
	Areas(int h , int x)
	{
		this(18, -4, 15);
		System.out.println("The Area of Rectangle is : " +(h*x));
	}
	
	Areas(int j , int q, int v)
	{
		System.out.println("The Sum of J, Q and V is : " +(j+q+v));
	}

	public static void main(String[] args) {
		new Areas();

	}
	
	void house()
	{
		System.out.println("Hai I am House Method");
	}
	
}
