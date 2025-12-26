package person;

public class Person {
    private String firstName;
    private String lastName;
    private String bloodGroup;
    private String phoneNumber;
    private String email;
    private int age;
    private double height;
    private double weight;

    // other classes as fields
    private Car car;
    private Job job;
    private Address address;
    private Family family;

    // Default Constructor
    public Person(){

    }

    // Parameterized Constructor
    public Person(String firstName, String lastName, String bloodGroup, String phoneNumber,
                  String email, int age, double height, double weight){
        this.firstName = firstName;
        this.lastName = lastName;
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.age = age;
        this.height = height;
        this.weight = weight;
    }

    // SETTERS

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void setBloodGroup(String bloodGroup){
        this.bloodGroup = bloodGroup;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }

    public void setHeight(double height){
        this.height = height;
    }

    // Other Class Setters

    public void setCar(Car car){
        this.car = car;
    }

    public void setJob(Job job){
        this.job = job;
    }

    public void setFamily(Family family){
        this.family = family;
    }

    public void setAddress(Address address){
        this.address = address;
    }

    // GETTERS

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getBloodGroup(){
        return bloodGroup;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public String getEmail(){
        return email;
    }

    public int getAge(){
        return age;
    }

    public double getWeight(){
        return weight;
    }

    public double getHeight(){
        return height;
    }

    // Other Class Getters

    public Car getCar(){
        return car;
    }

    public Job getJob() {
        return job;
    }

    public Family getFamily(){
        return family;
    }

    public Address getAddress(){
        return address;
    }

    // toString() method - THIS IS WHERE IT BELONGS!
    // This method is at the class level, not inside any other method
    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", height=" + height +
                ", weight=" + weight +
                '}';
    }
}