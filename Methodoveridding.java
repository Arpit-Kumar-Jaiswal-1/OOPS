//Method overriding is the process of implementing a function of inherited class in itself 
//like using same name
class A {
	public void m() {
		System.out.println("Will ovride u");
		}
	public void m2() {
		System.out.println("Your ass");
	}
}
class b extends A{

	public void m() {
		System.out.println("overriding A lol");
	}
	
	
	
}
public class Methodoveridding {

	public static void main(String[] args) {
	A a=new A();
	b C=new b();
	a.m();
	C.m();
		

	}

}
