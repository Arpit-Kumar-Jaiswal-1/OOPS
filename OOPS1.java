class Employee{
	
	int id;
	String name;
	int salary;
	public  void printdetails() {
		System.out.println("My id is "+id);
		System.out.println("My id is "+name);
		
	}
	public int getSalary() {
		return salary;
	}
	
}
public class OOPS1 {

	public static void main(String[] args) {
		System.out.println("This is our custom class");
		Employee harry= new Employee();
		Employee Arpit= new Employee();
		harry.id=12;
		harry.name="Code with harry";
		harry.salary=100;
		
		//System.out.println(sc.id);
		//System.out.println(sc.name);
		Arpit.id=17;
		Arpit.name="AKJ";
		Arpit.salary=10000;
		
		harry.printdetails();
		Arpit.printdetails();
		
		int m=Arpit.getSalary();
		System.out.println(m);
			
		

	}

}
