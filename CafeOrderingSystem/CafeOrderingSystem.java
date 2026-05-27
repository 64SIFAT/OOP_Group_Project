package CafeOrderingSystem;
import javax.swing.JOptionPane;

public class CafeOrderingSystem {

    public static void main(String[] args) {

        Drink orders[] = new Drink[10];

        int count = 0;
        int choice;

        do {

            String menu =
                    "==== CAFE ORDERING SYSTEM ====\n" +
                    "1. Order Drink\n" +
                    "2. Display Receipt\n" +
                    "3. Exit";

            choice = Integer.parseInt(
                    JOptionPane.showInputDialog(menu));

            switch(choice) {

                case 1:

                    String item = JOptionPane.showInputDialog(
                            "Choose Drink:\n" +
                            "1. Coffee (RM8)\n" +
                            "2. Milk Tea (RM10)\n" +
                            "3. Chocolate (RM12)");

                    String itemName = "";
                    double basePrice = 0;

                    if(item.equals("1")) {
                        itemName = "Coffee";
                        basePrice = 8;
                    }
                    else if(item.equals("2")) {
                        itemName = "Milk Tea";
                        basePrice = 10;
                    }
                    else if(item.equals("3")) {
                        itemName = "Chocolate";
                        basePrice = 12;
                    }
                    else {
                        JOptionPane.showMessageDialog(null,
                                "Invalid Choice!");
                        break;
                    }

                    String size = JOptionPane.showInputDialog(
                            "Choose Size:\n" +
                            "Small\nMedium\nLarge");

                    String topping = JOptionPane.showInputDialog(
                            "Choose Topping:\n" +
                            "None\nPearl\nCheese Foam");

                    orders[count] = new Drink(
                            itemName,
                            basePrice,
                            size,
                            topping);

                    JOptionPane.showMessageDialog(null,
                            "Order Added Successfully!");

                    count++;

                    break;

                case 2:

                    String receipt = "==== RECEIPT ====\n";

                    double grandTotal = 0;

                    for(int i = 0; i < count; i++) {

                        receipt += "\nOrder " + (i + 1) + "\n";
                        receipt += orders[i].getReceipt() + "\n";

                        grandTotal += orders[i].calculatePrice();
                    }

                    receipt += "\nGrand Total: RM " + grandTotal;

                    JOptionPane.showMessageDialog(null, receipt);

                    break;

                case 3:

                    JOptionPane.showMessageDialog(null,
                            "Thank You!");

                    break;

                default:

                    JOptionPane.showMessageDialog(null,
                            "Invalid Option!");
            }

        } while(choice != 3);
    }
}
