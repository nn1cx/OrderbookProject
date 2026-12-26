public class Order {

    private double price;
    private int volume;

    public Order() {
        this.price = 0.0;
        this.volume = 0;
    }

    public Order(int volume) throws IllegalArgumentException {
        if (volume < 0) {
            throw new IllegalArgumentException("Volume cannot be negative");
        }
        this.price = 0.0;
        this.volume = volume;
    }

    public Order(double price, int volume) {
        if (price < 0 || volume < 0) {
            throw new IllegalArgumentException("Price and Volume cannot be negative");
        }
        this.price = price;
        this.volume = volume;
    }

    public double getPrice() {
        return price;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        if (volume < 0) {
            throw new IllegalArgumentException("Volume cannot be negative");
        }
        this.volume = volume;
    }
}
