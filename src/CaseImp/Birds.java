package CaseImp;

public class Birds {
	
	Birds()
	{
		System.out.println("Hai I am Default Constructor");
	}
	
	void parrot()
	{
		//this();
	}

	
	Birds(int h)
	{
		this();
		System.out.println("Hai I am One int Parameterized Constructor");
	}
	public static void main(String[] args) {
		new Birds(12);

	}

}
