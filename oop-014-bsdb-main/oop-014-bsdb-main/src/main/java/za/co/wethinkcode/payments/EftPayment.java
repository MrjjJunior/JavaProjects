package za.co.wethinkcode.payments;

public class EftPayment extends PaymentMethod{

    public static final double FLAT_FEE = 10.00;
    private static final int SETTLEMENT_DAYS = 3;

    public EftPayment(String reference, double amount) {
        super(reference, amount);
    }

    public double transactionFee() {
        return FLAT_FEE;
    }

    public int settlementDays() {
        return SETTLEMENT_DAYS;
    }
}
