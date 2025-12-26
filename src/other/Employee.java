package other;

public class Employee {
    private String id;
    private String employeeName;
    private String dob;
    private String designation;
    private String address;
    private long salary;
    private int age;

    public Employee(String employeeName,String dob,String designation,String address,long salary,String id,int age) {
        this.id = id;
        this .employeeName = employeeName;
        this.dob =dob;
        this.designation = designation;
        this.address = address;
        this.salary = salary;
        this.age = age;
        }

        public double yearlySalary() {
            return salary * 12;
    }
        public String employeeDetails() {
        double salary = yearlySalary();
//        return  "ID is " + id + " other.Employee Name is " + employeeName +
//                " Date of Birth is " + dob + " Designation is " + designation
//                + " Address is " + address + " Yearly Salary is " + salary
//                + " Age is " + age;

            return String.format("ID is %s other.Employee Name is %s Date of Birth is %s " +
                            "Designation is %s Address is %s Yearly Salary is %,.2f Age is %d",
                    id, employeeName, dob, designation, address, salary, age);
        }
}


