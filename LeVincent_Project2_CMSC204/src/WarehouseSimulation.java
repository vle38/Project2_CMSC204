// import java.util.Comparator;

public class WarehouseSimulation implements SimulationInterface {
	
	// Object generic type variables which contain information that will be inserted into the orders object array. 
	// queue is what will be added into the orders array.
	public MyPriorityQueue<Order> queue;
	// returns is what is presented to the user, applied by using a stackADT storing all the elements being stored in the orders array. 
	public MyStack<Order> returns;
	// Declared object array "orders" which stores all the items that are being ordered in an array (presented in the Warehouse GUI). 
	public Order[] orders;
	// Integer variable index which gathers the index of the orders array that will be checked by the methods in the class. 
	public int index;
	// Integer variable "totalLate" which gathers the amount of items from the orders array that have been late. 
	public int totalLate;
	// Integer variable "totalShipped" which gathers the amount of items from the orders array that were shipped.
	public int totalShipped;
	// Integer variable "totalArrived" which gathers the amount of items from the orders array that have arrived after shipping. 
	public int totalArrived;
	// Integer variable "currentMinute" which presents the current time in minutes that each action has occurred. 
	public int currentMinute;
	
	// Constructor method which creates instance variables to modify a specific queue and stack carrying the generic data type "Order" to be stored in the orders array.
	public WarehouseSimulation(Order[] orders) {
		
		// If statement which checks if all elements inside the object array "order" is null. 
		if(orders == null) {
			// If true, an illegal argument exception will be presented to the user (This is also required by the JUnit test in OrderComparatorPublicTest). 
			throw new IllegalArgumentException("Orders array can't be null.");
		}
		
		// Several instance variables made which gathers and collects the information of the current orders array for the current warehouse simulation being executed in the GUI (After every load sample).
		this.orders = orders;
		this.queue = new MyPriorityQueue<>(orders.length, new OrderComparator());
		this.returns = new MyStack<>(orders.length);
		this.index = 0;
		this.totalLate = 0;
		this.totalShipped = 0;
		this.totalArrived = 0;
		this.currentMinute = 0;
		
	}
	
	// "tick()" method which simulates the process of orders in the warehouse GUI as each minute goes by. 
	public void tick() {
		
		// If statement which checks if the current index is less than the length of indexes in the orders array. 
		if(index < orders.length) {
			// If true, an object from the Order class "newOrder" stores the current value of an item being stored inside of the indicated index in the orders array. 
			Order newOrder = orders[index];
			// "newOrder" object calls and executes the function "setArrivalminutes" gathering the time which the item will arrive. 
			newOrder.setArrivalMinutes(currentMinute);
			// The order object will be released and queued if the program has reached the correct time in minutes. 
			queue.enqueue(newOrder);
			// The values for index and totalArrived are incremented by one. 
			index++;
			totalArrived++;
		}
		
		// If statement which checks if "queue" isn't empty. 
		if(queue.isEmpty() == false) {
			// If the statement is valid, then the item which will be shipped (stored in "shipping"), will be dequeued by executing the dequeued method. 
			Order shipping = queue.dequeue();
			// totalShipped will be incremented by one. 
			totalShipped++;
			
			// If statement which checks if the time in minutes is greater than the deadline of the item being shipped.
			if(currentMinute > shipping.getDeadlineMinute()) {
				// If true, the item will be pushed from the orders array and deemed as a late shipped item. 
				returns.push(shipping);
				// totalLate is incremented by one. 
				totalLate++;
			}
		}
		
		// currentMinute increments by one, simulating time is progressing. 
		currentMinute++;
		
	}
	
	// Boolean method "isFinished" which checks if the current index of releasing orders/items is greater than the length of the orders array and if the queue is empty. 
	public boolean isFinished() {
		return index >= orders.length && queue.isEmpty();
	}
	
	// get method "getCurrentMinute" which returns the current time in minutes. 
	public int getCurrentMinute() {
		return currentMinute;
	}
	
	// Get method "getTotalShipped" which returns the total amount of items that are shipped. 
	public int getTotalShipped() {
		return totalShipped;
	}
	
	// Get method "getTotalArrived" which returns the amount of items that have arrived after shipping. 
	public int getTotalArrived() {
		return totalArrived;
	}
	
	// Get method "getTotalLate" which returns the amount of items that have arrived later than the deadline. 
	public int getTotalLate() {
		return totalLate;
	}
	
	
	
	
}
