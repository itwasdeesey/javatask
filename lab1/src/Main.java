import java.util.Scanner;

class Main {

    //1 завд
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // 2 завд
    public static boolean isPalindrome(String str) {
        str = str.toLowerCase().replaceAll("\\s+", "");
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // 3 завд
    public static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    //4 завд
    public static void printPrimes(int start, int end) {
        System.out.print("Прості числа від " + start + " до " + end + ": ");
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    //перевірка простого числа
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("1. Сортування бульбашкою:");
        System.out.print("До сортування: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        bubbleSort(arr);
        System.out.print("Після сортування: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("\n");

        //перевірка паліндрома
        System.out.println("2. Перевірка паліндрома:");
        String[] testStrings = {"шалаш", "java"};
        for (String str : testStrings) {
            System.out.println("'" + str + "' - " + (isPalindrome(str) ? "паліндром" : "не паліндром"));
        }
        System.out.println();

        //обч факторіала
        System.out.println("3. Обчислення факторіала:");
        int[] numbers = {5, 7, 10};
        for (int n : numbers) {
            System.out.println(n + "! = " + factorial(n));
        }
        System.out.println();

        //Прості числа
        System.out.println("4. Прості числа:");
        printPrimes(1, 30);
        printPrimes(31, 60);

        scanner.close();
    }
}