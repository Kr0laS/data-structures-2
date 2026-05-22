/**
 * @param <T> The type of the satellite data of the elements in the dynamic-set.
 */
public class MyDynamicSet<T> {
	/*
     * You may add any fields that you wish to add.
     * Remember that the use of built-in Java classes is not allowed,
     * the only variables types you can use are: 
     * 	-	the given classes in the assignment
     * 	-	basic arrays
     * 	-	primitive variables
     */
	private ListLink<T> _head;
	private ListLink<T> _tail;

	/**
	 * The constructor should initiate an empty dynamic-set.
	 * @param N The maximum number of elements in the dynamic set at each time.
	 */
	public MyDynamicSet(int N) {
		this._head = null;
		this._tail = null;
	}
	
	public Element<T> search(int k) {
		ListLink<T> current = _head;

		while (current != null) {
			if (current.key() == k) {
				return current;
			}

			current = current.getNext();
		}

		return null;
	}
	
	public void insert(Element<T> x) {
		if (x == null) {
			return;
		}

		ListLink<T> link = new ListLink<T>(x);

		//take care of empty list
		if (_head == null) {
			_head = link;
			_tail = link;
			return;
		}

		if (link.key() < _head.key()) {
			link.setNext(_head);
			_head.setPrev(link);
			_head = link;
			return;
		}

		ListLink<T> current = _head;
		while (current.getNext() != null && current.getNext().key() < link.key()) {
			current = current.getNext();
		}

		ListLink<T> nextNode = current.getNext();
		link.setNext(nextNode);
		link.setPrev(current);
		current.setNext(link);

		if (nextNode != null) {
			nextNode.setPrev(link);
		} else {
			_tail = link;
		}
	}
	
	public void delete(Element<T> x) {
		if (x == null) {
			return;
		}

		ListLink<T> node = (ListLink<T>) x;

		if (node == _head && node == _tail) {
			_head = null;
			_tail = null;
		} else if (node == _head) {
			_head = _head.getNext();
			_head.setPrev(null);
		} else if (node == _tail) {
			_tail = _tail.getPrev();
			_tail.setNext(null);
		} else {
			ListLink<T> prev = node.getPrev();
			ListLink<T> next = node.getNext();

			prev.setNext(next);
			next.setPrev(prev);
		}

		node.setNext(null);
		node.setPrev(null);
	}
	
	public Element<T> minimum() {
		return this._head;
	}
	
	public Element<T> maximum() {
		return this._tail;
	}
	
	public Element<T> successor(Element<T> x) {
		if (x == null) {
			return null;
		}

		return ((ListLink<T>)x).getNext();
	}
	
	public Element<T> predecessor(Element<T> x) {
		if (x == null) {
			return null;
		}

		return ((ListLink<T>)x).getPrev();
	}
}
