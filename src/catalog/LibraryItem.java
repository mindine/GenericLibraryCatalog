package catalog;

public class LibraryItem<T> {
    private String title;
    private String author;
    private String itemID;
    private T itemType;

    public LibraryItem(String title, String author, String itemID, T itemType) {
        this.title = title;
        this.author = author;
        this.itemID = itemID;
        this.itemType = itemType;
    }

    @Override
    public String toString() {
        return "ID: " + itemID +
                "| Title: " + title +
                "| Author: " + author +
                "| Type: " + itemType + "\n";
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getItemID() {
        return itemID;
    }

    public T getItemType() {
        return itemType;
    }
}
