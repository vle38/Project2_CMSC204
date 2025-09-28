// Importing the utility library which is required to accomplish comparing orders. 
import java.util.Comparator;

// OrderComparator class which implements toe generic data type "Order". 
public class OrderComparator implements Comparator<Order> {

	// "compare" method which gathers two different Order objects as parameters to analyze both objects. 
	public int compare(Order order1, Order order2) {
		
		// If method checking if the deadline between two orders do not equate. 
		if(order1.getDeadlineMinute() != order2.getDeadlineMinute()) {
			// If true, the method will return an integer comparison of each order's deadline. 
			return Integer.compare(order1.getDeadlineMinute(), order2.getDeadlineMinute());
		}
		
		// Otherwise, the method will return the arrival time of each order through in integer comparison. 
		return Integer.compare(order1.getArrivalMinutes(), order2.getArrivalMinutes());
		
		
	}
	
	
	
	
}
