package Main;

import javax.swing.JOptionPane;

public class Main {

    static MenuItem[] menu = new MenuItem[10];
    static int menuCount = 10;

    static String[] orderNames    = new String[20];
    static double[] orderPrices   = new double[20];
    static int      orderCount    = 0;

    public static void main(String[] args) {

        menu[0]  = new Drink("Espresso",       4.50);
        menu[1]  = new Drink("Latte",          5.50);
        menu[2]  = new Drink("Cappuccino",     5.50);
        menu[3]  = new Drink("Matcha Latte",   6.00);
        menu[4]  = new Drink("Iced Chocolate", 6.50);
        menu[5]  = new Food("Croissant",       5.00);
        menu[6]  = new Food("Club Sandwich",   9.50);
        menu[7]  = new Food("Chicken Wrap",   10.00);
        menu[8]  = new Food("Waffle",          8.00);
        menu[9]  = new Food("Cheese Toast",    6.50);

        boolean running = true;

        while (running) {
            String choice = JOptionPane.showInputDialog(
                "==============================\n" +
                "   AIU CAFE ORDERING SYSTEM\n" +
                "==============================\n" +
                "1. View Menu\n" +
                "2. Order Item\n" +
                "3. View Order & Total\n" +
                "4. Print Receipt\n" +
                "5. Exit\n" +
                "==============================\n" +
                "Enter your choice (1-5):"
            );
            if (choice == null) {
                running = false;
            } else if (choice.equals("1")) {
                showMenu();
            } else if (choice.equals("2")) {
                orderItem();
            } else if (choice.equals("3")) {
                showTotal();
            } else if (choice.equals("4")) {
                printReceipt();
            } else if (choice.equals("5")) {
                running = false;
            } else {
                JOptionPane.showMessageDialog(null, "Invalid choice. Please enter 1-5.");
            }
        }
        JOptionPane.showMessageDialog(null, "Thank you for visiting AIU Cafe!");
    }

