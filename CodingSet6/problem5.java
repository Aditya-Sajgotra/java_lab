public class problem5 {
    public static void main(String[] args) {
        class MyThread extends Thread{
            private String threadName;
            MyThread(String s){
                threadName = s;
            }
            public void run(){
                for (int i = 0; i < 5; i++) {
                    System.out.println("Thread Name : " + threadName + "count : " + i + " Priority : "+getPriority());
                }
            }
        }
        MyThread t1 =new MyThread("t1");
        MyThread t2 = new MyThread("t2");
        MyThread t3 = new MyThread("t3");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
    }    
}
