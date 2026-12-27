package shop.manager;

import shop.model.Product;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class OrderManager {

    private final Path orderFile = Paths.get("data", "Orders.csv");
    private final Path itemFile = Paths.get("data", "OrderItems.csv");
    private final Path paymentFile = Paths.get("data", "Payments.csv");

    public boolean saveOrder(int customerId, Map<Product, Integer> items,
            int discountPercent, BigDecimal amount, String method) {
        try {
            List<String> orders = readLines(orderFile);
            List<String> orderItems = readLines(itemFile);
            List<String> payments = readLines(paymentFile);

            int orderId = nextId(orders);
            int paymentId = nextId(payments);
            LocalDate today = LocalDate.now();

            orders.add(orderId + "," + customerId + "," + today + "," + discountPercent);
            for (Map.Entry<Product, Integer> e : items.entrySet()) {
                orderItems.add(orderId + "," + e.getKey().getId() + ","
                        + e.getValue() + "," + e.getKey().getPrice().toPlainString());
            }
            payments.add(paymentId + "," + orderId + "," + amount.toPlainString()
                    + "," + method + "," + today);

            Files.write(orderFile, orders);
            Files.write(itemFile, orderItems);
            Files.write(paymentFile, payments);
            return true;
        }
        catch (IOException | RuntimeException e) {
            System.out.println("Could not save order: " + e.getMessage());
            return false;
        }
    }

    private List<String> readLines(Path path) throws IOException {
        List<String> lines = new ArrayList<>(Files.readAllLines(path));
        lines.removeIf(line -> line.trim().isEmpty());
        return lines;
    }

    private int nextId(List<String> lines) {
        int max = 0;
        for (int i = 1; i < lines.size(); i++) { // skip header
            max = Math.max(max, Integer.parseInt(lines.get(i).split(",")[0].trim()));
        }
        return max + 1;
    }
}