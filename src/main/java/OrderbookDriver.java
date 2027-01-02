public class OrderbookDriver {

    public static void main(String[] args) {
        Orderbook ob = new Orderbook();

        ob.addLimitAskOrder(new Order(100.00, 5));
        ob.addLimitAskOrder(new Order(100.10, 10));

        ob.printOrderbook();

        ob.addLimitBidOrder(new Order(100.05, 8));
        ob.printOrderbook();

    }
}
