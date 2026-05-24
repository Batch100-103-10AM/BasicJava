package NestedIfPack;

public class NIClass5 {

	public static void main(String[] args) {
		int x = 81;
		int y = 64;
		int z = 93;
		
		if(y<z)  //1
		{
			System.out.println("Birds Fly");    //if1
				if(x>y)  //2
				{
					System.out.println("Lion Roars");  //if2
						if(x>z)  //3
						{
							System.out.println("We are Humans");  //if3
						}
					System.out.println("Dog Barks"); //if2
				}
			System.out.println("Cat says MEOW"); //if1
		}
	}

}
