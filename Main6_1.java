
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
public class Main6_1 {
  
    
        public static void main(String[] args) {
            Calculator c = new Calculator();
            System.out.println("Sum of 2 numbers: " + c.add(2, 3));
            System.out.println("Sum of 3 numbers: " + c.add(2, 3, 4));
        }
    
    
    
}
