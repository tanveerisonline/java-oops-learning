package person;

public class Job {
    // Enum defined inside the class
    public enum ExperienceLevel {
        ENTRY_LEVEL,      // 0-2 years
        JUNIOR,           // 2-5 years
        MID_LEVEL,        // 5-10 years
        SENIOR,           // 10-15 years
        EXPERT            // 15+ years
    }

    private String profession;
    private int monthlySalary;
    private int yearsOfExperience;
    private ExperienceLevel experienceLevel;

    // Default Constructor
    public Job() {

    }

    // Parameterized Constructor
    public Job(String profession, int monthlySalary, int yearsOfExperience, ExperienceLevel experienceLevel) {
        this.profession = profession;
        this.monthlySalary = monthlySalary;
        this.yearsOfExperience = yearsOfExperience;
        this.experienceLevel = experienceLevel;
    }

    // GETTERS

    public String getProfession() {
        return profession;
    }

    public int getMonthlySalary() {
        return monthlySalary;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public ExperienceLevel getExperienceLevel() {
        return experienceLevel;
    }

    public int getAnnualSalary() {
        return monthlySalary * 12;
    }

    // SETTERS

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void setMonthlySalary(int monthlySalary) {
        this.monthlySalary = monthlySalary;  // Fixed: was multiplying by 12, which is wrong for a setter
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public void setExperienceLevel(ExperienceLevel experienceLevel) {
        this.experienceLevel = experienceLevel;
    }

    // toString() method
    @Override
    public String toString() {
        return "Job{" +
                "profession='" + profession + '\'' +
                ", monthlySalary=" + monthlySalary +
                ", annualSalary=" + getAnnualSalary() +
                ", yearsOfExperience=" + yearsOfExperience +
                ", experienceLevel=" + experienceLevel +
                '}';
    }
}