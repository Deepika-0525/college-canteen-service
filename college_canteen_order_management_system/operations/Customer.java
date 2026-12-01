package college_canteen_order_management_system.operations;

public class Customer extends User {

	 public Customer(int id, String name) {
	        super(id, name);
	    }
	    @Override
	    public void showProfile() {
	        System.out.println("Customer | ID: " + getId() + " | Name: " + getName());
	    }
}
