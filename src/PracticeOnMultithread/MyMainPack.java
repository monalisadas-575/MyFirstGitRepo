package PracticeOnMultithread;

public class MyMainPack extends  Thread{

    static PracticePack practicePack=new PracticePack();
    int n;

    @Override
    public void run() {
        try {
            practicePack.factorial(n);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Thread theMainthread= Thread.currentThread();
        System.out.println("Printing the main thread name: "+theMainthread.getName());
        System.out.println("Executing through main thread.....");

        long t1=System.currentTimeMillis();
        practicePack.printFactorial(20);
        long t2=System.currentTimeMillis();
        System.out.println("Total time taken by main thread to print factorial of 20 is : "+((t2-t1)));

        System.out.println("==============");
        System.out.println("==============");
        System.out.println("==============");

        System.out.println("Multithreading statred....");

        Thread[] threads= new Thread[20];
        for(int i=1;i<21;i++){
            MyMainPack mythread= new MyMainPack();
            mythread.n=i;
            threads[i-1]=mythread;
        }
        long t3=System.currentTimeMillis();
        for(int i=0;i< threads.length;i++){
            threads[i].start();
        }
        for(int i=0;i< threads.length;i++){
            threads[i].join();
        }
        long t4=System.currentTimeMillis();
        System.out.println("All threads are done and total time taken is "+((t4-t3)));

    }
}
