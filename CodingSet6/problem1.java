public class problem1{
    public static void main(String[] args) {
        class MyThread extends Thread{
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
        MyThread t1= new MyThread("thread 1");
        MyThread t2 = new MyThread("thread 2");
        t1.start();
        t2.start();
    }
}