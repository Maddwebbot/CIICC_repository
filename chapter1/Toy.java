package chapter1;

public class Toy {
    String name;
    String brand;
    double price;
    int quantity;

    // Java Method
    // return type methodName(argument to send){code to execute}
    void setPrice(double price){
        this.price = price;
    }

    // type psvm for auto shortcut to creating java main
    public static void main(String[] args) {
        // Created a object using the class Main instance
        Toy toy1 = new Toy();

        // State of the object [elements]
        // variableName = element
        toy1.name = "Rare pink";
        toy1.brand = "Lav Vuvu";
        toy1.price = 4500;
        toy1.quantity = 12;

        // Method Calling
        toy1.setPrice(toy1.price*0.5);
        System.out.println(toy1.price);
        
        // execute in terminal "javac Toy.java" -> compiles the Toy to Toy.class then run it by java Toy    }
        // executing "javadoc Toy.java" will give 
    }
}