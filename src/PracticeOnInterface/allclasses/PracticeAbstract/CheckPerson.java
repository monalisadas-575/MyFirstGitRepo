package PracticeOnInterface.allclasses.PracticeAbstract;
import PracticeOnInterface.allclasses.PracticeAbstract.Person;
import PracticeOnInterface.allclasses.PracticeAbstract.SalariedPerson;
import PracticeOnInterface.allclasses.PracticeAbstract.CollegeBoys;

//public class CheckPerson {
//    public static void main(String[] args) {
//Person p1=new SalariedPerson(23,"Monalisa","Nothing");
//p1.studyField();
//    }
//}
 class P{
     P(){
         System.out.println(this.hashCode());
     }
}
class C extends P{
     C(){
         System.out.println(this.hashCode());
     }
}
class Test{
    public static void main(String[] args) {
        C c1=new C();
        System.out.println(c1.hashCode());
    }
    //adding first  change here remove it later
}