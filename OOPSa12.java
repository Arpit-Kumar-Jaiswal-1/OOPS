class Student{
	
	 String Sname;
	 int rollno;
	public Student()
	{
		
		System.out.println("The default value of constructor is"+Sname+""+rollno);
		
	}
	public Student(String n,int m){
		Sname=n;
		rollno=m;
		
	}
	public void Display()
	{
		System.out.println("The name of the Student"+Sname);
		System.out.println("Roll number "+rollno);
	}
}

public class OOPSa12 {

	public static void main(String[] args) {
	Student s1=new Student("Arpit" , 17);
	s1.Display();
	
	
			

	}

}
