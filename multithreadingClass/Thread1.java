package multithreadingClass;

public class Thread1   extends Thread{
//      public   void  add(int  a  , int  b){
//           int  result=a+b;
//            System.out.println("sum  of  a   and  b "+result);
//      }
    public Thread1(String name){
        super(name);
    }
    @Override
    public  void  run(){
        for(int   i=0;i<5 ;i++){
            System.out.println("inside  thread1 " +Thread.currentThread()+i);}
    }
//     public  static  void main(String[] args) {
//         ////zx\
//          System.out.println("main  is  starting");
//          Thread thread1=new
//
//
//
//     }


}
