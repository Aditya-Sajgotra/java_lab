class MyThread extends Thread {
    private String threadName;

    MyThread(String s) {
        threadName = s;
    }

    // This method contains the code executed by the thread
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread Name: " + threadName + " | Count: " + i);
            }
        }
}


public class prac8 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");
        
        t1.start();
        t2.start();
    }
}
