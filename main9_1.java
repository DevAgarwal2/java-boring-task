class Counter {
    static int count = 0;
    synchronized static void increment() {
        count++;
    }
}

class MyThread extends Thread {
    public void run() {
        for (int i = 0; i < 1000; i++) {
            Counter.increment();
        }
    }
}

public class main9_1 {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final counter value: " + Counter.count);
    }
}
