public class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // 1
    public double calculateBonus() {
        return salary * 0.05;
    }

    public void displayInfo() {
        System.out.println("Працівник: " + name);
        System.out.println("Зарплата: " + salary);
        System.out.println("Бонус: " + calculateBonus());
        System.out.println("--------------------------");
    }
}
