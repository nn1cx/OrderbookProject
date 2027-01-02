import java.util.*;

public class Orderbook {

    HashMap<Double, PriceNode> askNodeMap;
    HashMap<Double, Integer> askVolMap;
    PriceLinkedList askList;
    int askVolume;

    HashMap<Double, PriceNode> bidNodeMap;
    HashMap<Double, Integer> bidVolMap;
    PriceLinkedList bidList;
    int bidVolume;

    public Orderbook() {
        askNodeMap = new HashMap<>();
        askVolMap = new HashMap<>();
        askList = new PriceLinkedList();
        askVolume = 0;

        bidNodeMap = new HashMap<>();
        bidVolMap = new HashMap<>();
        bidList = new PriceLinkedList();
        bidVolume = 0;
    }

    public void addLimitAskOrder(Order order) {
        System.out.println("Incoming: LimitAsk " + order.getVolume() + " units @ $" + order.getPrice());

        if (bidList.isEmpty() || bidList.getHead().getPrice() < order.getPrice()) {

            System.out.println("There are no bids available at or above $" +  order.getPrice() + ".");
            System.out.println("Your order will be placed in the order book.\n");

            addAskVolume(order.getPrice(), order.getVolume());
        }
        else {
            int remainingVolume = order.getVolume();
            double totalProceeds = 0.0;

            while (remainingVolume > 0 && !bidList.isEmpty() && bidList.getHead().getPrice() >= order.getPrice()) {
                double bidPrice = bidList.getHead().getPrice();
                int available = bidVolMap.get(bidPrice);
                int filled = Math.min(available, remainingVolume);

                remainingVolume -= filled;
                bidVolume -= filled;
                totalProceeds += filled * bidPrice;

                if (filled == available) {
                    removeBidLevel(bidPrice);
                }
                else {
                    bidVolMap.put(bidPrice, available - filled);
                }
            }

            int quantityFilled = order.getVolume() - remainingVolume;
            if (quantityFilled > 0) {
                System.out.printf("Fulfilled LimitAsk %d/%d units @ average price $%.2f.%n%n",
                        quantityFilled, order.getVolume(), totalProceeds / quantityFilled);
            }

            if (remainingVolume > 0) {
                addAskVolume(order.getPrice(), remainingVolume);
            }
        }
    }

    public void addLimitBidOrder(Order order) {
        System.out.println("Incoming: LimitBuy " + order.getVolume() + " units @ $" + order.getPrice());

        if (askList.isEmpty() || askList.getMinimum() > order.getPrice()) {

            System.out.println("There are no asks available at or below $" +  order.getPrice() + ".");
            System.out.println("Your order will be placed in the order book.\n");

            addBidVolume(order.getPrice(), order.getVolume());
        }
        else if (askList.getMinimum() < order.getPrice()) {
            int remainingVolume = order.getVolume();
            double totalCost = 0.0;

            while (remainingVolume > 0 && !askList.isEmpty() && askList.getMinimum() <= order.getPrice()) {
                double askPrice = askList.getMinimum();
                int available = askVolMap.get(askPrice);
                int filled = Math.min(available, remainingVolume);

                remainingVolume -= filled;
                askVolume -= filled;
                totalCost += filled * askPrice;

                if (filled == available) {
                    removeAskLevel(askPrice);
                }
                else {
                    askVolMap.put(askPrice, available - filled);
                }
            }

            int quantityFilled = order.getVolume() - remainingVolume;
            if (quantityFilled > 0) {
                System.out.printf("Fulfilled LimitBuy %d/%d units @ average price $%.2f.%n%n",
                        quantityFilled, order.getVolume(), totalCost / quantityFilled);
            }

            if (remainingVolume > 0) {
                addBidVolume(order.getPrice(), remainingVolume);
            }
        }
        else if (askVolMap.get(order.getPrice()) < order.getVolume()) {
            int quantityFilled = askVolMap.get(order.getPrice());
            askVolume -= quantityFilled;

            askVolMap.remove(order.getPrice());
            PriceNode nodeToRemove = askNodeMap.get(order.getPrice());
            askNodeMap.remove(order.getPrice());
            askList.remove(nodeToRemove);
            System.out.println("Fulfilled LimitBuy " + quantityFilled + "/" + order.getVolume() + " units @ $" + order.getPrice() + ".\n");

            bidVolMap.put(order.getPrice(), order.getVolume() - quantityFilled);
            bidVolume += order.getVolume() - quantityFilled;

            PriceNode priceNode = new PriceNode(order.getPrice());
            bidNodeMap.put(order.getPrice(), priceNode);
            bidList.add(priceNode);
        }
        else {
            askVolMap.put(order.getPrice(), askVolMap.get(order.getPrice()) - order.getVolume());

            if (askVolMap.get(order.getPrice()) == 0) {
                askVolMap.remove(order.getPrice());
                PriceNode nodeToRemove = askNodeMap.get(order.getPrice());
                askNodeMap.remove(order.getPrice());
                askList.remove(nodeToRemove);
            }

            askVolume -= order.getVolume();
            System.out.println("Fulfilled LimitBuy " + order.getVolume() + "/" + order.getVolume() + " units @ $" + order.getPrice() + ".\n");
        }
    }

