package decorator;

/** Adds home delivery for a fee. */
public class HomeDeliveryDecorator extends LoanDecorator {
    public HomeDeliveryDecorator(Loan wrapped) { super(wrapped); }
    @Override public double getFee() { return wrapped.getFee() + 10.0; }
    @Override public String getDescription() { return wrapped.getDescription() + " + HomeDelivery"; }
}
