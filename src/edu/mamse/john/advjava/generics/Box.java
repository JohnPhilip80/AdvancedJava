package edu.mamse.john.advjava.generics;

public class Box<T> {
	private T value;

	public Box(T value) {
		super();
		this.value = value;
	}
	// Display the value
    void display() {
        System.out.println("Value: " + value);
        System.out.println("Data Type: " + value.getClass().getSimpleName());
    }
	public T getValue() {
		return value;
	}
	public void setValue(T value) {
		this.value = value;
	}
    
}
