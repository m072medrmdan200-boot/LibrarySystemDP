package proxy;

import decorator.*;
import factory.LibraryItem;
import model.Member;
import singleton.LibraryManager;

/** Real subject: does the actual borrowing/returning work. */
public class RealLibraryService implements LibraryService {
    private final LibraryManager manager = LibraryManager.getInstance();

    @Override
    public Loan borrowItem(Member member, String itemId, LoanOption... options) {
        LibraryItem item = manager.findItem(itemId);
        if (item == null) throw new IllegalArgumentException("Item not found: " + itemId);

        if (!item.isAvailable()) {
            item.addObserver(member); // Observer: member will be notified on return
            throw new IllegalStateException("\"" + item.getTitle()
                    + "\" is already borrowed. " + member.getName() + " was added to the waiting list.");
        }

        Loan loan = new BasicLoan(item, member);
        for (LoanOption opt : options) {          // Decorator: stack the chosen add-ons
            switch (opt) {
                case EXTENDED:  loan = new ExtendedLoanDecorator(loan); break;
                case DELIVERY:  loan = new HomeDeliveryDecorator(loan); break;
                case INSURANCE: loan = new InsuranceDecorator(loan); break;
            }
        }
        item.setAvailable(false);
        manager.addLoan(loan);
        return loan;
    }

    @Override
    public void returnItem(Member member, String itemId) {
        LibraryItem item = manager.findItem(itemId);
        if (item == null) throw new IllegalArgumentException("Item not found: " + itemId);
        if (manager.removeLoan(member, item) == null)
            throw new IllegalStateException(member.getName() + " has not borrowed this item.");
        item.setAvailable(true); // triggers Observer notifications
    }
}
