package question1;

public class MyMain {

    public static void main(String[] args) {
        A a= new A();
        B b= new B();
        A.y=12;
        System.out.println(b.x);
        System.out.println(B.y);
        b.z=11;
        System.out.println(B.z);
        System.out.println("====================");
        System.out.println(a.x);
        System.out.println(A.y);
        System.out.println(a.z);
    }
}
