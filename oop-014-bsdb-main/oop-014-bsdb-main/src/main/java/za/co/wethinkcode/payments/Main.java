package za.co.wethinkcode.payments;

public class Main {

    public static void main(String[] args) {
        PaymentMethod card = new CardPayment("CARD-1001", 1500.00);
        PaymentMethod eft = new EftPayment("EFT-2001", 1500.00);

        System.out.println(card);
        System.out.println(eft);
    }
}
