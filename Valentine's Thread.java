class myThread extends Thread {
public void run(){
System.out.printIn("my new thread.."+Thread.currentThread().getName());
}
}
MyThread thr=new MyThread();
thr.start();
public class Main{
             public static void main(String[] args){
              MyThread thr= new MyThread ();
              thr.start();
              }
              }