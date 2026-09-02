package za.co.wethinkcode.payments;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EftPaymentTest {

    @Test
    void transactionFee_isFlatTenRand_forSmallAmount() {
        EftPayment payment = new EftPayment("EFT-001", 100.00);
        assertEquals(10.00, payment.transactionFee(), 0.001);
    }

    @Test
    void transactionFee_isFlatTenRand_forLargeAmount() {
        EftPayment payment = new EftPayment("EFT-002", 50000.00);
        assertEquals(10.00, payment.transactionFee(), 0.001);
    }

    @Test
    void transactionFee_doesNotScaleWithAmount() {
        EftPayment small = new EftPayment("EFT-003", 100.00);
        EftPayment large = new EftPayment("EFT-004", 10000.00);
        assertEquals(small.transactionFee(), large.transactionFee(), 0.001);
    }

    @Test
    void settlementDays_isThreeDays() {
        EftPayment payment = new EftPayment("EFT-005", 500.00);
        assertEquals(3, payment.settlementDays());
    }

    @Test
    void settlementDays_isLongerThanCardPayment() {
        EftPayment eft = new EftPayment("EFT-006", 500.00);
        CardPayment card = new CardPayment("CARD-010", 500.00);
        assertTrue(eft.settlementDays() > card.settlementDays());
    }

    @Test
    void getReference_returnsReferenceProvided() {
        EftPayment payment = new EftPayment("EFT-007", 300.00);
        assertEquals("EFT-007", payment.getReference());
    }
}
