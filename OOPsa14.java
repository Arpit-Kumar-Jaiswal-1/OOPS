import java.util.Scanner;
class Emp{
	String Ename;
	int Eid;
	double sal;
	int age;
	Emp(){
		Ename="Alax";
		Eid=1;
		sal=70000000;
		age=22;
		
		
	}
	Emp(String n,int m,double s, int a){
		Ename=n;
		Eid=m;
		sal=s;
		age=a;
		
	}
	public void Display(){
		System.out.println("Employee name"+Ename);
		System.out.println("Employee id"+Eid);
		System.out.println("Salary of the Employee is"+sal);
		System.out.println("Age of the Employee is"+age);	
		}
	
	
	
	
	
}
public class OOPsa14 {
	public static void main(String args[]) {
		Emp E1=new Emp("Arpit",12,700000000,19);
		Emp E2=new Emp("Aryan",2,100000000,19);
		Emp E3=new Emp("Andrew",3,30000000,19);
		Scanner sc=new Scanner(System.in);
		E1.Display();
		E2.Display();
		E3.Display();
		
		
		Emp[] E=new Emp[4];		
	}

}
