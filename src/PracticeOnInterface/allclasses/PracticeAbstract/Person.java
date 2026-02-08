package PracticeOnInterface.allclasses.PracticeAbstract;

abstract public class Person {
    int age;
    String name;
    static String occupation;
    String study;

    public Person(int age, String name, String study) {
        this.age = age;
        this.name = name;
        this.study = study;
    }
    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

//    protected Person() {
//    }

    public void studyField(){
        System.out.println("My name is "+name+" & age is "+age);
        System.out.println("Studying "+study);
    }public String showOccupation(){
        System.out.println("I am doing ");
        return occupation;
    }

     abstract String isEmployed();

}