    static void showMenu() {
        String output = "==============================\n";
        output = output + "         AIU CAFE MENU\n";
        output = output + "==============================\n";
        output = output + "  DRINKS (size: +RM1 Med / +RM2 Large)\n";
        output = output + "  Toppings: +RM 0.50\n";
        output = output + "------------------------------\n";

        // Loop through menu array to show drinks
        for (int i = 0; i < menuCount; i++) {
            if (menu[i] instanceof Drink) {
                output = output + "  [" + (i + 1) + "] " + menu[i].name
                       + "  - RM " + menu[i].price + "\n";
            }
        }
        output = output + "------------------------------\n";
        output = output + "  FOOD (toppings: +RM 1.00)\n";
        output = output + "------------------------------\n";

        for (int i = 0; i < menuCount; i++) {
            if (menu[i] instanceof Food) {
                output = output + "  [" + (i + 1) + "] " + menu[i].name
                       + "  - RM " + menu[i].price + "\n";
            }
        }

        output = output + "==============================";
        JOptionPane.showMessageDialog(null, output);
    }
    static void orderItem() {
        // Ask for item number
        String input = JOptionPane.showInputDialog(
            "Enter item number (1-" + menuCount + "):\n" +
            "(Click View Menu first to see the list)"
        );

        if (input == null) return;

        int itemNum;
        try {
            itemNum = Integer.parseInt(input);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Please enter a number.");
            return;
        }
        if (itemNum < 1 || itemNum > menuCount) {
            JOptionPane.showMessageDialog(null, "Invalid item number.");
            return;
        }

        MenuItem chosen = menu[itemNum - 1];

        String size = "Regular";
        if (chosen instanceof Drink) {
            String[] sizes = { "Small", "Medium", "Large" };
            size = (String) JOptionPane.showInputDialog(
                null,
                "Choose size for " + chosen.name + ":\n" +
                "Small = base price\n" +
                "Medium = +RM 1.00\n" +
                "Large  = +RM 2.00",
                "Select Size",
                JOptionPane.QUESTION_MESSAGE,
                null,
                sizes,
                sizes[0]
            );
            if (size == null) return;
        }

        String[] toppingOptions;
        if (chosen instanceof Drink) {
            toppingOptions = new String[]{ "None", "Pearl (+RM0.50)", "Grass Jelly (+RM0.50)", "Pudding (+RM0.50)" };
        } else {
            toppingOptions = new String[]{ "None", "Extra Cheese (+RM1.00)", "Bacon (+RM1.00)", "Fried Egg (+RM1.00)" };
        }

        String toppingFull = (String) JOptionPane.showInputDialog(
            null,
            "Choose topping for " + chosen.name + ":",
            "Select Topping",
            JOptionPane.QUESTION_MESSAGE,
            null,
            toppingOptions,
            toppingOptions[0]
        );
        if (toppingFull == null) return;
        String topping = "None";
        if (!toppingFull.equals("None")) {
            topping = "Yes";
        }
        double finalPrice = chosen.calculatePrice(size, topping);

        String itemLabel = chosen.name;
        if (chosen instanceof Drink) {
            itemLabel = itemLabel + " (" + size + ")";
        }
        if (!toppingFull.equals("None")) {
            itemLabel = itemLabel + " + " + toppingFull;
        }
        if (orderCount < 20) {
            orderNames[orderCount]  = itemLabel;
            orderPrices[orderCount] = finalPrice;
            orderCount++;
            JOptionPane.showMessageDialog(null,
                "Added to order!\n" +
                itemLabel + "\n" +
                "Price: RM " + String.format("%.2f", finalPrice)
            );
        } else {
            JOptionPane.showMessageDialog(null, "Order is full (max 20 items).");
        }
    }
    static void showTotal() {
        if (orderCount == 0) {
            JOptionPane.showMessageDialog(null, "Your order is empty!");
            return;
        }

        String output = "==============================\n";
        output = output + "       YOUR ORDER\n";
        output = output + "==============================\n";

        double subtotal = 0;

        for (int i = 0; i < orderCount; i++) {
            output = output + (i + 1) + ". " + orderNames[i]
                   + "  RM " + String.format("%.2f", orderPrices[i]) + "\n";
            subtotal = subtotal + orderPrices[i];
        }

        double tax   = subtotal * 0.06;
        double total = subtotal + tax;

        output = output + "------------------------------\n";
        output = output + "Subtotal : RM " + String.format("%.2f", subtotal) + "\n";
        output = output + "Tax (6%) : RM " + String.format("%.2f", tax)      + "\n";
        output = output + "TOTAL    : RM " + String.format("%.2f", total)    + "\n";
        output = output + "==============================";

        JOptionPane.showMessageDialog(null, output);
    }

    static void printReceipt() {
        if (orderCount == 0) {
            JOptionPane.showMessageDialog(null, "No items in order yet!");
            return;
        }

        double subtotal = 0;
        for (int i = 0; i < orderCount; i++) {
            subtotal = subtotal + orderPrices[i];
        }

        double tax   = subtotal * 0.06;
        double total = subtotal + tax;

        String output = "==============================\n";
        output = output + "        AIU CAFE\n";
        output = output + " Albukhary International Uni\n";
        output = output + "==============================\n";
        output = output + "  ITEM                AMOUNT\n";
        output = output + "------------------------------\n";

        for (int i = 0; i < orderCount; i++) {
            output = output + "  " + orderNames[i] + "\n";
            output = output + "       RM " + String.format("%.2f", orderPrices[i]) + "\n";
        }

        output = output + "------------------------------\n";
        output = output + "Subtotal : RM " + String.format("%.2f", subtotal) + "\n";
        output = output + "Tax (6%) : RM " + String.format("%.2f", tax)      + "\n";
        output = output + "TOTAL    : RM " + String.format("%.2f", total)    + "\n";
        output = output + "==============================\n";
        output = output + "  Thank you! Come again :)\n";
        output = output + "==============================";

        JOptionPane.showMessageDialog(null, output);
    }
}