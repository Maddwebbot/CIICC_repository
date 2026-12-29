package task13;

class Vehicle{
    String make;
    String model;
    int year;
}

class Car extends Vehicle{
    int numberOfDoors;

    public Car(String make, String model, int year, int doors){
        this.make = make;
        this.model = model;
        this.year = year;
        this.numberOfDoors = doors;

    }

    public void displayDetails(){
        System.out.println("Car Details : ");
        System.out.println("Make : " + this.make);
        System.out.println("Model : " + this.model);
        System.out.println("Year : " + this.year);
        System.out.println("Number of Doors : " + this.numberOfDoors);

    } 
}

public class Task13  {
    public static void main(String[] args) {        
        Car car = new Car("Toyota", "Hiace", 1967, 4);
        car.displayDetails();
    }
}
