package Main;
public class MenuItem {
 
    String name;
    String category;
    double price;
 
    public MenuItem(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }
 
    public String getInfo() {
        return name + " (" + category + ") - RM " + price;
    }
 
    public double calculatePrice(String size, String topping) {
        return price;
    }
}
