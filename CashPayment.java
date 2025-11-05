package hotel;

public class CashPayment extends Payment {
    private String cashierName;

    public void setCashPaymentData(String d, double a, String gName, String cashier) {
        date = d;
        amount = a;
        guestName = gName;
        cashierName = cashier;
    }

    @Override
    public void processPayment() {
        System.out.println("Оплата готівкою від " + guestName + " на суму " + amount + " грн. Касир: " + cashierName);
    }
}
