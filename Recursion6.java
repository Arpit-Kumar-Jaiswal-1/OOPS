import java.util.*;
public class Recursion6 {
	static int factorial(int n)
	{
		if(n==0|| n==1)
		{
			return 1;
		}
		else {
			return n*factorial(n-1);
		}
		
		
		//return n;
	}
	public static void main(String args[])
	{
		
		int x=10;
		System.out.print("Factorial is "+factorial(x));
		
	}
	

}
