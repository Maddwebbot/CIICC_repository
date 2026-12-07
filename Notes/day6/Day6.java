package day6;

/**
 * Toy Object
 * has property of name, brand, price, quantity
 * with a method of setPrice() where you can change 
 * the price state of Toy Object.
 */

public class Day6{
    // INSTANCES VARIABLES / PROPERTIES
    String name;
    String brand;
    double price;
    int quantity;
    // INSTANCES VARIABLES / PROPERTIES END

    // METHOD
    void setPrice(double price){
        this.price = price;
    }
    // METHOD END

     static public void main(String[] wdfwersdf) {
        Day6 toy1 = new Day6();

    // INDEPENDENT OBJECT 1
        toy1.name ="Rage pink";
        toy1.brand = "Lab Vuvu";
        toy1.price = 4500;
        toy1.quantity = 12;
        toy1.setPrice((toy1.price*0.5));
        System.out.println(toy1.price);

    // INDEPENDENT OBJECT 2
        toy1.name ="Woody";
        toy1.brand = "Lab Vuvu";
        toy1.price = 4500;
        toy1.quantity = 12;
        toy1.setPrice((toy1.price*0.5));
        System.out.println(toy1.price);


    }
}
class Fruit{

}
class Fruit2{
    
}
class Fruit3{
    
}
 class Fruit4{
    public static void main(String[] args) {
        System.out.println("I am Fruit 4");
        Fruit3 f3 = new Fruit3();
    }
}