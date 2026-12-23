package factory;

/** Factory Pattern: creates the right LibraryItem from a type name. */
public class ItemFactory {
    private ItemFactory() {}

    /** @param extra author for Book, issue for Magazine, duration for DVD */
    public static LibraryItem create(String type, String id, String title, String extra) {
        switch (type.toLowerCase()) {
            case "book":     return new Book(id, title, extra);
            case "magazine": return new Magazine(id, title, extra);
            case "dvd":      return new DVD(id, title, extra);
            default: throw new IllegalArgumentException("Unknown item type: " + type);
        }
    }
}
