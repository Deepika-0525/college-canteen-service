package college_canteen_order_management_system.operations;

import java.util.ArrayList;
import java.util.HashSet;

public class CanteenService {
	
	// Categories - fixed, so we use Array
    public static final String[] CATEGORIES = {"Snacks", "Meals", "Drinks"};

    // Lists to store all records
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<MenuItem> menuItems = new ArrayList<>();
    private ArrayList<FoodOrder> orders = new ArrayList<>();

    // Helper object to talk to files
    private FileManager fm = new FileManager();

    // Called once when program starts
    public void loadAll() {
        fm.createDataFolder();
        customers = fm.loadCustomers();
        menuItems = fm.loadMenu();
        orders = fm.loadOrders();
    }

    // ---------- FIND BY ID (simple loop) ----------
    public Customer findCustomer(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) return c;
        }
        return null; // not found
    }

    public MenuItem findItem(int id) {
        for (MenuItem m : menuItems) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public FoodOrder findOrder(int id) {
        for (FoodOrder o : orders) {
            if (o.getId() == id) return o;
        }
        return null;
    }

    // ---------- NEXT ID = largest ID + 1 ----------
    private int nextCustomerId() {
        int max = 0;
        for (Customer c : customers) {
            if (c.getId() > max) max = c.getId();
        }
        return max + 1;
    }

    private int nextItemId() {
        int max = 0;
        for (MenuItem m : menuItems) {
            if (m.getId() > max) max = m.getId();
        }
        return max + 1;
    }

    private int nextOrderId() {
        int max = 0;
        for (FoodOrder o : orders) {
            if (o.getId() > max) max = o.getId();
        }
        return max + 1;
    }

    // ---------- 1. REGISTER CUSTOMER ----------
    public Customer registerCustomer(String name) {
        // Validation: name cannot be empty or contain |
        if (name == null || name.trim().isEmpty() || name.contains("|")) {
            return null;
        }
        Customer c = new Customer(nextCustomerId(), name.trim());
        customers.add(c);
        fm.saveCustomers(customers); // save after adding
        return c;
    }

    // ---------- 2. ADD MENU ITEM ----------
    public MenuItem addItem(String name, int catChoice, int price) {
        // Validation
        if (name == null || name.trim().isEmpty() || name.contains("|")) return null;
        if (catChoice < 1 || catChoice > 3) return null; // only 3 categories
        if (price < 1 || price > 100000) return null; // price rule

        String category = CATEGORIES[catChoice - 1]; // 1 -> Snacks, 2 -> Meals, 3 -> Drinks
        MenuItem m = new MenuItem(nextItemId(), name.trim(), category, price);
        menuItems.add(m);
        fm.saveMenu(menuItems);
        return m;
    }

    // ---------- 3. VIEW MENU ----------
    public void viewMenu() {
        if (menuItems.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (MenuItem m : menuItems) {
            m.showDetails();
        }
    }

    // ---------- 4. VIEW ALL ORDERS (for Staff) ----------
    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (FoodOrder o : orders) {
            printOrder(o);
        }
    }

    // ---------- 5. VIEW MY ORDERS (for Customer) ----------
    public void viewMyOrders(int custId) {
        boolean found = false;
        for (FoodOrder o : orders) {
            if (o.getCustomerId() == custId) {
                printOrder(o);
                found = true;
            }
        }
        if (!found) System.out.println("No records found.");
    }

    // Helper to print one order in nice format
    private void printOrder(FoodOrder o) {
        MenuItem m = findItem(o.getItemId());
        String itemName = (m == null) ? "Unknown" : m.getName();
        System.out.println(o.getId() + " | " + itemName + " | Quantity " + o.getQuantity()
                + " | Total " + o.getTotalRupees() + " | " + o.getStatus());
    }

    // ---------- 6. PLACE ORDER ----------
    public FoodOrder placeOrder(int custId, int itemId, int qty) {
        MenuItem m = findItem(itemId);
        if (m == null) return null; // item not found
        if (qty < 1 || qty > 100) return null; // quantity rule

        // Copy price from menu into order, so price never changes later
        FoodOrder o = new FoodOrder(nextOrderId(), custId, itemId, qty, m.getUnitPriceRupees(), OrderStatus.PENDING);
        orders.add(o);
        fm.saveOrders(orders);
        return o;
    }

    // ---------- 7. CHANGE ORDER STATUS ----------
    // action 1 = make READY, 2 = make COLLECTED
    public String updateStatus(int orderId, int action) {
        FoodOrder o = findOrder(orderId);
        if (o == null) return "Order not found.";

        boolean ok = false;
        if (action == 1) ok = o.markReady();       // PENDING -> READY only
        else if (action == 2) ok = o.markCollected(); // READY -> COLLECTED only

        if (!ok) return "Invalid transition. Current status: " + o.getStatus();

        fm.saveOrders(orders);
        return "Order status saved: " + o.getStatus();
    }

    // ---------- 8. REPORT ----------
    public String getReport() {
        int pending = 0, ready = 0, collected = 0;
        long collectedValue = 0;

        // HashSet counts each customer only once, even if they ordered many times
        HashSet<Integer> distinctCustomers = new HashSet<>();

        for (FoodOrder o : orders) {
            distinctCustomers.add(o.getCustomerId());
            if (o.getStatus() == OrderStatus.PENDING) pending++;
            else if (o.getStatus() == OrderStatus.READY) ready++;
            else {
                collected++;
                collectedValue = collectedValue + o.getTotalRupees();
            }
        }

        return "Total orders: " + orders.size()
                + "\nPENDING: " + pending
                + "\nREADY: " + ready
                + "\nCOLLECTED: " + collected
                + "\nCollected order value: " + collectedValue + " rupees"
                + "\nDistinct ordering customers: " + distinctCustomers.size();
    }

    public void saveReport() {
        fm.saveReport(getReport());
    }

}
