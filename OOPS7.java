import java.util.Scanner;
class Employees{
	String Ename, Eid;
	double Basic, DA, Gross, Net_Sal ,IT;
	public void read() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name of the Employee");
		Ename=sc.nextLine();
		System.out.println("Enter the id Number of the Employee");
		Eid=sc.nextLine();
		System.out.println("Enter the basic Salary of the employee fucker");
		Basic=sc.nextDouble();
		}
 
   public void  compute()
   { DA=0.52*Basic;
    Gross=Basic+DA;
    IT=0.30*Gross;
    Net_Sal=Gross-IT;
    
    
     
   }
  public void display() {
	   
	   System.out.println("Ename " +Ename);
	   System.out .println("Eid "+Eid);
	   System.out .println("Basic : "+Basic);
	   System.out .println("DA :"+DA);
	   System.out .println("Gross :"+Gross);
	   System.out .println("IT :"+IT);
	   System.out .println("Net_Sal :"+Net_Sal);
	   
   }
	
	
	
}
public class OOPS7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter the number of employees u wanna Enter");
		int n=sc.nextInt();
		Employees[] Employee=new Employees[n];
		
		for(int i=0;i<n;i++)
		{ Employee[i] = new Employees();
        System.out.println("Enter details for employee " + (i+1) + ":");
			Employee[i].read();
			Employee[i].compute();
			Employee[i].display();
			
		}
		
		
		

	}

}
