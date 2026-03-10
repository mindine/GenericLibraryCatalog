package catalog;

import java.util.ArrayList;

public class Catalog<T> {
    private ArrayList<LibraryItem<T>> libraryItems;

    public Catalog() {
        libraryItems = new ArrayList<>();
    }

    public void addItem(LibraryItem<T> libraryItem) {
        libraryItems.add(libraryItem);
    }

    public void displayCatalog() {
        if(libraryItems.isEmpty()) {
            System.out.println("No items in Catalog");
            return;
        }

        for (LibraryItem<T> libraryItem : libraryItems) {
            System.out.println(libraryItem);
        }
    }

    public void removeItem(String itemID) {
        for (var i = 0; i < libraryItems.size(); i++) {
            if (libraryItems.get(i).getItemID().equals(itemID)) {
                libraryItems.remove(i);
                System.out.println("item removed successfully");
                return;
            }
        }

        System.out.println("Item with ID " + itemID + " not found");
    }

    public void getItemDetails(String itemID) {
        for (LibraryItem<T> libraryItem : libraryItems) {
            if (libraryItem.getItemID().equals(itemID)) {
                System.out.println(libraryItem);
                return;
            }
        }
        System.out.println("Item with ID " + itemID + " not found");
    }
}
