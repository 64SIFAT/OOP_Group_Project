package CafeOrderingSystem;
class Drink extends MenuItem {

    private String size;
    private String topping;

    Drink(String itemName, double basePrice, String size, String topping) {
        super(itemName, basePrice);
        this.size = size;
        this.topping = topping;
    }

    @Override
    double calculatePrice() {

        double total = basePrice;

        if(size.equalsIgnoreCase("Medium")) {
            total += 2;
        }
        else if(size.equalsIgnoreCase("Large")) {
            total += 4;
        }
        if(topping.equalsIgnoreCase("Pearl")) {
            total += 2;
        }
        else if(topping.equalsIgnoreCase("Cheese Foam")) {
            total += 3;
        }

        return total;
    }
    String getReceipt() {
        return "Item: " + itemName +
               "\nSize: " + size +
               "\nTopping: " + topping +
               "\nTotal Price: RM " + calculatePrice();
    }
}
