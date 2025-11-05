package hotel;

public class CardPayment extends Payment {
    private String cardType;

    public void setCardPaymentData(String d, double a, String gName, String cType) {
        date = d;
        amount = a;
        guestName = gName;
        cardType = cType;
    }

    @Override
    public void processPayment() {
        System.out.println("Оплата карткою (" + cardType + ") від " + guestName + " на суму " + amount + " грн.");
    }
}
