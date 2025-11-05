package hotel;

public class Main {
    public static void main(String[] args) {
        Guest guest = new Guest();
        guest.setGuestData("Іван Петренко", "+380501234567", "AB123456", "ivan@example.com");
        guest.showInfo();
        guest.checkIn();

        Staff staff = new Staff();
        staff.setStaffData("Олена Коваль", "+380971112233", "Адміністратор", "09:00-18:00");
        staff.showInfo();
        staff.changeSchedule("10:00-19:00");

        RoomService cleaning = new RoomService();
        cleaning.setRoomServiceData("Прибирання кімнати", 300, "Люкс");
        cleaning.useService();

        MealService breakfast = new MealService();
        breakfast.setMealServiceData("Сніданок", 200, "Континентальний");
        breakfast.useService();

        CashPayment cash = new CashPayment();
        cash.setCashPaymentData("2023-10-01", 4500, guest.name, "Марина");
        cash.processPayment();

        CardPayment card = new CardPayment();
        card.setCardPaymentData("2023-10-02", 3200, guest.name, "Visa");
        card.processPayment();
    }
}
