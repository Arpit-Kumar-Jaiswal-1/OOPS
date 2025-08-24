//implementing inheritance using constructor and its overloading
class base1{
	base1(){
		System.out.println("I am constructor now fuck your ass");	
		}
	base1(int x){
		System.out.println("I am the overloaded Constructor with vallue of x as :"+x);
		
	}
}
class derived1 extends base1{
	derived1(){
		System.out.println("I am a derived class  constructor will fuck ur ass too");		
	}
	derived1(int x ,int y){
		super(x);
		System.out.println("I am fucking overloaded constructor with value of y as  "+y);		
	}
}
class childderived1 extends derived1{
	childderived1(){
		System.out.println("Crazzzzy fuck");
	}
	childderived1(int x,int y ,int z){
		super(x,y);
		System.out.println("Constrtor have to value of z as"+z);
		}
}
public class OOPSa10 {
	public static void main(String args[]) {
		//base1 b= new base1();//Constructor will automatically get invoked
		
		//derived1 d=new derived1(12,34);// inheritance of the property will be done from base1 class and constructor will be getting invoked
		childderived1 d=new childderived1(12,34,10);
	}

}

