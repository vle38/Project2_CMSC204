import java.util.NoSuchElementException;


public class MyStack<T> implements StackADT<T> {

	// Generic data type array "data" which stores values of multiple different data types into its array.
	public T[] data;
	// Int variable "size" which stores the amount of elements the data array possesses.
	public int size;
	// Final int variable "DEFAULT_CAPACITY" initialized with 10, indicating the maximum default capacity for an array.
	public static final int DEFAULT_CAPACITY = 10;
	
	// Constructor method which allows a data array to be declared with a specific capacity through the "capacity" parameter. 
	public MyStack(int capacity) {
		
		// Instance variable "data" which stores a new specific array with a specified capacity. 
		this.data = (T[]) new Object[capacity];
		// Indicates no elements have been established in the data array yet. 
		size = -1;
		// this.size = 0;
		
	}
	
	// Default and overload constructor method allowing the compiler to infer different arguments of generic data types (Also present in the JUnit test cases in MyStackPublicTest).
	public MyStack() {
		
		// this.data = (T[]) new Object[DEFAULT_CAPACITY];
		// this.size = 0;
		
		// Have to set the DEFAULT_CAPACITY variable this way to satisfy the testStack() test case in the GFA Junit test class. 
		this(DEFAULT_CAPACITY);
		
	}
	
	@Override
	// "push" method which allows for an item to be added into a stack. 
	public void push(T item) {
		
		// If statement which checks if the generic data type parameter "item" is null/empty. 
		if(item == null) {
			// If true, the program will present an IllegalArgumentException to the user. 
			throw new IllegalArgumentException("Cannot push a null item");
		}
		
		// If statement which checks if the stack is empty. 
		if(isFull() == true) {
			// if true, the program will present an IllegalArgumentException to the user. 
			throw new IllegalArgumentException("Stack is full");
		}
		
		// Data is then pre-incremented to store the item into its next index. 
		data[++size] = item;
		
	}
	
	@Override
	// "pop" method which allows for an item to be removed from a stack. 
	public T pop() {
		
		// If statement that checks if the stack is empty. 
		if(isEmpty() == true) {
			// throw new IllegalStateException("Stack is empty");
			// If true, the program will present a NoSuchElementException to the user. 
			throw new NoSuchElementException("Stack is empty");
		}
		
		// The method will return an index being deleted in the data array. 
		return data[size--];
		
	}
	
	
	@Override
	// "peek" method which allows the user to examine the elements inside the stack. 
	public T peek() {
		
		// If statement which checks if the stack is empty. 
		if(isEmpty() == true) {
			// throw new IllegalStateException("Stack is empty");
			// If true, the program will present a NoSuchElementException to the user. 
			throw new NoSuchElementException("Stack is empty");
		}
		
		// The method will return the current state of the data array and its length. 
		return data[size];
		
	}
	
	
	@Override
	// Int method "size" which returns the length for a data array. 
	public int size() {
		return size + 1;
	}
	
	
	// @Override
	// Boolean method "isFull" which returns the boolean value and checks if the value of size equals the specific length for a data array.
	public boolean isFull() {
		return size == data.length - 1;
	}
	
	
	@Override
	// Boolean method "isEmpty" which returns if the length of a data array is less than zero, indicating the data array is empty.
	public boolean isEmpty() {
		return size == -1;
	}
	
	
	// Generic data type method "toArray" which assigns an specific data array to the generic data type array object. 
	public T[] toArray() {
		
		// Generic data type array object "array" which stores a data type array.
		T[] array = (T[]) new Object[size()];
		// For loop which increments through the array object.
		for(int i = 0; i < size(); i ++) {
			// Specific data array is initialized into the a specific index of the array object.
			array[i] = data[i];
		}
		
		// The array object is later returned.
		return array;
		
	}
	
	
}
