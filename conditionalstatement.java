public class conditionalstatement {
    public static void main(String[] args) {
        
        // ===== IF STATEMENT =====
        int number = 10;
        if (number > 0) {
            System.out.println("Number is positive");
        }
        
        // ===== IF-ELSE STATEMENT =====
        int age = 15;
        if (age >= 18) {
            System.out.println("You are an adult");
        } else {
            System.out.println("You are a minor");
        }
        
        // ===== IF-ELSE IF-ELSE STATEMENT =====
        int marks = 75;
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 80) {
            System.out.println("Grade: B");
        } else if (marks >= 70) {
            System.out.println("Grade: C");
        } else if (marks >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // ===== NESTED IF STATEMENT =====
        int salary = 50000;
        boolean isExperienced = true;
        if (salary > 30000) {
            if (isExperienced) {
                System.out.println("Good salary with experience");
            } else {
                System.out.println("Good salary but no experience");
            }
        }
        
        // ===== SWITCH STATEMENT =====
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Weekend");
        }
        
        // ===== TERNARY OPERATOR =====
        int num = 20;
        String result = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println("Number is: " + result);
        
        // ===== LOGICAL OPERATORS (AND, OR, NOT) =====
        boolean condition1 = true;
        boolean condition2 = false;
        
        if (condition1 && condition2) {  // AND
            System.out.println("Both conditions are true");
        } else if (condition1 || condition2) {  // OR
            System.out.println("At least one condition is true");
        } else if (!condition2) {  // NOT
            System.out.println("Condition2 is false");
        }
    }
}