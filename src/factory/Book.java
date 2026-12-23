package factory;

public class Book extends LibraryItem {
    private final String author;
    public Book(String id, String title, String author) { super(id, title); this.author = author; }
    @Override public String getType() { return "Book"; }
    @Override public int getLoanDays() { return 14; }
    @Override public String getDetails() { return "Author: " + author; }
}
