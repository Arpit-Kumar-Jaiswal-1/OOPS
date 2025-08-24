
public class Recursion1 {
    
    public static void printnum(int n) {
        // Base case: when n is 0, stop recursion
        if (n == 0) {
            return;
        }
        
        // Recursive call first to print numbers in ascending order
        printnum(n - 1);
        
        // Print the current value of n after recursion
        System.out.println(n);
    }
    
    public static void main(String[] args) {
        int n = 5;
        printnum(n);
    }
}
