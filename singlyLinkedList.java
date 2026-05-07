package com.java.Training1.LinkedList;

//creating a singly linked list operations
public class singlyLinkedList {
	private Node Head; //this is the head node pointer which will points to the 1st node
	
	//function to insert new node at the beginning of linked list
	public void InsertAtBeginning(int Data) {
		Node NewNode = new Node(Data); //allocate memory for new node
		NewNode.next = Head; //assign the address of head in the next node
		Head = NewNode; //point the head node pointer to the new node
	}
	
	//funcn to point new node at the end of linked list
	public void InsertAtEnd(int Data) {
		Node NewNode = new Node(Data);  //allocate memory for new node
		if (Head == null) {   //check whether the linkedlist is empty or not
			Head = NewNode;  //if empty,point head node pointer to new node
			return; //exit the function
		}
		//if the list isnt empty
		Node DummyNode = Head; //take a dummmy node pointer for iteration
		while(DummyNode.next != null) { //iterate until it reach to the end of new linked list
			DummyNode = DummyNode.next; //iteration statement 
		}
		//once dummynode reached to end
		DummyNode.next = NewNode; //Assign the address of new node to the next of last node 
	}
	//function to display linked list
	public void DisplayList() {
		if(Head == null) { //check whether head is null or not
			System.out.println("linked list empty."); //if null, the linked list is empty
			return; //exit function
		}
		//if linked list is not empty
			Node DummyNode = Head; //take a dummynode pointer for iteration
			while(DummyNode != null) { //iterate until u found no data
				System.out.print(DummyNode.data+"-->"); //print the values 1st
				DummyNode = DummyNode.next; //then go for the next node
			}
			System.out.println("NULL"); //print null at the end to indicate the last node.
	}

		//function to insert node at any position
		public void InsertAtPosition(int Data,int Position) {
			if(Head == null) { //check whether head is null or not
				System.out.println("linked list empty."); //if null, the linked list is empty
				return; //exit function
		}
			if(Position < 1) {
				System.out.println("Position must be greater than 1");
				return;
				}
			Node NewNode = new Node(Data);
			Node DummyNode = Head;
			if(Position == 1) {
				NewNode.next = Head;
				Head = NewNode;
				return;
			}
			for(int i = 1; i<Position-1 && DummyNode !=null; ++i) {
				DummyNode = DummyNode.next;
			}
			if(DummyNode == null) {
				System.out.println("Position out of range.");
				return;
			}
			NewNode.next = DummyNode.next;
			DummyNode.next = NewNode;
			}
		//funcn to delete node by position
		public void DeleteAtPosition(int Position) {
			if(Head == null) { //check whether head is null or not
				System.out.println("linked list empty."); //if null, the linked list is empty
				return; 
			
		}
			if(Position < 1) {
				System.out.println("Position must be greater than 1");
				return;
				}
			if(Position == 1) {
				Head = Head.next;
				return;
}
			Node DummyNode = Head;
			for(int i = 1; i<Position-1 && DummyNode !=null; ++i) {
				DummyNode = DummyNode.next;
			}
			if(DummyNode == null || DummyNode.next == null) {
				System.out.println("Position out of range.");
				return;
			}
			DummyNode.next = DummyNode.next.next;
		}
		//funcn to delete node by value
				public void DeleteByValue(int Data) {
					if(Head == null) { //check whether head is null or not
						System.out.println("linked list empty."); //if null, the linked list is empty
						return; 
					
				}
					if(Head.data == Data) {
						Head = Head.next;
						return;
						}
					
					Node DummyNode = Head;
					while(DummyNode.next != null && DummyNode.next.data!= Data) {
						DummyNode = DummyNode.next;
					}
					if(DummyNode == null || DummyNode.next == null) {
						System.out.println("Value not found");
						return;
					}
					DummyNode.next = DummyNode.next.next;
				}
		}