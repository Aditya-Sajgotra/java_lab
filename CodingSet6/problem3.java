public class problem3 {
    public static void main(String[] args) {
         class MyThread extends Thread{
            private String threadName;
            MyThread(String s){
                threadName = s;
            }
            public void run(){
                for (int i = 0; i < 10; i++) {
                    System.out.println("Thread Name : " + threadName + "count : " + i);
                    System.out.println("Going to sleep");
                    try {
                        sleep(1000);
                    }catch (InterruptedException e) {
                    }
                    System.out.println("woke up");
                }
            }
        }
        MyThread t1 = new MyThread("thread1");
        t1.start();
    }    
}
