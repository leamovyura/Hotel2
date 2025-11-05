package hotel;

public class Person {
    protected String name;
    protected String phone;

    public void setPersonData(String n, String ph) {
        name = n;
        phone = ph;
    }

    public void showInfo() {
        System.out.println("Особа: " + name + ", Телефон: " + phone);
    }
}
