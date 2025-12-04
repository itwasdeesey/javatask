import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //завдання1
        System.out.println("Завдання 1");
        System.out.println("Hello, World!");

        //завдання2
        System.out.println("\nЗавдання 2");
        System.out.print("введіть перше число: ");
        double a = scanner.nextDouble();

        System.out.print("введіть друге число: ");
        double b = scanner.nextDouble();

        System.out.print("введіть операцію (+, -, *, /): ");
        char op = scanner.next().charAt(0);

        double result;
        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b != 0) {
                    result = a / b;
                } else {
                    System.out.println("Помилка: не можна ділити на нуль.");
                    return;
                }
                break;
            default:
                System.out.println("Невірна операція");
                return;
        }
        System.out.println("Результат: " + result);

        //завдання 3
        System.out.println("\nЗавдання 3");
        int[] numbers = {12, 45, 3, 67, 23, 89, 5};

        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.print("Масив: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("\nМаксимальний елемент масиву: " + max);
    }
}
