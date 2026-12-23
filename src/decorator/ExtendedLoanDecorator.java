package decorator;

/** Adds 7 extra days for a fee. */
public class ExtendedLoanDecorator extends LoanDecorator {
    public ExtendedLoanDecorator(Loan wrapped) { super(wrapped); }
    @Override public int getDays() { return wrapped.getDays() + 7; }
    @Override public double getFee() { return wrapped.getFee() + 5.0; }
    @Override public String getDescription() { return wrapped.getDescription() + " + Extended(+7 days)"; }
}
