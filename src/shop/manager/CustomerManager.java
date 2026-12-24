package shop.manager;

import shop.model.Customer;
import java.io.*;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CustomerManager {

    private String file = "data\\Customers.csv";
    private HashMap<Integer, Customer> customerMap;

    public CustomerManager() {
        customerMap = new HashMap<>();
    }

    public void loadCustomers() {
        BufferedReader reader = null;
        String line;
        boolean firstLine = true;

        try {
            reader = new BufferedReader(new FileReader(file));
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] row = line.split(",");

                int id = Integer.parseInt(row[0].trim());
                String name = row[1].trim();
                String email = row[2].trim();
                String phone=row[3].trim();
                String address=row[4].trim();
                int typeId = Integer.parseInt(row[5].trim());
                Customer c = new Customer(id, name, email,phone,address,typeId);
                customerMap.put(id, c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public Customer findCustomer(int id) {
        return customerMap.get(id);
    }

    public int getCustomerCount() {
        return customerMap.size();
    }

}
