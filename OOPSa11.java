import java.util.Scanner;
import java.util.Arrays;
public class OOPSa11 {
	int [] arr=new int[10];
	public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }
    }
	
	public void display()
	{
		System.out.println("Your Entered array is");
		System.out.println(Arrays.toString(arr));
		
	}
	public void dis() {
		int m=0;
		for(int i=0;i<arr.length;i++)
		{ if(arr[i]>m)
		{
			m=arr[i];
		}
			
		}
	
	System.out.println("The maximum value of the array is "+m);
		//return m;
		
		
	}
	public void displayValues() {
	        System.out.println("Array values:");
	        for (int value : arr) {
	            System.out.print(value + " ");
	        }
	        System.out.println();
	   }
	public void avg()
	{
		int m=0;
		for(int i=0;i<10;i++)
		{ 
			m=m+arr[i];
			
		}
		int avg=m/arr.length;
		System.out.println("Average is"+avg);
		//return avg;
	}
	public void acc()
	{
		
		Arrays.sort(arr);
		System.out.println("Your Sorted array is");
		displayValues();

	}
		
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 OOPSa11 obj=new OOPSa11();
		 int choice;
		 do {
	            System.out.println("\nMenu:");
	            System.out.println("1. Input values into the array");
	            System.out.println("2. Display the values");
	            System.out.println("3. Display the largest value");
	            System.out.println("4. Display the average");
	            System.out.println("5. Sort the array in ascending order");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    obj.input();
	                    break;
	                case 2:
	                    obj.displayValues();
	                    break;
	                case 3:
	                    obj.dis();
	                    break;
	                case 4:
	                    obj.avg();
	                    break;
	                case 5:
	                    obj.acc();
	                    break;
	                case 6:
	                    System.out.println("Exiting...");
	                    break;
	                default:
	                    System.out.println("Invalid choice. Please try again.");
	            }
	        } while (choice != 6);
	    }

	
		
		
	}


