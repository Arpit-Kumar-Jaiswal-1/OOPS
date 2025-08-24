//Implementing property of inheritance 
//public helps us to access that particular thing anywhere inside code
//Inheritance implementation works on single class like we cannot inherit two class in the single class
class Base{
	public int x;
	 public int getX() {
		 return x;
	 }
	public void setX(int n) {
		 x=n;
		
	}
	
}
class derived extends Base{
	public int y;
	public int getY()
	{
		return y;
	}
	public void setY(int m)
	{
		y=m;
	}
}
public class OOPS9 {

	public static void main(String[] args) {
		derived m=new derived();// inheriting the property of base class
		m.setX(6);
		m.setY(9);
		System.out.println("So I am  sending the value of X as "+m.getX());
		

	}

}
