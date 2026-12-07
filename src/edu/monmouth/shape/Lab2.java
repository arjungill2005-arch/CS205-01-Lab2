package edu.monmouth.shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.*;

public class Lab2 {

	public static void main(String[] args) {
		// verify 1 cmd line arg is present
		if (args.length != 1) {
			System.err.println("Error: One command line argument is required");
			System.exit(-1);
		}
		
		// redirect stdout & stderr to smd line arg
		try {
			PrintStream output = new PrintStream(new File(args[0]));
			System.setOut(output);
			System.setErr(output);
		} catch (FileNotFoundException fnfe) {
			System.err.println("Error: File not found: " + fnfe.getMessage());
		}
		
		Circle c1 = new Circle("c1", 100);
		Circle c2 = new Circle("c2", 2);
		Circle c3 = new Circle("c3", 30);
		Circle c4 = new Circle("c4", 408);
		Circle c5 = new Circle("c5", 5);
		Circle c6 = new Circle("c3", 5);
		Circle c7 = new Circle("c4", 8);
		Rectangle r1 = new Rectangle("r1", 10, 12);
		Rectangle r3 = new Rectangle("r3", 3, 3);
		Rectangle r4 = new Rectangle("r4", 4, 32);
		Rectangle r5 = new Rectangle("r5", 5, 1); 
		Rectangle r0 = new Rectangle("r0", 10, 12);
		Rectangle r2 = new Rectangle("r2", 2, 20);

		System.out.println("----Circle----");
		// create List that houses Circle objects - 4
		List<Circle> circleList = new LinkedList<>();
		// insert Circle objects into List - 5
		circleList.add(c1);
		circleList.add(c2);
		circleList.add(c3);
		circleList.add(c4);
		circleList.add(c5);
		circleList.add(c6);
		circleList.add(c7);
		// iterate thru List 3 ways
		// for loop
		System.out.println("1. Enhanced for loop");
		for (Circle c : circleList) {
			System.out.println(c);
		}

		System.out.println("2. Iterator hasNext() + while loop");
		Iterator<Circle> iterator = circleList.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}

		System.out.println("3. LinkedList for loop");
		for (int i = 0; i < circleList.size(); i++) {
			System.out.println(circleList.get(i));
		}
		// sort List
		Collections.sort(circleList);
		// iterate thru List verifying Circle objects are in ascending order
		System.out.println("Sorted Circle List");
		for (Circle c : circleList) {
			System.out.println(c);
		}

		System.out.println("\n ----Rectangle----");

		// create List that houses Rectangle objects
		List<Rectangle> rectangleList = new LinkedList<>();
		// insert Rectangle objects into List
		rectangleList.add(r1);
		rectangleList.add(r3);
		rectangleList.add(r4);
		rectangleList.add(r5);
		rectangleList.add(r0);
		rectangleList.add(r2);
		// iterate thru List 3 ways
		System.out.println("1. Enhanced for loop");
		for (Rectangle r : rectangleList) {
			System.out.println(r);
		}
		System.out.println("2. Iterator hasNext() + while loop");
		Iterator<Rectangle> rectangleIterator = rectangleList.iterator();
		while(rectangleIterator.hasNext()) {
			System.out.println(rectangleIterator.next());
		}
		System.out.println("3. LinkedList for loop");
		for (int i = 0; i < rectangleList.size(); i++) {
			System.out.println(rectangleList.get(i));
		}

		// sort List
		Collections.shuffle(rectangleList);
		// iterate thru List verifying Rectangle objects are in ascending order
			System.out.println("Sorted Rectangle List");
		for (Rectangle r : rectangleList) {
			System.out.println(r);
		}
				
		Circle findThisCircle = new Circle("cx", 98);
		Rectangle findThisRectangle = new Rectangle("r4", 4, 4);
		
		// using binary search algo, search their respective Lists
		// for circle
		int result = Collections.binarySearch(circleList, findThisCircle);
		if (result >= 0) {
			System.out.println("Circle found");
		} else {
			System.out.println("Circle not found");
		}

		// rectangle
		result = Collections.binarySearch(rectangleList, findThisRectangle);
		if (result >= 0) {
			System.out.println("Rectangle found");
		} else {
			System.out.println("Rectangle not found");
		}
		// print out if they are found
	}

}
