public class Manager extends Employee {

    public Manager(String name, double salary) {
        super(name, salary);
    }

    // 3
    @Override
    public double calculateBonus() {
        return salary * 0.20;
    }
}
