package CaseImp;

public class Kingdom {
	
	void role()
	{
		System.out.println("Hai I am King in my Kingdom");
	}
	
	String Q = "Queen";
	
	Kingdom()
	{
		System.out.println("Hai I am Default Constructor");
		System.out.println("In Constructor , Q -->  " +this.Q);
		this.role();
		System.out.println("In Constructor , Q -->  " +this.Q);
		System.out.println("In Constructor , Q -->  " +this.Q);
	}
	
	void war()
	{
		this.role();
		System.out.println("Hai I am Non-Static Method");
		System.out.println("In Method , Q -->  " +this.Q);
		this.role();
		
	}

	public static void main(String[] args) {
		Kingdom H = new Kingdom();
		System.out.println("-------------------------------------------------------------------------");
		H.war();

	}

}
