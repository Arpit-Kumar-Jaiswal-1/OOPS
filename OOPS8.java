import java.util.Random;
class Die{
	private int sideUp;
	public Die()
	{
		roll();
	}
	
	public int sideup()
	{
		return sideUp;
	}
	public void roll()
	{
		Random rand = new Random();
		sideUp=rand.nextInt(6)+1;//will print random integer from 0 to 5 but on adding 1 it will be shifted  to 1 to 6
		
	}
}
public class OOPS8 {

	public static void main(String[] args) {
		Die D1=new Die();
		Die D2=new Die();
		D1.roll();
		D2.roll();
		System.out.println("Die 1 :"+D1.sideup());
		System.out.println("Die 2 :"+D2.sideup());
		System.out.println("Sum of Die 1 and Die 2 :" +(D1.sideup()+D2.sideup()));
		
		
	}

}
