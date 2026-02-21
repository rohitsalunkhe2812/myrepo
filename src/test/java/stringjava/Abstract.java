package stringjava;

public class Abstract {

	public static void main(String[] args) {
		Student Rohit=new Rohit(85,88);
		Rohit.displayMarks();
		Rohit.calculatePercentage();
		System.out.println("------------------------------------");
		Student Govind=new Govind(75,89);
		Govind.displayMarks();
		Govind.calculatePercentage();
	}

}
abstract class Student {

    String name;
    int english;
    int maths;

    
    Student(String name, int english, int maths) {
        this.name = name;
        this.english = english;
        this.maths = maths;
    }

 
    abstract void displayMarks();


    void calculatePercentage() {
        int total = english + maths;
        double percentage = (total * 100.0) / 200; 
        System.out.println("Total Percentage: " + percentage + "%");
    }
}
