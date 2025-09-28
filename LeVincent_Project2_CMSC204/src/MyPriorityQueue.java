// Importing the utility library which is required to accomplish comparing orders. 
import java.util.Comparator;
// Required for the JUnit test cases in MyPriorityQueuePublicTest
import java.util.NoSuchElementException;


public class MyPriorityQueue<T> implements PriorityQueueADT<T> {

	// Generic data type array "data" which stores values of multiple different data types into its array. 
	public T[] data;
	// Int variable "size" which stores the amount of elements the data array possesses. 
	public int size;
	// "comparator" variable which utilizes comparison logic to analyze all values of different data types. 
	public Comparator<T> comparator;
	
	// Default capacity variable must be static due to the JUnit test case being executed as a static variable and method. 
	public static final int DEFAULT_CAPACITY = 10;
	
	// Constructor method which creates instance variables for specific specific generic data type arrays using the parameters "capacity" and "comparator". 
	public MyPriorityQueue(int capacity, Comparator<T> comparator) {
		
		// Instance variable "data" which stores a new object in the generic data type array and its capacity (The parameter). 
		this.data = (T[]) new Object[capacity];
		// Size of the data array initially set as zero. 
		this.size = 0;
		// Comparator logic stored within the comparator instance variable. 
		this.comparator = comparator;
		
	}
	
	// Overload constructor method which allows for the compiler to infer different type arguments of generic data types with a default capacity (Also used in the JUnit test cases).
	public MyPriorityQueue(Comparator<T> comparator) {
		this(DEFAULT_CAPACITY, comparator);
	}
	
	
	// Method requires an override, also a method declared in MyPriorityQueue class to be implemented in PrioerityQueueADT.
	@Override
	// "enqueue" method which which queues an item into the generic data type data array. 
	public void enqueue(T item) {
		
		// Integer variable "i" which is initialized as the current value of "size" subtracted by one, to store the current index value for the data array.
		int i = size - 1;
		
		// If statement which checks if the queue from the stackADT is full. 
		if(isFull() == true) {
			// If true, the program will present an IllegalStateException to the user. 
			throw new IllegalStateException("PriorityQueue is full");
		}
		
		// While loop which checks if the current value of "i" is greater than or equal to zero and the comparator variable when executing the compare logic function is less than zero. 
		while(i >= 0 && comparator.compare(item, data[i]) < 0) {
			// As the statement is true, the next value of the data array's index is set as the current value of data's element (data[i]).
			data[i + 1] = data[i];
			// The index value is decremented by one. 
			i--;
		}
		
		// The Generic data type value of item is assigned into the next index value of the data array.
		data[i + 1] = item;
		// The index length is incremented by one, increasing the length of the data array.
		size++;
		
	}
	
	
	@Override
	// "dequeue" method which dequeues an item from the generic data type data array.
	public T dequeue() {
		
		// If statement which checks if the queue from the stackADT is full.
		if(isEmpty() == true) {
			// throw new IllegalStateException("Priority queue is full");
			// If true, the program will present a NoSuchElementException to the user. 
			throw new NoSuchElementException("Priority queue is empty");
		}
		
		// Generic data type object "itemInArray" initialized to gather the item stored in the first index of the data array. 
		T itemInArray = data[0];
		
		// For loop which increments through the value of size (length of the data array). 
		for(int i = 1; i < size; i++) {
			// While looping through the data array, the current value is assigned to the previous index of the data array, replacing the previous item as a specific item gets removed. 
			data[i - 1] = data[i];
		}
		
		// The length of data array decrements by one. 
		size--;
		// The item stored in the itemInArray object is returned. 
		return itemInArray;
		
		// return data[--size];
		
	}
	
	@Override
	// Generic data type method "peek" which allows for the user to look through an specific element of the data array.
	public T peek() {
		
		// If state which checks if the queue from stackADT is empty.
		if(isEmpty() == true) {
			// throw new IllegalStateException("Priority queue is full");
			// If true, a NoSuchElementException will be presented to the user. 
			throw new NoSuchElementException("Priority queue is empty");
		}
		
		// The current value in the first index of data array is returned. 
		return data[0];
		
	}
	
	@Override
	// Int method "size" which returns the length of a data array. 
	public int size() {
		return size;
	}
	
	@Override
	// Boolean method "isEmpty" which checks if the value of size equals to zero. 
	public boolean isEmpty() {
		return size == 0;
	}
	
	// Override
	// Boolean method "isFull" which checks if the the value of size has any length greater than zero (equal to the current status of the data array's length). 
	public boolean isFull() {
		return size == data.length;
	}
	
	
	// Generic data type method "toArray" which assigns an specific data array to the generic data type array object. 
	public T[] toArray() {
		
		// Generic data type array object "array" which stores a data type array. 
		T[] array = (T[]) new Object[size];
		// For loop which increments through the array object. 
		for(int i = 0; i < size; i ++) {
			// Specific data array is initialized into the a specific index of the array object. 
			array[i] = data[i];
		}
		
		// The array object is later returned. 
		return array;
		
	}

	
}
