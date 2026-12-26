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
        assertEquals(true, priceList.isEmpty());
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


}
