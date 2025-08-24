import java.util.Scanner;
public class Vararcs {
	static int sum(int...arr)
	{
		//Availiable int [] arr
		int result=0;
		for(int a:arr) {
			
			result+=a;
			
		}
		
		
		return result;
	}
	public static void main(String[] args)
	{
		System.out.println(" SUM IS "+sum(10,20,100));
		
		
		
	}

}
