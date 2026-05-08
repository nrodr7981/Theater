package theaterboxoffice;

import java.util.ArrayList;
import java.util.Scanner;

public class TheaterBoxOffice {
    public static ArrayList<Patron> registry = new ArrayList<>();
    private static Patron[][] grid = createGrid();

    public static int countWords(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        return s.split(" ").length;
    }

    public static String reverseSentence(String s) {
        StringBuilder builder = new StringBuilder(s);
        return builder.reverse().toString();
    }

    public static String uppercaseVowels(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public static boolean endsWithPeriod(String s) {
        return s.endsWith(".");
    }

    public static Patron[][] createGrid() {
        return new Patron[5][8];
    }

    public static boolean reserve(Patron[][] grid, int row, int seat, Patron patron) {
        if (row < 1 || row > 5 || seat < 1 || seat > 8) {
            return false;
        }

        if (grid[row - 1][seat - 1] != null) {
            return false;
        }

        grid[row - 1][seat - 1] = patron;
        return true;
    }

    public static String gridString(Patron[][] grid) {
        StringBuilder result = new StringBuilder();

        for (int row = 0; row < grid.length; row++) {
            for (int seat = 0; seat < grid[row].length; seat++) {
                if (grid[row][seat] == null) {
                    result.append("O");
                } else if (grid[row][seat] instanceof RegularPatron) {
                    result.append("R");
                } else if (grid[row][seat] instanceof PremiumPatron) {
                    result.append("P");
                }

                if (seat < grid[row].length - 1) {
                    result.append(" ");
                }
            }
            result.append("\n");
        }

        return result.toString();
    }

    public static boolean registerPatron(Patron p) {
        if (findPatron(p.getId()) != null) {
            return false;
        }

        registry.add(p);
        return true;
    }

    public static Patron findPatron(String id) {
        for (Patron p : registry) {
            if (p.getId().equals(id)) {
                return p;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Theater Box Office ===");

        boolean running = true;

        while (running) {
            System.out.println("(L)ogin, (C)reate account, (V)iew grid, (Q)uit");
            System.out.println("Choice:");

            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("Q")) {
                System.out.println("Goodbye.");
                running = false;
            } else if (choice.equalsIgnoreCase("V")) {
                System.out.println("Current grid:");
                System.out.print(gridString(grid));
            } else if (choice.equalsIgnoreCase("C")) {
                System.out.println("Account type (R)egular or (P)remium:");
                String type = input.nextLine();

                System.out.println("Enter your full name:");
                String name = input.nextLine();

                Patron patron;

                if (type.equalsIgnoreCase("P")) {
                    patron = new PremiumPatron(name);
                } else {
                    patron = new RegularPatron(name);
                }

                if (!registerPatron(patron)) {
                    System.out.println("An account with that ID already exists.");
                } else {
                    System.out.println("Account created. Your ID is: " + patron.getId());
                    System.out.println("You are now logged in as " + patron.getName() + ".");
                    loggedInFlow(input, patron);
                }
            } else if (choice.equalsIgnoreCase("L")) {
                System.out.println("Enter your ID:");
                String id = input.nextLine();

                Patron patron = findPatron(id);

                if (patron == null) {
                    System.out.println("ID not found.");
                } else {
                    System.out.println("Welcome back, " + patron.getName() + ".");
                    loggedInFlow(input, patron);
                }
            }
        }

        input.close();
    }

    private static void loggedInFlow(Scanner input, Patron patron) {
        System.out.println("Current grid:");
        System.out.print(gridString(grid));

        System.out.println("Account details:");

        if (patron instanceof RegularPatron) {
            System.out.println("Type: Regular");
            System.out.printf("Monthly dues: $%.2f%n", RegularPatron.MONTHLY_DUES);
        } else if (patron instanceof PremiumPatron) {
            System.out.println("Type: Premium");
            System.out.printf("Annual dues: $%.2f%n", PremiumPatron.ANNUAL_DUES);
            System.out.println("Guest passes per year: " + PremiumPatron.GUEST_PASSES);
        }

        System.out.println("Enter row (1-5):");
        int row = Integer.parseInt(input.nextLine());

        System.out.println("Enter seat (1-8):");
        int seat = Integer.parseInt(input.nextLine());

        if (reserve(grid, row, seat, patron)) {
            System.out.println("Reserved seat (" + row + ", " + seat + ") for " + patron.getName() + ".");
        } else {
            System.out.println("Reservation failed.");
        }
    }
}

