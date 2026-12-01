import java.util.*;
//this be a basic node class. it is the basis for many different things like: - Stacks
//																			  - Linked Lists
//																			  - Doubly Linked Lists
//																			  - I think both Priority and normal Queues
public class Node {
	private Integer value;//value in the linked list
	private Node ptr;//Not recursion somehow. I don't get it either and I don't remember brocode's explanation
	public Node(Integer value) {//IDK y I did this but empty constructor yay
		this.value = value;
		ptr = null;
	}
	public Node(Integer value, Node ptr) {//normal constructor
		this.value = value;
		this.ptr = ptr;
	}
	public void setValue(Integer value){//sets the value to the new value
		this.value = value;
	}
	public Node setNext(Node x) {//fuck this man
		Node temp = ptr;
		ptr = x;
		return temp;
	}
	public Integer get() {
		return value;
	}
	public Node next() {
		return ptr;
	}
	public String toString() {
		if(ptr==null) {
			return value+" -> "+null;
		}
		return value+" -> "+ptr.get();
	}
}
