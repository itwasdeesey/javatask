public class Main {
    public static void main(String[] args) {
        // 4
        Employee[] employees = new Employee[3];

        employees[0] = new Manager("Олена", 30000);
        employees[1] = new Developer("Ігор", 25000);
        employees[2] = new Developer("Марія", 27000);

        // 5
        for (Employee emp : employees) {
            emp.displayInfo();
        }
    }
}