    private void removeAskLevel(double price) {
        askVolMap.remove(price);
        askList.remove(askNodeMap.remove(price));
    }

    private void removeBidLevel(double price) {
        bidVolMap.remove(price);
        bidList.remove(bidNodeMap.remove(price));
    }

    private void addAskVolume(double price, int volume) {
        if (askVolMap.containsKey(price)) {
            askVolMap.put(price, askVolMap.get(price) + volume);
        }
        else {
            askVolMap.put(price, volume);

            PriceNode priceNode = new PriceNode(price);
            askNodeMap.put(price, priceNode);
            askList.add(priceNode);
        }
        askVolume += volume;
    }

    private void addBidVolume(double price, int volume) {
        if (bidVolMap.containsKey(price)) {
            bidVolMap.put(price, bidVolMap.get(price) + volume);
        }
        else {
            bidVolMap.put(price, volume);

            PriceNode priceNode = new PriceNode(price);
            bidNodeMap.put(price, priceNode);
            bidList.add(priceNode);
        }
        bidVolume += volume;
    }

    public void clearOrderBook() {
        askVolMap.clear();
        askNodeMap.clear();
        askList.clearPriceList();
        askVolume = 0;

        bidVolMap.clear();
        bidNodeMap.clear();
        bidList.clearPriceList();
        bidVolume = 0;

        System.out.println("Order book has been cleared.\n");
    }

    public void printAsks() {
        System.out.println("---SELL---");
        if (askVolMap.isEmpty()) {
            System.out.println("There are no asks available.\n");
            return;
        }

        PriceNode currNode = askList.getHead();
        while (currNode != null) {
            double currPrice = currNode.getPrice();
            System.out.println("$" + currPrice + " | " + askVolMap.get(currPrice));
            currNode = currNode.getNext();
        }

        this.printAskVolume();
        System.out.println();
    }

    private void printAskVolume() {
        System.out.println("Total Ask Volume: " + askVolume);
    }

    public void printBids() {
        System.out.println("---BID---");
        if (bidVolMap.isEmpty()) {
            System.out.println("There are no bids available.\n");
            return;
        }

        PriceNode currNode = bidList.getHead();
        while (currNode != null) {
            double currPrice = currNode.getPrice();
            System.out.println("$" + currPrice + " | " + bidVolMap.get(currPrice));
            currNode = currNode.getNext();
        }
        this.printBidVolume();
        System.out.println();
    }

    private void printBidVolume() {
        System.out.println("Total Bid Volume: " + bidVolume);
    }

    public void printOrderbook() {
        if (askVolMap.isEmpty() && bidVolMap.isEmpty()) {
            System.out.println("Orderbook is empty.");
            return;
        }

        System.out.println("---ORDERBOOK---");
        this.printAsks();
        this.printBids();
    }

}
