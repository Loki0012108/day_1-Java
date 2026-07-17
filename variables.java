public class variables {
    public static void main(String[] args) {
        
        // ===== PRIMITIVE DATA TYPES =====
        
        // 1. Byte (8-bit signed integer)
        byte age = 25;
        System.out.println("Byte - Age: " + age);
        
        // 2. Short (16-bit signed integer)
        short year = 2026;
        System.out.println("Short - Year: " + year);
        
        // 3. Integer (32-bit signed integer)
        int population = 1500000;
        System.out.println("Integer - Population: " + population);
        
        // 4. Long (64-bit signed integer)
        long distance = 9876543210L;
        System.out.println("Long - Distance: " + distance);
        
        // 5. Float (32-bit floating point)
        float temperature = 36.5f;
        System.out.println("Float - Temperature: " + temperature);
        
        // 6. Double (64-bit floating point)
        double price = 99.99;
        System.out.println("Double - Price: " + price);
        
        // 7. Boolean (true or false)
        boolean isJavaFun = true;
        System.out.println("Boolean - Is Java Fun: " + isJavaFun);
        
        // 8. Char (16-bit Unicode character)
        char grade = 'A';
        System.out.println("Char - Grade: " + grade);
        
        // ===== NON-PRIMITIVE DATA TYPES =====
        
        // 1. String (sequence of characters)
        String name = "John Doe";
        System.out.println("String - Name: " + name);
        
        // 2. Array (collection of elements)
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Array - First number: " + numbers[0]);
        
        // 3. Custom Objects (Classes)
        Student student = new Student("Alice", 20);
        System.out.println("Object - Student: " + student.getInfo());
    }
}

// Helper class to demonstrate object/class as non-primitive type
class Student {
    private String studentName;
    private int studentAge;
    
    public Student(String name, int age) {
        this.studentName = name;
        this.studentAge = age;
    }
    
    public String getInfo() {
        return studentName + " - Age: " + studentAge;
    }
}