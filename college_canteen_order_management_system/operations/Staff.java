package college_canteen_order_management_system.operations;

public class Staff extends User {

	public Staff(int id, String name) {
        super(id, name);
    }
    @Override
    public void showProfile() {
        System.out.println("Staff | ID: " + getId() + " | Name: " + getName());
    }
}