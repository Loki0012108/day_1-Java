public class forloop {
    public static void main(String[] args) {
        
        // Input: N
        int n = 5;
        int sum = 0;
        
        // Calculate sum of first N natural numbers
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        
        // Output
        System.out.println("Sum of first " + n + " natural numbers is: " + sum);
    }
}