import decorator.Loan;
import decorator.LoanOption;
import factory.ItemFactory;
import gui.LibraryGUI;
import model.Member;
import proxy.LibraryService;
import proxy.LibraryServiceProxy;
import singleton.LibraryManager;

/** Run without arguments for the GUI, or with the argument "console" for the console demo. */
public class Main {
    public static void main(String[] args) {
        seedData();
        if (args.length > 0 && args[0].equals("console")) consoleDemo();
        else LibraryGUI.launch();
    }

    private static void seedData() {
        LibraryManager lib = LibraryManager.getInstance();                       // Singleton
        lib.addItem(ItemFactory.create("book", "B1", "Clean Code", "Robert Martin"));   // Factory
        lib.addItem(ItemFactory.create("book", "B2", "Design Patterns", "GoF"));
        lib.addItem(ItemFactory.create("book", "B3", "The Pragmatic Programmer", "Hunt & Thomas"));
        lib.addItem(ItemFactory.create("magazine", "M1", "National Geographic", "Dec 2026"));
        lib.addItem(ItemFactory.create("magazine", "M2", "Scientific American", "Nov 2026"));
        lib.addItem(ItemFactory.create("dvd", "D1", "Inception", "148 min"));
        lib.addItem(ItemFactory.create("dvd", "D2", "The Matrix", "136 min"));
        lib.addMember(new Member("U1", "Ali", true));
        lib.addMember(new Member("U2", "Sara", true));
        lib.addMember(new Member("U3", "Omar", false));      // inactive membership
        lib.addMember(new Member("U4", "Ahmed", true));
    }

    private static void consoleDemo() {
        LibraryManager lib = LibraryManager.getInstance();
        System.out.println("Singleton check (same instance): " + (lib == LibraryManager.getInstance()));
        System.out.println("\n=== Library Catalog ===");
        lib.getAllItems().forEach(System.out::println);
        Member ali = lib.findMember("U1"), sara = lib.findMember("U2"), omar = lib.findMember("U3"), ahmed = lib.findMember("U4");
        LibraryService service = new LibraryServiceProxy();                      // Proxy

        System.out.println("\n=== Borrowing with Decorator ===");
        print(service.borrowItem(ali, "B1", LoanOption.EXTENDED, LoanOption.INSURANCE));
        print(service.borrowItem(ali, "D1", LoanOption.DELIVERY));

        System.out.println("\n=== Proxy: inactive member ===");
        try { service.borrowItem(omar, "M1"); }
        catch (SecurityException e) { System.out.println("   " + e.getMessage()); }

        System.out.println("\n=== Observer: waiting list ===");
        try { service.borrowItem(sara, "B1"); }
        catch (IllegalStateException e) { System.out.println("   " + e.getMessage()); }
        System.out.println("\nAli returns the book:");
        service.returnItem(ali, "B1");

        System.out.println("\n=== Proxy: loan limit ===");
        service.borrowItem(ahmed, "B1");
        service.borrowItem(ahmed, "B2");
        service.borrowItem(ahmed, "M1");
        try { service.borrowItem(ahmed, "D1"); }
        catch (Exception e) { System.out.println("   " + e.getMessage()); }
    }

    private static void print(Loan l) {
        System.out.println("   " + l.getItem().getTitle() + " -> " + l.getDescription()
                + " | " + l.getDays() + " days | fee: " + l.getFee());
    }
}
