package hotel;

public class Payment {
    protected String date;
    protected double amount;
    protected String guestName;

    public void setPaymentData(String d, double a, String gName) {
        date = d;
        amount = a;
        guestName = gName;
    }

    public void processPayment() {
        System.out.println("Оплата від " + guestName + " на суму " + amount + " грн виконана.");
    }

    public String toString() {
        return "Платіж: " + guestName + ", Сума: " + amount + " грн, Дата: " + date;
    }
}
