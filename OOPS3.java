//Access modifier implementation of data hiding
class MyEmployee{
	private int id;
	private String name;
	public MyEmployee(String myname) { // invoke Automatically
		id=45;
		name=myname;
		
	}
	public void setName(String n)
	{
		this.name=n;
		
	}
	public String getName()
	{
		return name;
	}
	public void setId(int n)
	{
		this.id=n;
	}
	public int getId() {
		return id;
	}
	
	
	
	
}
public class OOPS3 {

	public static void main(String[] args) {
		//String myname;
		MyEmployee harry=new MyEmployee("Code with ");
		//harry.setName("Code with Arpit");
		//harry.setId(56);
		System.out.println(harry.getName());
		System.out.println(harry.getId());
		

	}

}
