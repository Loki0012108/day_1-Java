public class ifelse {
    public static void main(String[] args) {
        
        // Input number
        int number = -5;
        
        // Check if positive, negative, or zero
        if (number > 0) {
            System.out.println(number + " is positive");
        } else if (number < 0) {
            System.out.println(number + " is negative");
        } else {
            System.out.println(number + " is zero");
        }
    }
}