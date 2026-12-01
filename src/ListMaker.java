import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        String menuChoice = "";
        boolean done = false;

        do {
            // Display the current list and menu options every loop
            displayList();
            displayMenu();

            // Get bullet-proofed menu choice using RegEx
            menuChoice = SafeInput.getRegExString(in, "Enter your menu choice", "[AaDdIiPpQq]");
            menuChoice = menuChoice.toUpperCase();

            switch (menuChoice) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    done = quitProgram();
                    break;
            }
        } while (!done);

        System.out.println("Thank you for using ListMaker. Goodbye!");
    }

    // --- MENU OPTION METHODS ---

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to add to the list");
        list.add(item);
        System.out.println("\"" + item + "\" has been added to the end of the list.");
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is currently empty. Nothing to delete.");
            return;
        }

        displayNumberedList();
        // Users see 1-based indexing, so we subtract 1 for the ArrayList index
        int itemNum = SafeInput.getRangedInt(in, "Enter the item number to delete", 1, list.size());
        String removedItem = list.remove(itemNum - 1);
        System.out.println("\"" + removedItem + "\" has been deleted from the list.");
    }

    private static void insertItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to insert");

        if (list.isEmpty()) {
            list.add(item);
            System.out.println("List was empty, so \"" + item + "\" was added at position 1.");
            return;
        }

        displayNumberedList();
        // Allow inserting anywhere from position 1 up to list.size() + 1 (the very end)
        int position = SafeInput.getRangedInt(in, "Enter the position number where you want to insert the item", 1, list.size() + 1);
        list.add(position - 1, item);
        System.out.println("\"" + item + "\" has been inserted at position " + position + ".");
    }

    private static void printList() {
        System.out.println("\n================ CURRENT LIST ================");
        if (list.isEmpty()) {
            System.out.println("[ The list is currently empty ]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s\n", (i + 1), list.get(i));
            }
        }
        System.out.println("==============================================\n");
    }

    private static boolean quitProgram() {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }

    // --- PRIVATE STATIC UTILITY FUNCTIONS ---

    private static void displayMenu() {
        System.out.println("\n--- MENU OPTIONS ---");
        System.out.println("A - Add an item to the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("P - Print (display) the list");
        System.out.println("Q - Quit the program");
    }

    private static void displayList() {
        System.out.println("\n----------------------------------------------");
        System.out.print("Current List: ");
        if (list.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            System.out.println(String.join(", ", list));
        }
        System.out.println("----------------------------------------------");
    }

    private static void displayNumberedList() {
        System.out.println("\n--- Numbered List ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), list.get(i));
        }
        System.out.println("---------------------");
    }
}