package hotel;

public class MealService extends Service {
    private String mealType;

    public void setMealServiceData(String n, double pr, String mt) {
        name = n;
        price = pr;
        mealType = mt;
    }

    @Override
    public void useService() {
        System.out.println("Послуга харчування \"" + mealType + "\" виконана: " + name);
    }
}
