package hotel;

public class RoomService extends Service {
    private String roomType;

    public void setRoomServiceData(String n, double pr, String rt) {
        name = n;
        price = pr;
        roomType = rt;
    }

    @Override
    public void useService() {
        System.out.println("Послуга для кімнати типу \"" + roomType + "\" виконана: " + name);
    }
}
