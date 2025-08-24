import java.util.Scanner;
public class Empp {
	private String name;
	private int age;
	private double sal;
	Empp(){
		name="UNKNOWN";
		age=0;
		sal=0;
		
	}
	Empp(String n , int m,double k){
		this.name=n;
		this.age=m;
		this.sal=k;
		
	} 
	public void Display() {
		System.out.println("Name of the employee is "+name);
		System.out.println("Age of the employee is "+age);
		System.out.println("Salary of the employee is"+sal);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//String m;int k;double l;
		System.out.println("Invoking non parametrized Constructor");
		Empp m=new Empp();
		System.out.println("Enter the number of employee detail u wanna Enter");
		int n=sc.nextInt();
		Empp [] E=new Empp[n];
		System.out.println("Enter the details of the Employee");
		for(int i=0;i<n;i++) {
			
			System.out.println("Employee" +(i+1)+"name is ");
			
			String name=sc.next();
			
			System.out.println("Employee" +(i+1)+" age is ");
			
			int age=sc.nextInt();
			
			System.out.println("Employee" +(i+1)+" Salary is ");
			
			double salary=sc.nextDouble();
			E[i]=new Empp(name,age,salary);
			
			System.out.println("Employee" +(i+1)+"details are :");
			E[i].Display();
		}
		
		
		
		
	}

}
