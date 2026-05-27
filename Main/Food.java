package Main;
public class Food extends MenuItem {
 
  
    public Food(String name, double price) {
        super(name, "Food", price);
    }
    
    public double calculatePrice(String size, String topping) {
        double finalPrice = price;
 
        if (!topping.equals("None")) {
            finalPrice = finalPrice + 1.00;
        }
 
        return finalPrice;
    }
}