import java.util.Scanner;
public class Methods {
	int logic(int x ,int y) {
		
		
	 int z=x+y;
		return z;
	}
	
	
	static int add(int [] arr)
	{
		
		int m=4+arr[0];
		
		return m;
	}
	
	public static void main(String args[])
	{
		//Method innvocation using object creation 
		Methods obj=new Methods();
		obj.logic(12 ,34);
		int z=obj.logic(10,20);
		System.out.println("Your Output is "+z);
	//	int [] m=new int[10];
		int[] m= {1,2,3,4,5,6,78,9,0,0};
		add(m);
		
		
	}
}
