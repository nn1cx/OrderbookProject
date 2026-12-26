public class PriceLinkedList {

    private int size;
    private PriceNode head;
    private PriceNode tail;
    private double minimum;

    public PriceLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.minimum = Double.MAX_VALUE;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void add(PriceNode node) {

        if (this.isEmpty()) {
            this.head = node;
            this.tail = node;
            this.size++;
        }
        else {
            this.tail.setNext(node);
            node.setPrev(this.tail);
            this.tail = node;
            this.size++;
        }

        if (node.getPrice() < minimum) {
            minimum = node.getPrice();
        }
    }

    public void remove(PriceNode node) {
        if (this.size == 1) {
            this.clearPriceList();
        }
        else if (node == head) {
            this.head.getNext().setPrev(null);
            this.head = this.head.getNext();
            node.setPrev(null);
        }
        else if (node == tail) {
            this.tail.getPrev().setNext(null);
            this.tail = this.tail.getPrev();
            node.setPrev(null);
        }
        else {
            node.getPrev().setNext(node.getNext());
            node.getNext().setPrev(node.getPrev());
            node.setNext(null);
            node.setPrev(null);
        }
        this.size--;

        this.updateMinimum();
    }

    public PriceNode getHead() {
        return this.head;
    }

    public PriceNode getTail() {
        return this.tail;
    }

    public double getMinimum() {
        return this.minimum;
    }

    private void updateMinimum() {
        if (this.isEmpty()) {
            System.out.println("The list is empty");
            return;
        }

        this.minimum = Double.MAX_VALUE;
        PriceNode node = this.head;
        while (node != null) {
            if (node.getPrice() < minimum) {
                minimum = node.getPrice();
            }
            node = node.getNext();
        }
    }

    public void clearPriceList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void printList() {
        PriceNode currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.getPrice() + " ");
            currentNode = currentNode.getNext();
        }
    }
}
