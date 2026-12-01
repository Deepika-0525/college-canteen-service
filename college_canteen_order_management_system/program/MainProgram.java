package college_canteen_order_management_system.program;

import java.util.Scanner;

import college_canteen_order_management_system.operations.CanteenService;
import college_canteen_order_management_system.operations.Customer;
import college_canteen_order_management_system.operations.FoodOrder;
import college_canteen_order_management_system.operations.MenuItem;
import college_canteen_order_management_system.operations.Staff;

public class MainProgram {
	private static Scanner sc = new Scanner(System.in);
    private static CanteenService service = new CanteenService();

    public static void main(String[] args) {
        // No try-catch needed now, FileManager handles errors inside
        service.loadAll();

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register customer");
            System.out.println("2. Staff menu");
            System.out.println("3. Customer menu");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int ch = readInt();

            if (ch == 1) registerCustomer();
            else if (ch == 2) showStaffMenu();
            else if (ch == 3) showCustomerMenu();
            else if (ch == 0) { System.out.println("Exiting..."); break; }
            else System.out.println("Invalid choice, try again.");
        }
    }

    // ---------- REGISTER ----------
    private static void registerCustomer() {
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        Customer c = service.registerCustomer(name);
        if (c == null) System.out.println("Invalid name.");
        else {
            System.out.println("Registered! Your Customer ID: " + c.getId());
            c.showProfile();
        }
    }

    // ---------- STAFF MENU ----------
    private static void showStaffMenu() {
        Staff staff = new Staff(0, "Canteen Staff");
        staff.showProfile();

        while (true) {
            System.out.println("\n--- STAFF MENU ---");
            System.out.println("1. Add menu item");
            System.out.println("2. View menu");
            System.out.println("3. View orders");
            System.out.println("4. Mark order ready");
            System.out.println("5. Mark order collected");
            System.out.println("6. View reports");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            int ch = readInt();

            if (ch == 1) {
                System.out.print("Food name: ");
                String name = sc.nextLine().trim();
                System.out.println("Category:");
                for (int i = 0; i < CanteenService.CATEGORIES.length; i++) {
                    System.out.println((i + 1) + ". " + CanteenService.CATEGORIES[i]);
                }
                System.out.print("Choice (1-3): ");
                int cat = readInt();
                System.out.print("Price (1-100000): ");
                int price = readInt();
                MenuItem m = service.addItem(name, cat, price);
                System.out.println(m == null ? "Invalid item details." : "Item added. ID: " + m.getId());
            }
            else if (ch == 2) service.viewMenu();
            else if (ch == 3) service.viewOrders();
            else if (ch == 4) {
                System.out.print("Order ID: ");
                System.out.println(service.updateStatus(readInt(), 1));
            }
            else if (ch == 5) {
                System.out.print("Order ID: ");
                System.out.println(service.updateStatus(readInt(), 2));
            }
            else if (ch == 6) {
                System.out.println(service.getReport());
                System.out.print("Save report? (y/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("y")) service.saveReport();
            }
            else if (ch == 0) break;
            else System.out.println("Invalid choice.");
        }
    }

    // ---------- CUSTOMER MENU ----------
    private static void showCustomerMenu() {
        System.out.print("Enter customer ID: ");
        int custId = readInt();
        Customer c = service.findCustomer(custId);
        if (c == null) {
            System.out.println("Customer not found. Register first.");
            return;
        }
        c.showProfile();

        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. View menu");
            System.out.println("2. Place order");
            System.out.println("3. View my orders");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            int ch = readInt();

            if (ch == 1) service.viewMenu();
            else if (ch == 2) {
                service.viewMenu();
                System.out.print("Item ID: ");
                int itemId = readInt();
                System.out.print("Quantity (1-100): ");
                int qty = readInt();
                FoodOrder o = service.placeOrder(custId, itemId, qty);
                if (o == null) System.out.println("Invalid item or quantity.");
                else System.out.println("Order " + o.getId() + " saved. Total: " + o.getTotalRupees() + " rupees. Status: " + o.getStatus());
            }
            else if (ch == 3) service.viewMyOrders(custId);
            else if (ch == 0) break;
            else System.out.println("Invalid choice.");
        }
    }

    // Helper: keeps asking until user types a number
    private static int readInt() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

}
