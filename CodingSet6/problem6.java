public class problem6 {
    public static void main(String[] args) {
        class Counter {
            public static int count = 0;
            synchronized void increment (){
                for (int i = 0; i < 100000; i++) {
                    count++;
                }
            }
            
            
        }
        Counter c1 = new Counter();
        class MyThread extends Thread {
           
            public void run(){
                c1.increment();
            }
        }
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();
        try {
            t1.join();
        } catch (InterruptedException e) {
            System.out.println((e.getMessage()));
        }
         try {
            t2.join();
        } catch (InterruptedException e) {
            System.out.println((e.getMessage()));
        }
        System.out.println(Counter.count);

    }
}
