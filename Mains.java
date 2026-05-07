package com.java.Training1.LinkedList;

public class Mains {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		singlyLinkedList List = new singlyLinkedList();
		List.InsertAtEnd(20);
		List.InsertAtEnd(30);
		List.InsertAtEnd(100);
		List.InsertAtEnd(50);
		List.InsertAtBeginning(10);
		List.InsertAtPosition(100,2);
		List.DeleteByValue(30);
		List.DisplayList();
		

	}

}
