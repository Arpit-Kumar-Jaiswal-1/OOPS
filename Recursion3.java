
//sum of n natural number
public class Recursion3 {
	public static void printNum(int i ,int n,int sum )
	{
		if (i==n)
		{
			sum=sum+i;
			System.out.println(sum);
			return ;
		}
		sum+=i;
		printNum(i+1,n,sum);
		System.out.println(i);
		
	}
 public static void main(String args[])
 {
	 int n=100;
	 printNum(1,100 , 0);
	 
	 
	 
 }
}
