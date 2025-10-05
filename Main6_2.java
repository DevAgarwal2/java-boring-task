class Vehicle {
    void speedUp() {
        System.out.println("Vehicle speed increased");
    }
}

class Car extends Vehicle {
    void speedUp() {
        System.out.println("Car speed increased quickly");
    }
}

class Bicycle extends Vehicle {
    void speedUp() {
        System.out.println("Bicycle speed increased slowly");
    }
}
public class Main6_2 {
    
    
    
        public static void main(String[] args) {
            Vehicle v1 = new Car();
            Vehicle v2 = new Bicycle();
            v1.speedUp();
            v2.speedUp();
        }
    
    
    
}
