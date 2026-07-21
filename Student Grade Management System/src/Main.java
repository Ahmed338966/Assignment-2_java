import java.util.Scanner;

public class Main {
    public static void enterData(Scanner input, String[] names, int[][] grades) {
        for (int i = 0; i < names.length; i++) {

            System.out.print("Enter student name: ");
            names[i] = input.next();

            for (int j = 0; j < grades[i].length; j++) {

                while (true) {

                    System.out.print("Enter grade " + (j + 1) + ": ");
                    int grade = input.nextInt();

                    if (grade >= 0 && grade <= 100) {
                        grades[i][j] = grade;
                        break;
                    } else {
                        System.out.println("Invalid Grade.");
                    }
                }
            }
        }
    }
    public static void menu() {
        System.out.println("1. Show All Students");
        System.out.println("2. Show All Grades");
        System.out.println("3. Search Student");
        System.out.println("4. Count Passed Students");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }
    public static void showStudents(String[] names) {

        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
    }
    public static void showGrades(String[] names, int[][] grades) {

        for (int i = 0; i < names.length; i++) {

            System.out.print(names[i] + ": ");

            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j] + " ");
            }

            System.out.println();
        }
    }
    public static void searchStudent(Scanner input, String[] names, int[][] grades) {
        System.out.print("Enter student name: ");
        String search = input.next();
        boolean found = false;

        for (int i = 0; i < names.length; i++) {

            if (names[i].equalsIgnoreCase(search)) {

                System.out.println("Found!");

                for (int j = 0; j < grades[i].length; j++) {
                    System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                }

                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student not found.");
        }
    }
    public static void countPassedStudents(int[][] grades) {

        int count = 0;

        for (int i = 0; i < grades.length; i++) {

            int total = 0;

            for (int j = 0; j < grades[i].length; j++) {
                total += grades[i][j];
            }

            if (total / 3.0 >= 50) {
                count++;
            }
        }

        System.out.println("Passed Students = " + count);
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        int[][] grades = new int[5][3];
        enterData(input, names, grades);
        int choice;

        do {
            menu();
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    showStudents(names);
                    break;

                case 2:
                    showGrades(names, grades);
                    break;

                case 3:
                    searchStudent(input, names, grades);
                    break;

                case 4:
                    countPassedStudents(grades);
                    break;

                case 0:
                    System.out.println("Good Bye");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 0);
    }

}