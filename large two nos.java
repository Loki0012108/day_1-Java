 class LargeTwoNos {
    public static void main(String[] args) {
        
        // Method 1: Using if-else
        int a = 10;
        int b = 20;
        
        if (a> b) {
            System.out.println("Larger number is: " + a);
        } else {
            System.out.println("Larger number is: " + b);
        }
        
        // Method 2: Using ternary operator
        int larger = (a > b) ? a : b;
        System.out.println("Larger number is: " + larger);
        
        // Method 3: Using Math.max()
        int max = Math.max(a, b);
        System.out.println("Larger number is: " + max);
    }
}
