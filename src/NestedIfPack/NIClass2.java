package NestedIfPack;

public class NIClass2 {

	public static void main(String[] args) {
		int x = 81;
		int y = 64;
		int z = 93;
		
		if(y>z)
		{
			System.out.println("Z is more than Y");
				if(x>y)
				{
					System.out.println("Y is less than X");
						if(x<z)
						{
							System.out.println("Z is more than X");
						}
				}
		}
	}

}
