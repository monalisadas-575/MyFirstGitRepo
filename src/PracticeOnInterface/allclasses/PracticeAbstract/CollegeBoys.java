package PracticeOnInterface.allclasses.PracticeAbstract;

public class CollegeBoys extends Person{
    String collegeName;

    public CollegeBoys(int age, String name, String collegeName) {
        super(age, name);
        this.collegeName = collegeName;
    }

    @Override
    String isEmployed() {
    return showOccupation();
    }
}
