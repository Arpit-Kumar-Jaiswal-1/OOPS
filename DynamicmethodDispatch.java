//Implementing Dynamic Dispatch Method or Run time Polymorphism 
//Help us to call that particular function using 2nd class object like we can call override
//function  by taking reference of the parent class
//but will help to access all the function of parent class but we can only call
class Phone{
	public void ShowDay() {
		System.out.println("ASK TO ANYONE....");
	}
	public void on() {
		System.out.println("TURNING ON PHONE.....");
	}
}
class Smartphone extends Phone {
	public void music() {
		System.out.println("Turning on Spotify.... ");
	}
	public void on() {
		System.out.println("Turning on your Smartphone....");
	}


}
public class DynamicmethodDispatch {//Run time Polymorphism

	public static void main(String[] args) {
		//Now creating object for Dynamic method Dispatch
		Phone Apple=new Smartphone();
		Apple.ShowDay();//Can call All the the functions of phone
		Apple.on();
		//Apple.music();//Cannot call not overriding
		
		
	}

}
