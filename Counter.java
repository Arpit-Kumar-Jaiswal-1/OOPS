
class Counter {
private static int count=0;
 public Counter() {
	 count++;
	 
 }
 public static  void ShowCount() {
	 System.out.println("Number of times the object is craeted is "+count);
	 
	 
}
 public static void main(String[] args) {
	 Counter ob1=new Counter();
	 Counter ob2=new Counter();
	 Counter ob3=new Counter();
	 Counter.ShowCount();
	 
 }
		
}


