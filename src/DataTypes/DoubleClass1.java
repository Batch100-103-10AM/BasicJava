package DataTypes;

public class DoubleClass1 {

	public static void main(String[] args) {
		// range: 4.94065645841246544e-324 to 1.79769313486231570e+308
		
		double s = 3.4;
		//double p = 92536262622623;  //The literal 92536262622623 of type int is out of range 
		double p = 92536262622623L;
		double q = 92536262622623F;
		double r = 92536262622623D;
		double t = 92536262622623.;
		
		
	    System.out.println(s);
	    System.out.println(p);
	    System.out.println(q);
	    System.out.println(r);
	    System.out.println(t);

	}

}
