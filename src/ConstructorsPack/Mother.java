package ConstructorsPack;

public class Mother {
	
	Mother()
	{
		System.out.println("Hai I am Running in the Park");
	}
	
	void Father()
	{
		System.out.println("Hai I am Non-Static Method ---> Father");
	}

	public static void main(String[] args) {
		Mother V = 	new Mother();  //object created   --> Mother() -> call a constructor
		V.Father();
		V.Father();
		V.Father();
				

	}

}
