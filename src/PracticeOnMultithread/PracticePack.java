package PracticeOnMultithread;

public class PracticePack {

    public  void factorial(int n) throws InterruptedException {
        int product=1;
        for (int a =n; a >=1; a--) {
            product = product * a;
        }
        System.out.println("factorial of "+n+" is : "+product+" printed by thread: "+Thread.currentThread().getName());
        Thread.currentThread().sleep(1000);
    }

    public  void printFactorial(int n) throws InterruptedException {
        System.out.println("==============");

        if(n>1){
            for(int f=n;f>0;f--){
                factorial(f);
                //Thread.currentThread().sleep(1000);
            }
        } else {
            factorial(1);
        }
        System.out.println("==============");


        }

    }

