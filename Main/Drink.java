package Main;
public class Drink extends MenuItem {
 
    public Drink(String name, double price) {
        super(name, "Drink", price);
    }
 
    public double calculatePrice(String size, String topping) {
        double finalPrice = price;

        if (size.equals("Medium")) {
            finalPrice = price + 1.00;
        } else if (size.equals("Large")) {
            finalPrice = price + 2.00;
        }
        if (!topping.equals("None")) {
            finalPrice = finalPrice + 0.50;
        }
        return finalPrice;
    }
}
