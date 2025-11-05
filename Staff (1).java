package hotel;

public class Staff extends Person {
    private String position;
    private String schedule;

    public void setStaffData(String n, String ph, String p, String sch) {
        name = n;
        phone = ph;
        position = p;
        schedule = sch;
    }

    protected void changeSchedule(String newSchedule) {
        schedule = newSchedule;
        System.out.println("Новий графік для " + name + ": " + schedule);
    }

    @Override
    public void showInfo() {
        System.out.println("Працівник: " + name + ", Посада: " + position + ", Телефон: " + phone + ", Графік: " + schedule);
    }
}
