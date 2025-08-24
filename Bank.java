import java.util.Scanner;
public class Bank {
	private String name;
	private String Accountno;
	private String type;
	private double balance;
	static double rate;//no need to crate object direct call
Bank(){
	name="Alax";
	Accountno="None";
	type="None";
	balance=0;
	rate=0;
	
}
Bank(String n,String a,String t,double m,double j){
	name=n;
	Accountno=a;
	type=t;
	balance=m;
	rate=j;

}
public void Deposit(double k) {
	balance=balance+k;
	
}
public double withdraw(double m) {
	if(balance > m) {
		balance=balance-m;
		return m;
		
	}
	else {
		return 0;
	}
	
}
public void Display() {
	System.out.println("Name of the Account holder is "+name);
	System.out.println("Account balance is "+Accountno);
	System.out.println(" Type of the Account is "+type);
	System.out.println(" Your balance is "+balance);
	System.out.println("Rate of intrest is "+rate);
}

	public static void main(String[] args) {
		System.out.println("Invoking Default constructor");
		Bank s=new Bank();
		s.Display();
		System.out.println("Invoking Parametrized  constructor");
		Bank s1=new Bank("Arpit","234567584","Savings",900000000,12);
		s1.Display();
		

	}

}
