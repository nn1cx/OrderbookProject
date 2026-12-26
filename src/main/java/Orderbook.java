import java.util.*;

public class Orderbook {

    HashMap<Double, PriceNode> askMap;
    HashMap<Double, Integer> ask;
    PriceLinkedList askList;
    private int askVolume;

    HashMap<Double, PriceNode> bidMap;
    HashMap<Double, Integer> bid;
    PriceLinkedList bidList;
    int bidVolume;

    public Orderbook() {
        askMap = new HashMap<>();
        ask = new HashMap<>();
        askList = new PriceLinkedList();
        askVolume = 0;

        bidMap = new HashMap<>();
        bid = new HashMap<>();
        bidList = new PriceLinkedList();
        bidVolume = 0;
    }

    public int getAskVolume() {
        return askVolume;
    }

    public int getBidVolume() {
        return bidVolume;
    }

    public void addLimitAskOrder(Order order) {
        if (bidMap.isEmpty() || !bidMap.containsKey(order.getPrice())) {

            System.out.println("There are no bids available at price $" +  order.getPrice() + ".");
            System.out.println("Your order will be placed in the order book.\n");
            if (ask.containsKey(order.getPrice())) {
                ask.put(order.getPrice(), ask.get(order.getPrice()) + order.getVolume());
            }
            else {
                ask.put(order.getPrice(), order.getVolume());

                PriceNode priceNode = new PriceNode(order.getPrice());
                askMap.put(order.getPrice(), priceNode);
                askList.add(priceNode);
            }
            askVolume += order.getVolume();
        }
        else if (bid.get(order.getPrice()) < order.getVolume()) {
            int quantityFilled = bid.get(order.getPrice());
            bidVolume -= quantityFilled;

            bid.remove(order.getPrice());
            PriceNode nodeToRemove = bidMap.get(order.getPrice());
            bidMap.remove(order.getPrice());
            bidList.remove(nodeToRemove);
            System.out.println("Fulfilled LimitAsk " + quantityFilled + "/" + order.getVolume() + " units @ $" + order.getPrice() + ".\n");

            ask.put(order.getPrice(), order.getVolume() - quantityFilled);
            askVolume += order.getVolume() - quantityFilled;

            PriceNode priceNode = new PriceNode(order.getPrice());
            askMap.put(order.getPrice(), priceNode);
            askList.add(priceNode);
        }
        else {
            bid.put(order.getPrice(), bid.get(order.getPrice()) - order.getVolume());
            bidVolume -= order.getVolume();
            System.out.println("Fulfilled LimistAsk " + order.getVolume() + "/" +  order.getVolume() + " units @ $" + order.getPrice() + ".\n");
        }
    }

    public void addLimitBidOrder(Order order) {
        if (ask.isEmpty() || !askMap.containsKey(order.getPrice())) {

            System.out.println("There are no asks available at price $" +  order.getPrice() + ".");
            System.out.println("Your order will be placed in the order book.\n");

            if (bid.containsKey(order.getPrice())) {
                bid.put(order.getPrice(), bid.get(order.getPrice()) + order.getVolume());
            }
            else {
                bid.put(order.getPrice(), order.getVolume());

                PriceNode priceNode = new PriceNode(order.getPrice());
                bidMap.put(order.getPrice(), priceNode);
                bidList.add(priceNode);
            }
            bidVolume += order.getVolume();
        }
        else if (ask.get(order.getPrice()) < order.getVolume()) {
            int quantityFilled = ask.get(order.getPrice());
            askVolume -= quantityFilled;

            ask.remove(order.getPrice());
            PriceNode nodeToRemove = askMap.get(order.getPrice());
            askMap.remove(order.getPrice());
            askList.remove(nodeToRemove);
            System.out.println("Fulfilled LimitBuy " + quantityFilled + "/" + order.getVolume() + " units @ $" + order.getPrice() + ".\n");

            bid.put(order.getPrice(), order.getVolume() - quantityFilled);
            bidVolume += order.getVolume() - quantityFilled;

            PriceNode priceNode = new PriceNode(order.getPrice());
            bidMap.put(order.getPrice(), priceNode);
            bidList.add(priceNode);
        }
        else {
            ask.put(order.getPrice(), ask.get(order.getPrice()) - order.getVolume());

            if (ask.get(order.getPrice()) == 0) {
                ask.remove(order.getPrice());
                PriceNode nodeToRemove = askMap.get(order.getPrice());
                askMap.remove(order.getPrice());
                askList.remove(nodeToRemove);
            }

            askVolume -= order.getVolume();
            System.out.println("Fulfilled LimitBuy " + order.getVolume() + "/" + order.getVolume() + " units @ $" + order.getPrice() + ".\n");
        }
    }

    public void clearOrderBook() {
        ask.clear();
        askMap.clear();
        askList.clearPriceList();
        askVolume = 0;

        bid.clear();
        bidMap.clear();
        bidList.clearPriceList();
        bidVolume = 0;

        System.out.println("Order book has been cleared.\n");
    }

    public void printAsks() {
        System.out.println("---SELL---");
        if (ask.isEmpty()) {
            System.out.println("There are no asks available.\n");
            return;
        }

        Queue<Double> maxheap = new PriorityQueue<>(Collections.reverseOrder());

        PriceNode currNode = askList.getHead();
        while (currNode != null) {
            maxheap.add(currNode.getPrice());
            currNode = currNode.getNext();
        }

        while (!maxheap.isEmpty()) {
            double currPrice = maxheap.remove();
            System.out.println("$" + currPrice + " | " + ask.get(currPrice));
        }
        this.printAskVolume();
        System.out.println();
    }

    public void printAskVolume() {
        System.out.println("Total Ask Volume: " + askVolume);
    }

    public void printBids() {
        System.out.println("---BID---");
        if (bid.isEmpty()) {
            System.out.println("There are no bids available.\n");
            return;
        }

        Queue<Double> maxheap = new PriorityQueue<>(Collections.reverseOrder());

        PriceNode currNode = bidList.getHead();
        while (currNode != null) {
            maxheap.add(currNode.getPrice());
            currNode = currNode.getNext();
        }

        while (!maxheap.isEmpty()) {
            double currPrice = maxheap.remove();
            System.out.println("$" + currPrice + " | " + bid.get(currPrice));
        }
        this.printBidVolume();
        System.out.println();
    }

    public void printBidVolume() {
        System.out.println("Total Bid Volume: " + bidVolume);
    }

    public void printOrderbook() {
        if (ask.isEmpty() && bid.isEmpty()) {
            System.out.println("Orderbook is empty.");
            return;
        }

        System.out.println("---ORDERBOOK---");
        this.printAsks();
        this.printBids();
    }

}
