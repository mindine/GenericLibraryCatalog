package catalog;

import java.util.Scanner;

public class Main {

    private static final Scanner input = new Scanner(System.in);
    private static Catalog<String> catalog = new Catalog<>();

    public static void main(String[] args) {
        int choice;
        while (true) {
            System.out.println("""
                    Welcome to our Generic Library Catalog!!!
                    *****************************************
                    
                    1. Add new item
                    2. Remove item
                    3. View item details
                    4. Display catalog
                    5. Quit
                    
                    """);

            try {
                System.out.print("\n Enter choice: ");
                choice = input.nextInt();
                input.nextLine(); // consume leftover newLine
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number between 1 and 5.");
                input.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> addItem();
                case 2 -> removeItem();
                case 3 -> getDetails();
                case 4 -> catalog.displayCatalog();
                case 5 -> {
                    System.out.println("Good Bye!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addItem() {

        System.out.print("Enter title: ");
        String title = input.nextLine().trim();

        System.out.print("Enter author: ");
        String author = input.nextLine().trim();

        System.out.print("Enter item type: ");
        String itemType = input.nextLine().trim();

        String ID = "ID" + (int)(Math.random() * 1000);

        LibraryItem<String> libraryItem =
                new LibraryItem<>(title, author, ID, itemType);

        catalog.addItem(libraryItem);
        System.out.println("Item " + ID + " added successfully! \n");
    }

    private static void removeItem() {

        System.out.print("Enter ID: ");
        String id = input.nextLine().trim();

        catalog.removeItem(id);
    }

    private static void getDetails() {

        System.out.print("Enter ID: ");
        String id = input.nextLine().trim();

        catalog.getItemDetails(id);
    }
}