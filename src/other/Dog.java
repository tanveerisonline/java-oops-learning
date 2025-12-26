package other;

public class Dog {
    private String name;
    private int age;

    public void bark() {
        String format =  String.format("%s is %d years old and %s is making bow bow sound",
                getName(), getAge(),getName());
        System.out.println(format);

    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
