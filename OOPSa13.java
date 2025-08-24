
class Student1{
	
	 String Sname;
	 int rollno;
	public Student1()
	{
		
		System.out.println("The default value of constructor is"+Sname+""+rollno);
		
	}
	public Student1(String n,int m){
		Sname=n;
		rollno=m;
		
	}
	public void Display()
	{
		System.out.println("The name of the Student"+Sname);
		System.out.println("Roll number "+rollno);
	}
}

public class OOPSa13 {

	public static void main(String[] args) {
	Student1 s1=new Student1("Arpit" , 17);
	s1.Display();
	
	
			

	}

}
