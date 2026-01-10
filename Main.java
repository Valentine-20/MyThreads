class MyThread extends Thread {
public void run(){
System.out.printlgit addn("my new thread.."+Thread.currentThread().getName());
}
}

public class Main{
             public static void main(String[] args){
              MyThread thr= new MyThread ();
              thr.start();
              }
              }