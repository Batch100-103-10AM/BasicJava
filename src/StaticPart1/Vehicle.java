package StaticPart1;

public class Vehicle {
	
	static String mydata = "Car";
	

	public static void main(String[] args) {
		System.out.println("Accessing Directly, the value of mydata is : " +mydata);
		
		Vehicle H = new Vehicle();
		System.out.println("Accessing Object reference, the value of mydata is : " +H.mydata);
		
		System.out.println("Accessing with Classname, the value of mydata is : " +Vehicle.mydata);

	}

}
