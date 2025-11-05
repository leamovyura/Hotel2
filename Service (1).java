package hotel;

public class Service {
    protected String name;
    protected double price;

    public void setServiceData(String n, double pr) {
        name = n;
        price = pr;
    }

    public void useService() {
        System.out.println("Послуга \"" + name + "\" використана.");
    }

    public String toString() {
        return "Послуга: " + name + ", Ціна: " + price + " грн";
    }
}
