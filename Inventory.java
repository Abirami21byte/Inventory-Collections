import java.util.*;

class Item {
    String code, name;
    double price;
    int quantity;

    Item(String code, String name, double price, int quantity) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {
        return String.format("%-10s %-15s %-10.2f %d",
                code, name, price, quantity);
    }
}

public class Inventory {

    static HashMap<String, Item> items = new HashMap<>();

    static void addItem(String code, String name, double price, int quantity) {
        items.put(code, new Item(code, name, price, quantity));
    }

    static void display() {
        for (Item i : items.values())
            System.out.println(i);
    }

    static void sortByName() {
        items.values().stream()
                .sorted(Comparator.comparing(i -> i.name))
                .forEach(System.out::println);
    }

    static void sortByPrice() {
        items.values().stream()
                .sorted(Comparator.comparingDouble(i -> i.price))
                .forEach(System.out::println);
    }

    static void sortByQuantity() {
        items.values().stream()
                .sorted(Comparator.comparingInt(i -> i.quantity))
                .forEach(System.out::println);
    }

    static void lowStock() {
        System.out.println("Low Stock Items:");
        for (Item i : items.values()) {
            if (i.quantity < 5)
                System.out.println(i);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        addItem("I101", "Pen", 10, 3);
        addItem("I102", "Book", 50, 10);
        addItem("I103", "Pencil", 5, 2);
        addItem("I104", "Bag", 500, 7);

        while (true) {
            System.out.println("\n1.Display 2.Sort Name 3.Sort Price");
            System.out.println("4.Sort Quantity 5.Low Stock 6.Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    display();
                    break;
                case 2:
                    sortByName();
                    break;
                case 3:
                    sortByPrice();
                    break;
                case 4:
                    sortByQuantity();
                    break;
                case 5:
                    lowStock();
                    break;
                case 6:
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
