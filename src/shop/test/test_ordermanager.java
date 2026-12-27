package shop.test;


import shop.manager.OrderManager;
import shop.model.Product;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.*;

public class test_ordermanager{

    static void check(String title, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + title);
    }

    static List<String> read(Path path) throws IOException {
        List<String> lines = new ArrayList<>(Files.readAllLines(path));
        lines.removeIf(line -> line.trim().isEmpty());
        return lines;
    }

    static String last(List<String> lines) {
        return lines.get(lines.size() - 1);
    }

    public static void main(String[] args) throws IOException {
        Path orders = Paths.get("data", "Orders.csv");
        Path items = Paths.get("data", "OrderItems.csv");
        Path payments = Paths.get("data", "Payments.csv");

        // backup, because saveOrder writes to the real files
        byte[] ordersBackup = Files.readAllBytes(orders);
        byte[] itemsBackup = Files.readAllBytes(items);
        byte[] paymentsBackup = Files.readAllBytes(payments);

        try {
            int ordersBefore = read(orders).size();
            int itemsBefore = read(items).size();
            int paymentsBefore = read(payments).size();

            Map<Product, Integer> cart = new LinkedHashMap<>();
            cart.put(new Product(1, "Milk", 1, new BigDecimal("2.5"), 40), 2);
            cart.put(new Product(2, "Cheese", 1, new BigDecimal("5.75"), 25), 2);

            OrderManager manager = new OrderManager();
            boolean saved = manager.saveOrder(1, cart, 10, new BigDecimal("14.85"), "Card");

            check("saveOrder returns true", saved);
            check("one new order", read(orders).size() == ordersBefore + 1);
            check("two new items", read(items).size() == itemsBefore + 2);
            check("one new payment", read(payments).size() == paymentsBefore + 1);

            String[] order = last(read(orders)).split(",");
            String[] item = last(read(items)).split(",");
            String[] payment = last(read(payments)).split(",");

            check("order customer and discount",
                    order[1].equals("1") && order[3].equals("10"));
            check("item belongs to order",
                    item[0].equals(order[0]) && item[1].equals("2")
                    && item[2].equals("2") && item[3].equals("5.75"));
            check("payment belongs to order",
                    payment[1].equals(order[0]) && payment[2].equals("14.85")
                    && payment[3].equals("Card"));
        } finally {
            // restore the original files
            Files.write(orders, ordersBackup);
            Files.write(items, itemsBackup);
            Files.write(payments, paymentsBackup);
        }
    }
}