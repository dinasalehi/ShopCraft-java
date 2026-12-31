package shop.manager;

import shop.model.Customer;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CustomerManager {

    private final Path customerFile = Paths.get("data", "Customers.csv");
    private final Path typeFile = Paths.get("data", "CustomerTypes.csv");

    private final Map<Integer, Customer> customerMap = new HashMap<>();
    private final Map<Integer, Integer> discounts = new HashMap<>();

    public void loadCustomers() {
        customerMap.clear();
        discounts.clear();
        try {
            for (String[] row : readRows(typeFile)) {
                discounts.put(Integer.parseInt(row[0].trim()),
                        Integer.parseInt(row[2].trim()));
            }
            for (String[] row : readRows(customerFile)) {
                Customer c = new Customer(
                        Integer.parseInt(row[0].trim()),
                        row[1].trim(),
                        row[2].trim(),
                        row[3].trim(),
                        row[4].trim(),
                        Integer.parseInt(row[5].trim()));
                customerMap.put(c.getId(), c);
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not load customers: " + e.getMessage());
        }
    }

    private List<String[]> readRows(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<String[]> rows = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) { // skip header
            if (!lines.get(i).trim().isEmpty()) {
                rows.add(lines.get(i).split(","));
            }
        }
        return rows;
    }


    public Customer login(String email, String phone) {
    for (Customer c : customerMap.values()) {
        if (c.getEmail().equalsIgnoreCase(email) && c.getPhone().equals(phone)) {
            return c;
        }
    }
    return null;
    }


    public Customer register(String name, String email, String phone, String address) {
        for (String value : new String[]{name, email, phone, address}) {
            if (value.isBlank() || value.contains(",")) return null;
        }

        if (customerMap.values().stream().anyMatch(c -> c.getEmail().equalsIgnoreCase(email))) {
            return null;
        }

        try {
            List<String> lines = new ArrayList<>(Files.readAllLines(customerFile));
            lines.removeIf(String::isBlank);
            int id = customerMap.keySet().stream().mapToInt(i -> i).max().orElse(0) + 1;
            lines.add(id + "," + name + "," + email + "," + phone + "," + address + ",3"); // 3 = New
            Files.write(customerFile, lines);
            Customer c = new Customer(id, name, email, phone, address, 3);
            customerMap.put(id, c);
            return c;

        } catch (IOException e) {
            System.out.println("Could not save customer: " + e.getMessage());
            return null;
        }
        
    }

    public Customer findCustomer(int id) {
        return customerMap.get(id);
    }

    public int getCustomerCount() {
        return customerMap.size();
    }

    public int getDiscountPercent(Customer customer) {
        return discounts.getOrDefault(customer.getTypeId(), 0);
    }
}