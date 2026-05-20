public class problem4 {
    public static void main(String[] args) {
        class MyThread extends Thread{
            private String threadName;
            MyThread(String s){
                threadName = s;
            }
            public void run(){
                for (int i = 0; i < 5; i++) {
                    System.out.println("Thread Name : " + threadName + "count : " + i);
                    
                    try {
                        MyThread.sleep(1000);
                    }catch (InterruptedException e) {
                        System.out.println("Interruption");}
                    
                }
            }
        }
        MyThread t1 = new MyThread("thread1");
        t1.start();
        try {
            t1.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Msin thread started");
        
        
    }
}

