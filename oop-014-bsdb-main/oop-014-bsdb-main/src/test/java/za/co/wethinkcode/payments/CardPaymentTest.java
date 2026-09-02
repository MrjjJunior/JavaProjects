package za.co.wethinkcode.payments;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CardPaymentTest {

    @Test
    void transactionFee_isPercentageOfAmount() {
        CardPayment payment = new CardPayment("CARD-001", 1000.00);
        assertEquals(1000.00 * CardPayment.FEE_RATE, payment.transactionFee(), 0.001);
    }

    @Test
    void transactionFee_scalesWithAmount() {
        CardPayment small = new CardPayment("CARD-002", 100.00);
        CardPayment large = new CardPayment("CARD-003", 2000.00);
        assertTrue(large.transactionFee() > small.transactionFee());
    }

    @Test
    void settlementDays_isTwoDays() {
        CardPayment payment = new CardPayment("CARD-004", 500.00);
        assertEquals(2, payment.settlementDays());
    }

    @Test
    void getReference_returnsReferenceProvided() {
        CardPayment payment = new CardPayment("CARD-005", 250.00);
        assertEquals("CARD-005", payment.getReference());
    }

    @Test
    void getAmount_returnsAmountProvided() {
        CardPayment payment = new CardPayment("CARD-006", 750.00);
        assertEquals(750.00, payment.getAmount(), 0.001);
    }
}
