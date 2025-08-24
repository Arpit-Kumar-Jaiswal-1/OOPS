import java.util.*;
public class Practice1 {
	static void table(int n) {
		for(int i=1;i<=10;i++)
		{
			
			System.out.println(n+" * "+i+" = "+n*i);
		}
		
		
	  
	}
	static void pattern(int n) {
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<i;j++)
			{
			System.out.print("*");
			
		}
			System.out.println("");
		
	}
} 
	static int  recursion(int n)
	{
		int m=1;
		if(m==n){
			return 1;
		}
		else {
			return n+recursion(n-1);
			
		}
		//m++;
		
		
	}
static int fibbo(int n)
{ //int n=0;
	/*if (n==1)
	{
		return 0;
	}
	else if(n==2)
	{
		
		return 1;
	}*/
	if(n==1 || n==2)
	{
		return n-1;
		
	}
	else
	{
		return fibbo(n-1) + fibbo(n-2);
	}
	
	
}
static void pattern2(int n) {
		
		for(int i=n;i>0;i--)
		{
			for(int j=0;j<i;j++)
			{
			System.out.print("*");
			
		}
			System.out.println("");
		
	}
} 

static int avg(int...arr)
{ int m=0; int k=0;
  
	for(int a:arr)
	{
		m=m+a;
		k++;
		
	}
	
	int m1=m/k;
	
	return m1;
}
static void recursion2(int n)
{
	if (n>0)
	{ recursion2(n-1);
	for(int i=0;i<n;i++) {
		System.out.print("*") ;
	}

	}
	System.out.println();
	
}
	public static void main(String[] args) {
		Scanner sc=new  Scanner(System.in);
		int x=10;
		//System.out.print(fibbo(4));
	    recursion2(10);
		//System.out.print(recursion2(x));
	}

}
