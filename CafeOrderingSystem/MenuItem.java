package CafeOrderingSystem;
class MenuItem {
    protected String itemName;
    protected double basePrice;

    MenuItem(String itemName, double basePrice) {
        this.itemName = itemName;
        this.basePrice = basePrice;
    }

    double calculatePrice() {
        return basePrice;
    }

    String displayItem() {
        return itemName + " - RM " + basePrice;
    }
}
