import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class OrderbookTest {

    private Orderbook book;

    @BeforeEach
    public void setUp() {
        book = new Orderbook();
    }

    // --- Incoming asks ---

    @Test
    public void askRestsWhenThereAreNoBids() {
        ask(100, 5);
        assertAsks(level(100, 5));
        assertBids();
    }

    @Test
    public void askRestsWhenAboveBestBid() {
        bid(99, 5);
        ask(100, 3);
        assertAsks(level(100, 3));
        assertBids(level(99, 5));
    }

    @Test
    public void asksAtSamePriceAreCombined() {
        ask(100, 5);
        ask(100, 3);
        assertAsks(level(100, 8));
    }

    @Test
    public void askMatchesHigherBid() {
        bid(100, 5);
        ask(99, 3);
        assertAsks();
        assertBids(level(100, 2));
    }

    @Test
    public void askThatExactlyFillsBidRemovesTheLevel() {
        bid(100, 5);
        ask(100, 5);
        assertAsks();
        assertBids();
    }

    @Test
    public void askFillsHighestBidsFirst() {
        bid(100, 5);
        bid(102, 5);
        bid(101, 5);
        ask(100, 7);
        assertAsks();
        assertBids(level(101, 3), level(100, 5));
    }

    @Test
    public void askStopsAtItsLimitAndRestsRemainder() {
        bid(102, 5);
        bid(101, 5);
        bid(99, 5);
        ask(100, 12);
        assertAsks(level(100, 2));
        assertBids(level(99, 5));
    }

    @Test
    public void askRestsRemainderWhenBidsRunOut() {
        bid(100, 5);
        ask(99, 8);
        assertAsks(level(99, 3));
        assertBids();
    }

    // --- Incoming bids ---

    @Test
    public void bidRestsWhenThereAreNoAsks() {
        bid(100, 5);
        assertAsks();
        assertBids(level(100, 5));
    }

    @Test
    public void bidRestsWhenBelowBestAsk() {
        ask(100, 5);
        bid(99, 3);
        assertAsks(level(100, 5));
        assertBids(level(99, 3));
    }

    @Test
    public void bidsAtSamePriceAreCombined() {
        bid(100, 5);
        bid(100, 3);
        assertBids(level(100, 8));
    }

    @Test
    public void bidMatchesLowerAsk() {
        ask(100, 5);
        ask(100.10, 10);
        bid(100.05, 8);
        assertAsks(level(100.10, 10));
        assertBids(level(100.05, 3));
    }

    @Test
    public void bidAtAskPriceFillsPartOfTheLevel() {
        ask(100, 5);
        bid(100, 3);
        assertAsks(level(100, 2));
        assertBids();
    }

    @Test
    public void bidThatExactlyFillsAskRemovesTheLevel() {
        ask(100, 5);
        bid(100, 5);
        assertAsks();
        assertBids();
    }

    @Test
    public void bidAtAskPriceRestsRemainder() {
        ask(100, 5);
        bid(100, 8);
        assertAsks();
        assertBids(level(100, 3));
    }

    @Test
    public void bidFillsLowestAsksFirst() {
        ask(102, 5);
        ask(100, 5);
        ask(101, 5);
        bid(102, 7);
        assertAsks(level(102, 5), level(101, 3));
        assertBids();
    }

    @Test
    public void bidRestsRemainderWhenAsksRunOut() {
        ask(100, 5);
        ask(101, 5);
        bid(105, 12);
        assertAsks();
        assertBids(level(105, 2));
    }

    // --- Whole book ---

    @Test
    public void clearOrderBookRemovesEverything() {
        ask(101, 5);
        bid(99, 5);
        book.clearOrderBook();
        assertAsks();
        assertBids();
    }

    private void ask(double price, int volume) {
        book.addLimitAskOrder(new Order(price, volume));
    }

    private void bid(double price, int volume) {
        book.addLimitBidOrder(new Order(price, volume));
    }

    private static double[] level(double price, int volume) {
        return new double[]{price, volume};
    }

    // Expected levels are {price, volume} pairs, highest price first.
    private void assertAsks(double[]... levels) {
        assertSide(levels, book.askList, book.askNodeMap, book.askVolMap, book.askVolume);
    }

    private void assertBids(double[]... levels) {
        assertSide(levels, book.bidList, book.bidNodeMap, book.bidVolMap, book.bidVolume);
    }

    // Checks that the list, both maps and the running total all agree.
    private static void assertSide(double[][] levels, PriceLinkedList list,
                                   Map<Double, PriceNode> nodes,
                                   Map<Double, Integer> volumes, int totalVolume) {
        assertEquals(levels.length, list.size());
        assertEquals(levels.length, nodes.size());
        assertEquals(levels.length, volumes.size());

        int expectedTotal = 0;
        PriceNode node = list.getHead();
        for (double[] level : levels) {
            assertNotNull(node);
            assertEquals(level[0], node.getPrice());
            assertSame(node, nodes.get(level[0]));
            assertEquals((int) level[1], volumes.get(level[0]));
            expectedTotal += (int) level[1];
            node = node.getNext();
        }
        assertNull(node);
        assertEquals(expectedTotal, totalVolume);
    }
}
