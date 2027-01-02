import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PriceLinkedListTest {

    @Test
    public void priceLinkedListClassExists() {
        PriceLinkedList priceList = new PriceLinkedList();
        assertNotNull(priceList);
    }

    @Test
    public void priceLinkedListIsEmpty() {
        PriceLinkedList priceList = new PriceLinkedList();
        assertTrue(priceList.isEmpty());
    }

    @Test
    public void returnSizeOfList() {
        PriceLinkedList priceList = new PriceLinkedList();
        PriceNode removed = new PriceNode(14.72);
        priceList.add(new PriceNode(13.13));
        priceList.add(removed);
        priceList.add(new PriceNode(15.15));
        priceList.remove(removed);
        assertEquals(2, priceList.size());
    }

    @Test
    public void addKeepsPricesInDescendingOrder() {
        PriceLinkedList priceList = new PriceLinkedList();
        priceList.add(new PriceNode(100));
        priceList.add(new PriceNode(200));
        priceList.add(new PriceNode(50));
        priceList.add(new PriceNode(150));
        assertLinks(priceList, 200, 150, 100, 50);
    }

    @Test
    public void removeOnlyElementLeavesUsableEmptyList() {
        PriceLinkedList priceList = new PriceLinkedList();
        PriceNode only = new PriceNode(100);
        priceList.add(only);
        priceList.remove(only);
        assertEquals(0, priceList.size());
        assertTrue(priceList.isEmpty());
        assertEquals(Double.MAX_VALUE, priceList.getMinimum());

        priceList.add(new PriceNode(200));
        assertLinks(priceList, 200);
        assertEquals(200, priceList.getMinimum());
    }

    @Test
    public void removedHeadIsDetachedAndCanBeAddedAgain() {
        PriceLinkedList priceList = new PriceLinkedList();
        PriceNode node = new PriceNode(200);
        priceList.add(node);
        priceList.add(new PriceNode(100));
        priceList.remove(node);
        assertNull(node.getNext());
        assertNull(node.getPrev());
        assertLinks(priceList, 100);

        priceList.add(node);
        assertLinks(priceList, 200, 100);
    }

    @Test
    public void removeTailUpdatesTailAndMinimum() {
        PriceLinkedList priceList = new PriceLinkedList();
        PriceNode lowest = new PriceNode(50);
        priceList.add(new PriceNode(100));
        priceList.add(lowest);
        priceList.remove(lowest);
        assertLinks(priceList, 100);
        assertEquals(100, priceList.getMinimum());
    }

    @Test
    public void clearPriceListResetsMinimum() {
        PriceLinkedList priceList = new PriceLinkedList();
        priceList.add(new PriceNode(100));
        priceList.clearPriceList();
        assertTrue(priceList.isEmpty());
        assertEquals(Double.MAX_VALUE, priceList.getMinimum());
    }

    // Checks prices, size, and both link directions. Bounded by the expected
    // length, so a cycle fails the test instead of hanging it.
    private static void assertLinks(PriceLinkedList list, double... expected) {
        assertEquals(expected.length, list.size());
        PriceNode prev = null;
        PriceNode node = list.getHead();
        for (double price : expected) {
            assertNotNull(node);
            assertEquals(price, node.getPrice());
            assertSame(prev, node.getPrev());
            prev = node;
            node = node.getNext();
        }
        assertNull(node);
        assertSame(prev, list.getTail());
    }

}
