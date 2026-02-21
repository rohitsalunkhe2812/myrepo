package stringjava;

public class Thiskeyword {
	
	public static void main(String[] args) {
	
		Bike b = new Bike("Royal Enfield", 25000);
		
	}
}
class Bike {

    Bike() {
        System.out.println("Bike created");
    }

    Bike(String brand) {
        this();   // calls default constructor
        System.out.println("Brand: " + brand);
    }

    Bike(String brand, int price) {
        this(brand);   // calls single parameter constructor
        System.out.println("Price: " + price);
    }

}














class vehicals {
	
    void showcompony() {
        System.out.println("Compony Name = Tata Moters");
    }

    void displaymodel() {
        this.showcompony(); // calling current class method
        System.out.println("Model = Sierra");   
    }
}

class Students {
    int id;
    String name;

    void setId(int id,String name) {
        this.id = id;   
        this.name=name;
        System.out.println("Student id is = "+ id );
        System.out.println("Name of Student = "+ name);
    }
}


