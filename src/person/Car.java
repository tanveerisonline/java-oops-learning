package person;

public class Car {

    // Enum defined inside the class
    public enum FuelType {
        PETROL,
        DIESEL,
        ELECTRIC,
        HYBRID,
        CNG
    }

    private String brand;
    private FuelType fuel;
    private String color;
    private double price;
    private int numberOfDoors;

    // Default Constructor
    public Car() {

    }

    // Parameterized Constructor
    public Car(String brand, FuelType fuel, String color, double price, int numberOfDoors) {
        this.brand = brand;
        this.fuel = fuel;
        this.color = color;
        this.price = price;
        this.numberOfDoors = numberOfDoors;
    }

    // GETTERS

    public String getBrand() {
        return brand;
    }

    public FuelType getFuel() {
        return fuel;
    }

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    // SETTERS

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setFuel(FuelType fuel) {
        this.fuel = fuel;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    // toString() method
    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", fuel=" + fuel +
                ", color='" + color + '\'' +
                ", price=" + price +
                ", numberOfDoors=" + numberOfDoors +
                '}';
    }
}