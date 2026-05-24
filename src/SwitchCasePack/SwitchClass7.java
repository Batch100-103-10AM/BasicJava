package SwitchCasePack;

public class SwitchClass7 {

	public static void main(String[] args) {
		String m = "Java";
		
		switch(m)
		{
		
			default : System.out.println("Incorrect Month Code");
					break;
		
			case "Sep" : System.out.println("Month is September");
					//break;
			case "Jan" : System.out.println("Month is January");
					//break;
			case "Nov" : System.out.println("Month is November");
					//break;
			case "Aug" : System.out.println("Month is August");
					//break;
			case "Feb" : System.out.println("Month is Febuary");
					//break;   ---> fall through
			case "Jun" : System.out.println("Month is June");
					//break;
			case "My" : System.out.println("Month is May");
					//break;
			case "Mar" : System.out.println("Month is March");
					break;
			case "Dec" : System.out.println("Month is Decemer");
					break;
			case "Apr" : System.out.println("Month is April");
					break;
			case "Jul" : System.out.println("Month is July");
					break;
			case "Oct" : System.out.println("Month is October");
					break;
			
				
		}

	}

}
