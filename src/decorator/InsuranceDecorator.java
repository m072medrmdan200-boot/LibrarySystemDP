package decorator;

/** Adds damage/loss insurance for a fee. */
public class InsuranceDecorator extends LoanDecorator {
    public InsuranceDecorator(Loan wrapped) { super(wrapped); }
    @Override public double getFee() { return wrapped.getFee() + 3.0; }
    @Override public String getDescription() { return wrapped.getDescription() + " + Insurance"; }
}
