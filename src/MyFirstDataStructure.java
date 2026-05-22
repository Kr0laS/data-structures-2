/**
 * @param <T> The type of the satellite data of the elements in the data structure.
 */
public class MyFirstDataStructure<T> {
	/*
     * You may add any fields that you wish to add.
     * Remember that the use of built-in Java classes is not allowed,
     * the only variables types you can use are:
     * 	-	the given classes in the assignment
     * 	-	basic arrays
     * 	-	primitive variables
     */
	private final MyAVLTree<Element<T>> _tree;
	private ListLink<T> _head;
	private ListLink<T> _tail;
	private TreeNode<Element<T>> _maxNode;

	/***
     * This function is the Init function.
	 * @param N The maximum number of elements in the data structure at each time.
     */
	public MyFirstDataStructure(int N) {
		this._tree = new MyAVLTree<Element<T>>();
		this._head = null;
		this._tail = null;
		this._maxNode = null;
	}
	
	public void insert(Element<T> x) {
		if (x == null) {
			return;
		}

		ListLink<T> link = new ListLink<T>(x.key(), x.satelliteData());

		if (this._head == null) {
			this._head = link;
			this._tail = link;

		} else {

			this._tail.setNext(link);
			link.setPrev(this._tail);
			this._tail = link;
		}

		TreeNode<Element<T>> newTreeNode = new TreeNode<Element<T>>(x.key(), link);

		this._tree.insert(newTreeNode);

		if (this._maxNode == null) {
			if(x.key() > this._maxNode.key())
				this._maxNode = newTreeNode;
		}
	}
	
	public void findAndRemove(int k) {
		TreeNode<Element<T>> treeNode = this._tree.search(k);
		if (treeNode == null) {
			return;
		}

		ListLink<T> listNode = (ListLink<T>) treeNode.satelliteData();

		if (listNode == this._head && listNode == this._tail) {
			this._head = null;
			this._tail = null;

		} else if (listNode == this._tail) {
			this._tail = this._tail.getPrev();
			this._tail.setNext(null);

		} else if (listNode == this._head) {
			this._head = this._head.getNext();
			this._head.setPrev(null);

		} else {

			ListLink<T> prev = listNode.getPrev();
			ListLink<T> next = listNode.getNext();

			prev.setNext(next);
			next.setPrev(prev);
		}

		listNode.setNext(null);
		listNode.setPrev(null);

		this._tree.delete(treeNode);

		if (this._maxNode == treeNode) {
			TreeNode<Element<T>> cur = this._tree.root();
			if (cur == null) {
				this._maxNode = null;
			} else {
				//bst the maximum node is right
				while (cur.getRight() != null) {
					cur = cur.getRight();
				}
				this._maxNode = cur;
			}
		}
	}

	public Element<T> maximum() {
		if (this._maxNode == null)
		{
			return null;
		}

		return this._maxNode.satelliteData();
	}

	public Element<T> first() {
		return this._head;
	}

	public Element<T> last() {
		return this._tail;
	}

}
