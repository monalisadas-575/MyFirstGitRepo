package PracticeOnInterface.allclasses.PracticeAbstract;

public class SalariedPerson extends Person {
    String companyName;

    public SalariedPerson(int age, String name, String companyName) {
        super(age, name);
        this.companyName = companyName;
    }

    @Override
    String isEmployed() {
        return showOccupation();
    }
}
