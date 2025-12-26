package other;

public class ClassWithConstructor {
    private String employeeName;
    private double employeeSalary;

    public ClassWithConstructor(String employeeName,double employeeSalary) {
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }
    public String getEmployeeDetails() {
        return "other.Employee name is " + employeeName + " and his Salary is " + employeeSalary;
    }
}
