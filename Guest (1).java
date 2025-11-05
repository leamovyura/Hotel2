package hotel;

public class Guest extends Person {
    private String passportId;
    private String email;

    public void setGuestData(String n, String ph, String pid, String em) {
        name = n;
        phone = ph;
        passportId = pid;
        email = em;
    }

    public void checkIn() {
        System.out.println(name + " заселився у готель.");
    }

    public void checkOut() {
        System.out.println(name + " виселився з готелю.");
    }

    @Override
    public void showInfo() {
        System.out.println("Гість: " + name + ", Паспорт: " + passportId + ", Телефон: " + phone + ", Email: " + email);
    }
}
