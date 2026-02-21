package stringjava;

public class statiovrlaoding {

	public static void main(String[] args) {
	    Parent p = new Child1();

        // Calls Parent's static method because it's based on the reference type (Parent)
        p.staticMethod(); 

        // Calls Child's instance method because it's based on the object type (Child)
        p.instanceMethod(); 
        
        Child1.staticMethod(); 

	}

}
class Parent {
    static void staticMethod() {
        System.out.println("Static method in Parent");
    }
    void instanceMethod() {
        System.out.println("Instance method in Parent");
    }
}

class Child1 extends Parent {
    // This hides the Parent's staticMethod
    static void staticMethod() {
        System.out.println("Static method in Child");
    }
    // This overrides the Parent's instanceMethod
    @Override
    void instanceMethod() {
        System.out.println("Instance method in Child");
    }
}


