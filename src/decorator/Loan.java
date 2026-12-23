package decorator;

import factory.LibraryItem;
import model.Member;

/** Component of the Decorator pattern. */
public interface Loan {
    LibraryItem getItem();
    Member getMember();
    int getDays();
    double getFee();
    String getDescription();
}
