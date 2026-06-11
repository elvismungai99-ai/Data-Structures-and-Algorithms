import java.util.Scanner;

public class InventorySystem {
    private int stockCount;
    private String itemName;

    public InventorySystem(String name, int initialStock) {
        itemName = name;
        if (initialStock >= 0) {
            stockCount = initialStock;
        } else {
            stockCount = 0;
            System.out.println("invalid initial stock: set to 0");
        }
    }

    public void restock(int amount) {
        if (amount > 0) {
            stockCount = stockCount + amount;
            System.out.println(amount + "units added");
        }else {
            System.out.println("Error! restock amount should be positive");
        }
    }

    public void sell(int quantity) {
        if (quantity <= 0) {
            System.out.println("Error! sale quantity must be positive");
        } else if (quantity > stockCount) {
            System.out.println("Error! insufficient stock available: " + stockCount);
        } else {
            stockCount = stockCount - quantity;
            System.out.println("sale is successful. Remaining: " + stockCount);
        }
    }

    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in) ;

        System.out.print("enter the product name");
        String inputName = scanner.nextLine();

        System.out.print("enter your starting stock");
        int inputStartStock = scanner.nextInt();

        InventorySystem myProduct = new InventorySystem(inputName, inputStartStock);

        System.out.print("how many units would you like to sell");
        int saleQty = scanner.nextInt();
        myProduct.sell(saleQty);

        System.out.print("how many units are you adding to the inventory");
        int addQty = scanner.nextInt();
        myProduct.restock(addQty);

        scanner.close();
    }
}
