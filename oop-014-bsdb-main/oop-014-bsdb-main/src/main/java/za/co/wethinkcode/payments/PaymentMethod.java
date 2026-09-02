package za.co.wethinkcode.payments;

public abstract class PaymentMethod {

    private final String reference;
    private final double amount;

    protected PaymentMethod(String reference, double amount) {
        this.reference = reference;
        this.amount = amount;
    }

    public String getReference() {
        return reference;
    }

    public double getAmount() {
        return amount;
    }

    public abstract double transactionFee();

    public abstract int settlementDays();

    @Override
    public String toString() {
        return String.format(
                "%s[reference=%s, amount=%.2f, fee=%.2f, settlementDays=%d]",
                getClass().getSimpleName(), reference, amount, transactionFee(), settlementDays());
    }
}
