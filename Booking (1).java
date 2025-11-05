package hotel;

public class Booking {
    protected String startDate;
    protected String endDate;
    protected String guestName;
    protected int roomNumber;
    protected String status;

    public void setBookingData(String sd, String ed, String gName, int rNum, String st) {
        startDate = sd;
        endDate = ed;
        guestName = gName;
        roomNumber = rNum;
        status = st;
    }

    public void confirm() {
        status = "Підтверджено";
        System.out.println("Бронювання підтверджено для " + guestName);
    }

    public void cancel() {
        status = "Скасовано";
        System.out.println("Бронювання скасовано для " + guestName);
    }

    public String toString() {
        return "Бронювання: " + guestName + " (Кімната №" + roomNumber + "), " +
                startDate + " - " + endDate + ", Статус: " + status;
    }
}
