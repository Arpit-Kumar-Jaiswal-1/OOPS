
public class Recursion4 {
	public static int printNum(int n)
	{
		if (n==1 || n==0) {
			return 1;}
		
		int fact = printNum(n-1);
		int factn = n*fact;
		return factn;
	}
 public static void main(String args[])
 {
	 int n=5;
	 int x=printNum(n); 
	 System.out.println(x);
	 
	 
	 
 }
}