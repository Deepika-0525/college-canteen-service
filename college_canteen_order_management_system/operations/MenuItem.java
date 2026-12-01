package college_canteen_order_management_system.operations;

public class MenuItem {

	private int id;
    private String name;
    private String category;
    private int unitPriceRupees;

    public MenuItem(int id, String name, String category, int unitPriceRupees) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.unitPriceRupees = unitPriceRupees;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getUnitPriceRupees() { return unitPriceRupees; }

    public void showDetails() {
        System.out.println(id + " | " + name + " | " + category + " | " + unitPriceRupees + " rupees");
    }
}
