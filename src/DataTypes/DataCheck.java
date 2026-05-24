package DataTypes;

public class DataCheck {
	DataCheck()
	{
		System.out.println("---Constructor----");
	}
	
	static void m2()
	{
		System.out.println("------Static m2--------");
	}
	{
		System.out.println("------Instance-------");
	}
	
	void m1()
	{
		System.out.println("-------m1--------");
	}

	public static void main(String[] args) {
		System.out.println("-----Main--------");
		DataCheck D = new DataCheck();
		D.m1();
		

	}

}
