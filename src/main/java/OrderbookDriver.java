public class OrderbookDriver {

    public static void main(String[] args) {
        Orderbook ob = new Orderbook();

        ob.addLimitBidOrder(new Order(90.31, 30));


        ob.addLimitBidOrder(new Order(100.14, 46));


        ob.addLimitAskOrder(new Order(93.31, 12));

        ob.addLimitAskOrder(new Order(93.31, 8));
        ob.printOrderbook();


        ob.addLimitAskOrder(new Order(90.31, 25));
        ob.printOrderbook();


        ob.addLimitBidOrder(new Order(93.31, 20));
        ob.printOrderbook();
        ob.clearOrderBook();
        ob.printOrderbook();

    }
}
