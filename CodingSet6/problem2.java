public class problem2 {
    public static void main(String[] args) {
        class MyThread implements Runnable{
            private String threadName;
            MyThread(String s){
                threadName = s;
            }
            public void run(){
                for (int i = 0; i < 5; i++) {
                    System.out.println("Thread Name : " + threadName + "count : " + i);
                }
            }
        }
        MyThread t1 = new MyThread("t1");
        MyThread t2 = new MyThread("t2");
        t1.run();
        t2.run();
    }    
}
