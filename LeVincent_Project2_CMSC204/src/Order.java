
public class Order {

	// String variable "orderID" which contains the ID of an item being ordered. 
	public String orderID;
	// Int variable "arrivalInMinutes" containing the time which an order will arrive in minutes. 
	public int arrivalInMinutes;
	// Int variable "deadlineInMinutes" which contains the deadline of an item arriving in minutes. 
	public int deadlineInMinutes;
	
	// Constructor method which creates instance variables as methods to store the current item that is being ordered. 
	public Order(String orderID, int deadlineInMinutes) {
		
		// INstance variables "orderID" and "deadlineInMinutes" are initialized as the parameters of the constructor object, storing the information of the order ID and deadline for a specific item being ordered. 
		this.orderID = orderID;
		this.deadlineInMinutes = deadlineInMinutes;
		
	}
	
	// String method "getID" which returns the order's ID. 
	public String getId() {
		return orderID;
	}
	
	// Get method "getArrivalMinutes" which returns the arrival time of a specific order. 
	public int getArrivalMinutes() {
		return arrivalInMinutes;
	}
	
	// Set method "setArrivalMinutes" which gathers the specific order and establishes an arrival time for the order in minutes. 
	public void setArrivalMinutes(int minute) {
		this.arrivalInMinutes = minute;
	}
	
	// Get method "getDeadlineMinutes" which returns the deadline arrival time of a specific object in minutes.
	public int getDeadlineMinute() {
		return deadlineInMinutes;
	}
	
	// toString method which returns the elements of each order and its information to the user in the GUI class. 
	public String toString() {
		
		// String has to be set this way to satisfy JUnit tests. 
		return "Order{" + "id='" + orderID + "'\'" + ", arrival =" + arrivalInMinutes + ", deadline =" + deadlineInMinutes + "}";
		
	}
	
	
}
