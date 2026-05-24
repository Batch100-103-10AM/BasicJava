package NIEPack;

public class NIEClass5 {

	public static void main(String[] args) {
		int marks = 96;
		
		if(marks>=35 && marks<50)
		{
			System.out.println("The Student just Passed");
		}
		
		else  if(marks>=50 || marks<60)
				{
				System.out.println("The Student got Second Class");
				}
		
			  else if(marks>=60 || marks<90)
			  		{
				  		System.out.println("The Student got First Class");
			  		}
		
			  	  else if(marks>=90)
			  	  		{
			  		  		System.out.println("The Student got Distinction");
			  	  		}
		
			  	  		else
			  	  			{
			  	  				System.out.println("The Student got failed");
			  	  			}

	}

}
