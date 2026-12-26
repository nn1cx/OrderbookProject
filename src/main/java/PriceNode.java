public class PriceNode {

    private double price;
    private PriceNode prev;
    private PriceNode next;

    public PriceNode(double price) throws IllegalArgumentException {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
        this.next = null;
        this.prev = null;
    }

    public double getPrice() {
        return price;
    }

    public void setNext(PriceNode next) {
        this.next = next;
    }

    public void setPrev(PriceNode prev) {
        this.prev = prev;
    }

    public PriceNode getNext() {
        return next;
    }

    public PriceNode getPrev() {
        return prev;
    }
}
