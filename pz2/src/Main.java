public class Student {
    // завд1
    private String name;
    private int age;
    private String major;

    //завд5
    private static int studentCount = 0;

    // завд3
    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
        studentCount++;
    }

    // завд2
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void displayInfo() {
        System.out.println("Ім'я: " + name);
        System.out.println("Вік: " + age);
        System.out.println("Спеціальність: " + major);
        System.out.println("--------------------------");
    }

    public static int getStudentCount() {
        return studentCount;
    }
}

//завд4
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Андрій", 19, "Інформатика");
        Student s2 = new Student("Марія", 20, "Математика");
        Student s3 = new Student("Іван", 18, "Фізика");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        System.out.println("Кількість студентів: " + Student.getStudentCount());
    }
}
