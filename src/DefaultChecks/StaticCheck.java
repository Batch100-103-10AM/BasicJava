package DefaultChecks;

public class StaticCheck {
	
	static int k;   
	static String r;
	 boolean m;
	static byte x;
	static short q;
	static char w;
	static double g;
	static long p;
	static float c;
	
	
	void data()
	{
		System.out.println("The Value of K is : " +k);
		System.out.println("The Value of R is : " +r);
		System.out.println("The Value of M is : " +m);
		System.out.println("The Value of X is : " +x);
		System.out.println("The Value of Q is : " +q);
		System.out.println("The Value of W is : " +w);
		System.out.println("The Value of G is : " +g);
		System.out.println("The Value of P is : " +p);
		System.out.println("The Value of C is : " +c);
		
	}

	public static void main(String[] args) {
		StaticCheck I = new StaticCheck();
		I.data();

	}

}
