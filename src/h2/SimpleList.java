package h2;
import java.lang.Integer;


public class SimpleList {
	Node head;
	
	
	
	public SimpleList() {
		this.head = new Node(Integer.MIN_VALUE);
			}
	
	
	public Node getFirst() {
		return this.head.getNext();
	}
	
	
	public Node getLast() {
		if (this.head.getNext()== null) {
			return null;
		}  
		Node aktuell = this.head.getNext();
		while (aktuell.getNext() != null) {
			aktuell = aktuell.getNext();
			}
			return aktuell;
		}
	
	
	public void append(int newValue) {
		Node newNode = new Node(newValue);
		Node lastNode = this.head;
		
		while (lastNode.getNext()!= null) {
			lastNode = lastNode.getNext();
		}
		lastNode.setNext(newNode);	
	}

	
	public Node findFirst(int value) {
		Node aktuell = this.head.getNext();
		while (aktuell != null) {
			if(aktuell.getValue()== value) {
				return aktuell;
			}
			aktuell = aktuell.getNext();
		}
		return null;
	}
	
	
	public boolean insertAfter(int preValue, int newValue) {
		Node vorganger = findFirst(preValue);
		if (vorganger == null) {
			return false;
		}
		
		Node newNode = new Node(newValue);
		newNode.setNext(vorganger.getNext());
		vorganger.setNext(newNode);
		return true;
	}
	
	public boolean delete(int value) {
		Node aktuell = this.head;
		
		while(aktuell.getNext()!= null && aktuell.getNext().getValue()!= value) {
			aktuell = aktuell.getNext();
		}
		
		if ( aktuell.getNext()== null) {
			return false;
		}
		
		Node nodelosch= aktuell.getNext();
		aktuell.setNext(nodelosch.getNext());
		return true;
	}
	
	


 
}
