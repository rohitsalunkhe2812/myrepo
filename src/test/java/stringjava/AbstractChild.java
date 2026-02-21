package stringjava;

public class AbstractChild {

}
class Rohit extends Student {

    Rohit(int english, int maths) {
        super("Rohit", english, maths);
    }

    @Override
    void displayMarks() {
        System.out.println("Student Name: " + name);
        System.out.println("English Marks: " + english);
        System.out.println("Maths Marks: " + maths);
    }
}

class Govind extends Student {

    Govind(int english, int maths) {
        super("Govind", english, maths);
    }

    @Override
    void displayMarks() {
        System.out.println("Student Name: " + name);
        System.out.println("English Marks: " + english);
        System.out.println("Maths Marks: " + maths);
    }
}
