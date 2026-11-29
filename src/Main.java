import java.util.Scanner;

public class Main {

    // helper loop
    public static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Not a number, try again:");
            sc.next();
        }
        return sc.nextInt();
    }

    // 11
    public static void task11() {
        int[] arr = {5, 1, 9, 3, 7, 2, 8, 6};
        int sum = 0;
        for (int i = 1; i < arr.length; i += 2) {
            sum += arr[i];
        }
        System.out.println("Sum: " + sum);
    }

    // 12
    public static void task12(Scanner sc) {
        int[] arr = new int[10];
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = readInt(sc);
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 3 == 0) {
                count++;
            }
        }
        System.out.println("Count: " + count);
    }

    // 13
    public static void task13(Scanner sc) {
        int[] arr = {14, 7, 21, 9, 7, 30, 18, 3};
        int index = -1;
        while (index == -1) {
            System.out.println("Enter a value to search:");
            int value = readInt(sc);
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == value) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("Not found, try again");
            }
        }
        System.out.println("Index: " + index);
    }

    // 14
    public static void task14(Scanner sc) {
        int[] arr = {15, 3, 28, 9, 40, 12, 6};
        System.out.println("Enter a limit:");
        int limit = readInt(sc);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > limit) {
                arr[i] = limit;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 15
    public static void task15() {
        int[] prices = {12, 30, 8, 45, 5};
        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }
        double average = (double) total / prices.length;
        System.out.println("Total: " + total + "; average: " + average);
    }

    // 16
    public static void task16(Scanner sc) {
        int[] scores = new int[6];
        System.out.println("Enter 6 scores (0-100):");
        for (int i = 0; i < scores.length; i++) {
            int score = readInt(sc);
            while (score < 0 || score > 100) {
                System.out.println("Score must be from 0 to 100, try again:");
                score = readInt(sc);
            }
            scores[i] = score;
        }
        int passed = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                passed++;
            }
        }
        System.out.println("Passed: " + passed);
    }

    // 17
    public static void task17() {
        int[] arr = {7, 3, 9, 1, 5, 8};
        int[] doubled = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            doubled[i] = arr[i] * 2;
        }
        System.out.print("Original: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.print("Doubled: ");
        for (int i = 0; i < doubled.length; i++) {
            System.out.print(doubled[i] + " ");
        }
        System.out.println();
    }

    // 18
    public static void task18() {
        int[] a = {4, 6, 2, 9, 5, 7};
        int[] b = {4, 1, 2, 8, 5, 3};
        int matches = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == b[i]) {
                matches++;
            }
        }
        System.out.println("Matches: " + matches);
    }

    // 19
    public static void task19() {
        int[][] m = {{3, 5, 2}, {8, 1, 6}, {4, 9, 7}};
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum += m[i][j];
            }
            System.out.println("Row " + i + " sum: " + sum);
        }
    }

    // 20
    public static void task20() {
        int[][] m = {{5, 12, 3, 8}, {14, 2, 9, 6}, {1, 7, 10, 4}};
        for (int i = 0; i < 3; i++) {
            int max = m[i][0];
            for (int j = 1; j < 4; j++) {
                if (m[i][j] > max) {
                    max = m[i][j];
                }
            }
            System.out.println("Row " + i + " max: " + max);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Task 11:");
        task11();
        System.out.println("Task 12:");
        task12(sc);
        System.out.println("Task 13:");
        task13(sc);
        System.out.println("Task 14:");
        task14(sc);
        System.out.println("Task 15:");
        task15();
        System.out.println("Task 16:");
        task16(sc);
        System.out.println("Task 17:");
        task17();
        System.out.println("Task 18:");
        task18();
        System.out.println("Task 19:");
        task19();
        System.out.println("Task 20:");
        task20();
    }
}