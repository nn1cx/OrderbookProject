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

            int currentIndex = 0;
            PriceNode currentNode = this.head;

            while (currentIndex < this.size && node.getPrice() < currentNode.getPrice() && currentNode != node) {
                currentNode = currentNode.getNext();
                currentIndex++;
            }

            if (currentIndex == 0) {
                this.head.setPrev(node);
                node.setNext(this.head);
                this.head = node;
            }
            else if (currentIndex == this.size) {
                this.tail.setNext(node);
                node.setPrev(this.tail);
                this.tail = node;
            }
            else {
                PriceNode prevNode = currentNode.getPrev();

                prevNode.setNext(node);
                node.setPrev(prevNode);

                currentNode.setPrev(node);
                node.setNext(currentNode);
            }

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
            node.setNext(null);
            this.size--;
        }
        else if (node == tail) {
            this.tail.getPrev().setNext(null);
            this.tail = this.tail.getPrev();
            node.setPrev(null);
            this.size--;
        }
        else {
            node.getPrev().setNext(node.getNext());
            node.getNext().setPrev(node.getPrev());
            node.setNext(null);
            node.setPrev(null);
            this.size--;
        }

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
        this.minimum = Double.MAX_VALUE;
    }

    public void printListFromHead() {
        PriceNode currentNode = head;

        while (currentNode != null) {
            System.out.println(currentNode.getPrice());
            currentNode = currentNode.getNext();
        }
    }

    public void printListFromTail() {
        PriceNode currentNode = tail;

        while (currentNode != null) {
            System.out.println(currentNode.getPrice());
            currentNode = currentNode.getPrev();
        }
    }
}
