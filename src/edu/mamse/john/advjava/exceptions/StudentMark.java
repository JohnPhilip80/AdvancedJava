package edu.mamse.john.advjava.exceptions;

public class StudentMark {
	private int mark;

	public StudentMark(int mark) {
		super();
		this.mark = mark;
	}
	
	public void checkMark() throws InvalidMarksException {
		if (mark < 0 || mark > 100) {
            throw new InvalidMarksException("Invalid marks! Marks must be between 0 and 100.");
        }
        System.out.println("Valid mark: " + mark);
        if (mark >= 50) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
	}
}
