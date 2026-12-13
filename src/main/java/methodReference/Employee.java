package methodReference;

public class Employee {
    private String name;
    private int age;
    private int salary;
    private int yearsOfExperience;

    public Employee(String name, int age, int salary, int yearsOfExperience) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSalary() {
        return salary;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public static String seniorityLevel(Employee employee) {
        if (employee.getYearsOfExperience() < 1) {
            return "Junior";
        } else if (employee.getYearsOfExperience() < 4) {
            return "Mid";
        } else {
            return "Senior";
        }
    }

    public static Double calculateBonus(Employee emp) {
        return emp.getYearsOfExperience()>= 2 ? emp.getSalary() * 0.10 : 0.0;
    }

    public static String ageVerification(Employee employee) {
        return employee.getAge() > 63 ? "is being reduced" : "is not reduced";
    }

    public static String salarySummary(Employee employee) {
        return employee.getName() + ": $" + employee.getSalary();
    }

    public String extractEmployeeName() {
        return this.getName();
    }

}
