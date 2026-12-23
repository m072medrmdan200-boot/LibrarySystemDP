package decorator;

import factory.LibraryItem;
import model.Member;

/** Concrete component: a plain free loan. */
public class BasicLoan implements Loan {
    private final LibraryItem item;
    private final Member member;

    public BasicLoan(LibraryItem item, Member member) { this.item = item; this.member = member; }

    @Override public LibraryItem getItem() { return item; }
    @Override public Member getMember() { return member; }
    @Override public int getDays() { return item.getLoanDays(); }
    @Override public double getFee() { return 0.0; }
    @Override public String getDescription() { return "Basic loan"; }
}
