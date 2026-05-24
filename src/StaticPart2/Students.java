package StaticPart2;

public class Students {
	
	int stdid ;
	String stdname ;
	String stdemail ;
	int stdphone;
	static String stdcourse;
	
	void studentdata()
	{
		System.out.println("The Student ID is : " +stdid);
		System.out.println("The Student Name is : " +stdname);
		System.out.println("The Student Mail ID is : " +stdemail);
		System.out.println("The Student Contact Number is : " +stdphone);
		System.out.println("The Student opted course : " +stdcourse);
	}

	public static void main(String[] args) {
		System.out.println("------Without any student data-------");
		Students S = new Students();
		S.studentdata();
		
		stdcourse = "Java Full Staack"; 
		
		System.out.println("------With  student data on S1 -------");
		Students S1 = new Students();
		
		S1.stdname = "Rani";
		S1.stdid = 4123;
		S1.stdemail = "ranigood@gmail.com";
		S1.stdphone = 90862;
		S1.studentdata();
		
		System.out.println("------With  student data on S2 -------");
		Students S2 = new Students();
		
		S2.stdname = "Ravi Kumar";
		S2.stdid = 66778;
		S2.stdemail = "kumartree@gmail.com";
		S2.stdphone = 44881;
		S2.studentdata();
		
		
		System.out.println("------With  student data on S3 -------");
		Students S3 = new Students();
		
		S3.stdname = "Teja";
		S3.stdid = 449;
		S3.stdemail = "saiteja123@gmail.com";
		S3.stdphone = 96778;
		S3.studentdata();
		
		System.out.println("---Here S3 student wants to chnage course from Java Full stack to Python Full Stack");
		
		S3.stdcourse = "Python Full Stack";
		
		System.out.println("---After S3 stdcourse change------");
		
		S1.studentdata();
		S2.studentdata();
		S3.studentdata();
	
		

	}

}
