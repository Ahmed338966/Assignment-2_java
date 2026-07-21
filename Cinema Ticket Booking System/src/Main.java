import java.util.Scanner;

public class Main {
    public static void initializeSeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                seats[i][j] = 'O';
            }
        }
    }
    public static void menu() {

        System.out.println("\n1. Display Seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show Movies");
        System.out.println("5. Count Seats");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }
    public static void displaySeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void bookSeat(Scanner input, char[][] seats) {

        System.out.print("Row (1-5): ");
        int row = input.nextInt();

        System.out.print("Column (1-6): ");
        int col = input.nextInt();

        if (row < 1 || row > 5 || col < 1 || col > 6) {

            System.out.println("Invalid Seat.");
            return;

        }
        if (seats[row - 1][col - 1] == 'X') {

            System.out.println("Seat Already Booked.");

        } else {
            seats[row - 1][col - 1] = 'X';
            System.out.println("Booking Successful.");

        }
    }
    public static void cancelSeat(Scanner input, char[][] seats) {

        System.out.print("Row: ");
        int row = input.nextInt();

        System.out.print("Column: ");
        int col = input.nextInt();

        if (row < 1 || row > 5 || col < 1 || col > 6) {

            System.out.println("Invalid Seat.");
            return;
        }
        if (seats[row - 1][col - 1] == 'O') {
            System.out.println("Seat is already available.");

        } else {

            seats[row - 1][col - 1] = 'O';
            System.out.println("Booking Cancelled.");
        }

    }
    public static void showMovies(String[] movies) {

        for (int i = 0; i < movies.length; i++) {

            System.out.println((i + 1) + ". " + movies[i]);

        }
    }
    public static void countSeats(char[][] seats) {

        int booked = 0;
        int available = 0;

        for (int i = 0; i < seats.length; i++) {

            for (int j = 0; j < seats[i].length; j++) {

                if (seats[i][j] == 'O')
                    available++;
                else
                    booked++;
            }
        }

        System.out.println("Available Seats = " + available);
        System.out.println("Booked Seats = " + booked);

    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] seats = new char[5][6];
        String[] movies = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};

        initializeSeats(seats);

        int choice;

        do {

            menu();
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    displaySeats(seats);
                    break;

                case 2:
                    bookSeat(input, seats);
                    break;

                case 3:
                    cancelSeat(input, seats);
                    break;

                case 4:
                    showMovies(movies);
                    break;

                case 5:
                    countSeats(seats);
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