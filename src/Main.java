import person.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Create Person object
        Person person = new Person("Tanveer", "Ahmad", "A+", "9796161668",
                "tanveerisonline@gmail.com", 30, 5.8, 61);

        // Create related objects
        Address address = new Address("Tanga Pora Zoonimar", "Dar Mohalla Srinagar", 190011, "Srinagar", "India");
        String[] children = {"Mahrukh Siddiqui", "Zulfikar Ali" };
        Family family = new Family(true, true, "Rifat", children);
        Job job = new Job("Software Developer", 120000, 8, Job.ExperienceLevel.MID_LEVEL);
        Car car = new Car("Tesla", Car.FuelType.ELECTRIC, "White", 4500000, 4);

        // Set the related objects to the person
        person.setAddress(address);
        person.setFamily(family);
        person.setJob(job);
        person.setCar(car);

        // Beautiful formatted output
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                         PERSON PROFILE");
        System.out.println("=".repeat(80));

        // Personal Information
        System.out.println("\n📋 PERSONAL INFORMATION");
        System.out.println("─".repeat(80));
        System.out.println("  Name            : " + person.getFirstName() + " " + person.getLastName());
        System.out.println("  Age             : " + person.getAge() + " years");
        System.out.println("  Blood Group     : " + person.getBloodGroup());
        System.out.println("  Height          : " + person.getHeight() + " feet");
        System.out.println("  Weight          : " + person.getWeight() + " kg");
        System.out.println("  Phone           : " + person.getPhoneNumber());
        System.out.println("  Email           : " + person.getEmail());

        // Address Information
        System.out.println("\n🏠 ADDRESS");
        System.out.println("─".repeat(80));
        System.out.println("  Street          : " + address.getStreetName());
        System.out.println("  Area            : " + address.getNearbyLocation());
        System.out.println("  City            : " + address.getCity());
        System.out.println("  Postal Code     : " + address.getPinCode());
        System.out.println("  Country         : " + address.getCountry());

        // Family Information
        System.out.println("\n👨‍👩‍👧‍👦 FAMILY");
        System.out.println("─".repeat(80));
        System.out.println("  Married         : " + (family.isMarried() ? "Yes" : "No"));
        System.out.println("  Wife's Name     : " + family.getWifeName());
        System.out.println("  Has Children    : " + (family.HasChildren() ? "Yes" : "No"));
        if (family.HasChildren() && family.getChildrenNames() != null) {
            System.out.print("  Children        : ");
            for (int i = 0; i < family.getChildrenNames().length; i++) {
                System.out.print(family.getChildrenNames()[i]);
                if (i < family.getChildrenNames().length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }

        // Job Information
        System.out.println("\n💼 PROFESSIONAL DETAILS");
        System.out.println("─".repeat(80));
        System.out.println("  Profession      : " + job.getProfession());
        System.out.println("  Experience      : " + job.getYearsOfExperience() + " years");
        System.out.println("  Level           : " + job.getExperienceLevel());
        System.out.println("  Monthly Salary  : ₹" + String.format("%,d", job.getMonthlySalary()));
        System.out.println("  Annual Salary   : ₹" + String.format("%,d", job.getAnnualSalary()));

        // Car Information
        System.out.println("\n🚗 CAR");
        System.out.println("─".repeat(80));
        System.out.println("  Brand           : " + car.getBrand());
        System.out.println("  Fuel Type       : " + car.getFuel());
        System.out.println("  Color           : " + car.getColor());
        System.out.println("  Price           : ₹" + String.format("%,.2f", car.getPrice()));
        System.out.println("  Number of Doors : " + car.getNumberOfDoors());

        System.out.println("\n" + "=".repeat(80));
        System.out.println("                    END OF PROFILE");
        System.out.println("=".repeat(80) + "\n");

        // Calling MainTwo in Main class
        MainTwo.main(new String[]{});
    }
}