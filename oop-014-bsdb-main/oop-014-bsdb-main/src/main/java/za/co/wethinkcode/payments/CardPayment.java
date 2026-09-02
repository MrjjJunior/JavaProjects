package za.co.wethinkcode.payments;

public class CardPayment extends PaymentMethod {

    public static final double FEE_RATE = 0.029;
    private static final int SETTLEMENT_DAYS = 2;

    public CardPayment(String reference, double amount) {
        super(reference, amount);
    }

    public double transactionFee() {
        return getAmount() * FEE_RATE;
    }

    public int settlementDays() {
        return SETTLEMENT_DAYS;
    }
}
