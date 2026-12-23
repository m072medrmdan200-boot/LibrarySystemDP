package decorator;

import factory.LibraryItem;
import model.Member;

/** Base decorator: wraps a Loan and delegates to it. */
public abstract class LoanDecorator implements Loan {
    protected final Loan wrapped;

    protected LoanDecorator(Loan wrapped) { this.wrapped = wrapped; }

    @Override public LibraryItem getItem() { return wrapped.getItem(); }
    @Override public Member getMember() { return wrapped.getMember(); }
    @Override public int getDays() { return wrapped.getDays(); }
    @Override public double getFee() { return wrapped.getFee(); }
    @Override public String getDescription() { return wrapped.getDescription(); }
}
