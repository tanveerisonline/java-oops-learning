import other.Calculate;
import other.ClassWithConstructor;
import other.Dog;
import other.Employee;
import person.*;

public class MainTwo {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // other.Dog Object with getters and setters
//        Dog dog = new Dog();
//        dog.setName("Bull other.Dog");
//        dog.setAge(5);
//        System.out.println(dog.getName());
//        System.out.println(dog.getAge());
//        dog.bark();

        // Calculation Class Methods
//        System.out.println(Calculate.add(10, 5));  // 15
//        System.out.println(Calculate.sub(10, 5));  // 5
//        System.out.println(Calculate.mul(10, 5));  // 50
//        System.out.println(Calculate.div(10, 3));  // 2
//        System.out.println(Calculate.mod(10, 3));  // 1

        // Constructor example
//        ClassWithConstructor employee = new ClassWithConstructor("Tanveer",1400000);
//        System.out.println(employee.getEmployeeDetails());
//
//        Employee employee1 = new Employee("Tanveer","15-09-1995","FullStack Developer", "Srinagar Jammu and Kashmir",1400000,"9796161668",32 );
//        System.out.println(employee1.employeeDetails());

        // Create Person object
        Person person = new Person("Tanveer", "Ahmad", "A+", "9796161668",
                "tanveerisonline@gmail.com", 30, 5.8, 61);

        // Create related objects
        Address address = new Address("Tanga Pora Zoonimar","Dar Mohalla Srinagar",190011,"Srinagar","India");
        String[] children = {"Ali", "Fatima"};
        Family family = new Family(true, true, "Aisha", children);
        Job job = new Job("Software Developer", 120000, 8, Job.ExperienceLevel.MID_LEVEL);
        Car car = new Car("Tesla", Car.FuelType.ELECTRIC, "White", 4500000, 4);

        // Set the related objects to the person
        person.setAddress(address);
        person.setFamily(family);
        person.setJob(job);
        person.setCar(car);

        // Print person details using toString()
        System.out.println(person);
        System.out.println(address);
        System.out.println(family);
        System.out.println(job);
        System.out.println(car);
    }
}