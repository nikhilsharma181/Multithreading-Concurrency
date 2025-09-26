package multithreadingClass;


public  class ThreadTester {
     public static  void main(String[] args){
          System.out.println("main thread is starting");
          Thread1  th1=new Thread1("thread1");
         th1.setDaemon(true);  //  flag  to  set dameon thread   for user  thread   making  it   user  frendly
          th1.start();
          
//          Thread th2=new Thread(new th2(),"thread2");
//          th2.start();
//main thread  is  user  thread  always

//          th2.start();
          System.out.println("main  is  exiting");
//          new Thread().run();
     }
}