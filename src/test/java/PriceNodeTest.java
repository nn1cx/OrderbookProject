import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PriceNodeTest {

    @Test
    public void priceNodeClassExists() {
        PriceNode pn = new PriceNode(20);
        assertNotNull(pn);
    }

    @Test
    public void priceNodeConstructor() {
        double price = 17.38;
        PriceNode pn = new PriceNode(price);
        assertEquals(price, pn.getPrice());
    }

    @Test
    public void negativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            PriceNode pn = new PriceNode(-1);
        });
    }

    @Test
    public void returnNextPriceNode() {
        PriceNode pn = new PriceNode(17.38);
        PriceNode next = new PriceNode(25);
        pn.setNext(next);
        assertEquals(next, pn.getNext());
    }


}
