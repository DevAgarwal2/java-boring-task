class Counter {
    static int count = 0; 
    Counter() {
        count++;
        System.out.println("Object created, count = " + count);
    }
}
public class Main5_1 {
   
    
   
        public static void main(String[] args) {
            new Counter();
            new Counter();
            new Counter();
        }
    
        
}
