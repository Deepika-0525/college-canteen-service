package college_canteen_order_management_system.operations;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;


public class FileManager {
	
	private String customersFile = "data/customers.txt";
    private String menuFile = "data/menu.txt";
    private String ordersFile = "data/orders.txt";
    private String reportFile = "data/report.txt";

    // Create data folder if it does not exist
    public void createDataFolder() {
        File folder = new File("data");
        if (!folder.exists()) {
            folder.mkdir(); // make folder
        }
    }

    // ---------- LOAD CUSTOMERS ----------
    // File line format: 1|Deepika
    public ArrayList<Customer> loadCustomers() {
        ArrayList<Customer> list = new ArrayList<>();
        try {
            File file = new File(customersFile);
            if (!file.exists()) return list; // first run, no file = empty list

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|"); // split by |
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                list.add(new Customer(id, name));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading customers.txt: " + e.getMessage());
        }
        return list;
    }

    // ---------- LOAD MENU ----------
    // File line format: 1|Tea|Drinks|10
    public ArrayList<MenuItem> loadMenu() {
        ArrayList<MenuItem> list = new ArrayList<>();
        try {
            File file = new File(menuFile);
            if (!file.exists()) return list;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String category = parts[2];
                int price = Integer.parseInt(parts[3]);
                list.add(new MenuItem(id, name, category, price));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading menu.txt: " + e.getMessage());
        }
        return list;
    }

    // ---------- LOAD ORDERS ----------
    // File line format: 1|1|1|3|10|COLLECTED
    public ArrayList<FoodOrder> loadOrders() {
        ArrayList<FoodOrder> list = new ArrayList<>();
        try {
            File file = new File(ordersFile);
            if (!file.exists()) return list;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");
                int id = Integer.parseInt(parts[0]);
                int custId = Integer.parseInt(parts[1]);
                int itemId = Integer.parseInt(parts[2]);
                int qty = Integer.parseInt(parts[3]);
                int price = Integer.parseInt(parts[4]);
                OrderStatus status = OrderStatus.valueOf(parts[5]);
                list.add(new FoodOrder(id, custId, itemId, qty, price, status));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading orders.txt: " + e.getMessage());
        }
        return list;
    }

    // ---------- SAVE CUSTOMERS ----------
    public void saveCustomers(ArrayList<Customer> list) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(customersFile));
            for (Customer c : list) {
                bw.write(c.getId() + "|" + c.getName());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving customers.txt: " + e.getMessage());
        }
    }

    // ---------- SAVE MENU ----------
    public void saveMenu(ArrayList<MenuItem> list) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(menuFile));
            for (MenuItem m : list) {
                bw.write(m.getId() + "|" + m.getName() + "|" + m.getCategory() + "|" + m.getUnitPriceRupees());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving menu.txt: " + e.getMessage());
        }
    }

    // ---------- SAVE ORDERS ----------
    public void saveOrders(ArrayList<FoodOrder> list) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ordersFile));
            for (FoodOrder o : list) {
                bw.write(o.getId() + "|" + o.getCustomerId() + "|" + o.getItemId() + "|" + o.getQuantity() + "|" + o.getUnitPriceRupees() + "|" + o.getStatus());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            System.out.println("Error saving orders.txt: " + e.getMessage());
        }
    }

    // ---------- SAVE REPORT ----------
    public void saveReport(String report) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(reportFile));
            bw.write(report);
            bw.close();
            System.out.println("Report saved to data/report.txt");
        } catch (Exception e) {
            System.out.println("Error saving report.txt: " + e.getMessage());
        }
    }

}
