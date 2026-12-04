import java.util.List;
import java.util.Scanner;

// Starting point: shows the menu and reads user input
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final LibraryManager manager = new LibraryManager(new FileHandler("library.txt"));

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add  2. View All  3. Update  4. Delete  5. Search  0. Exit");
            String choice = ask("Choice: ");
            try {
                switch (choice) {
                    case "1": addItem(); break;
                    case "2": show(manager.getAll()); break;
                    case "3": updateItem(); break;
                    case "4":
                        manager.delete(askId());
                        System.out.println("Deleted.");
                        break;
                    case "5": show(manager.search(ask("Title or ID: "))); break;
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String ask(String message) {
        System.out.print(message);
        if (!input.hasNextLine()) {
            System.exit(0);
        }
        return input.nextLine().trim();
    }

    private static int askId() throws InvalidInputException {
        try {
            return Integer.parseInt(ask("ID: "));
        } catch (NumberFormatException e) {
            throw new InvalidInputException("ID must be a whole number.");
        }
    }

    private static void addItem() throws InvalidInputException {
        String type = ask("Type (1 = Book, 2 = Magazine): ");
        if (!type.equals("1") && !type.equals("2")) {
            throw new InvalidInputException("Type must be 1 or 2.");
        }
        int id = askId();
        String title = ask("Title: ");
        LibraryItem item;
        if (type.equals("1")) {
            item = new Book(id, title, ask("Author: "));
        } else {
            item = new Magazine(id, title, ask("Issue number: "));
        }
        manager.add(item);
        System.out.println("Added.");
    }

    private static void updateItem() throws InvalidInputException {
        LibraryItem item = manager.findById(askId());
        System.out.println(item.getDetails());
        String title = ask("New title: ");
        String label = item.getType().equals("BOOK") ? "New author: " : "New issue number: ";
        manager.update(item.getId(), title, ask(label));
        System.out.println("Updated.");
    }

    private static void show(List<LibraryItem> list) {
        if (list.isEmpty()) {
            System.out.println("No records found.");
        }
        for (LibraryItem item : list) {
            System.out.println(item.getDetails()); // Polymorphism
        }
    }
}
