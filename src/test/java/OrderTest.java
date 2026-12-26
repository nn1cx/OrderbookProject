import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    public void orderClassExists() {
        Order order = new Order();
        assertNotNull(order);
    }

    @Test
    public void firstOrderClassConstructor() {
        int volume = 20;
        Order order = new Order(20);
        assertEquals(volume, order.getVolume());
    }

    @Test
    public void negativeVolume() {
        Order order = new Order(10);
        assertThrows(IllegalArgumentException.class, () -> {
            order.setVolume(-1);
        });
    }

    @Test
    public void secondOrderClassConstructor() {
        double price = 21.94;
        int volume = 20;
        Order order = new Order(price, volume);
        assertEquals(price, order.getPrice());
        assertEquals(volume, order.getVolume());
    }

    @Test
    public void negativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            Order order = new Order(-10, 20);
        });
    }

    @Test
    public void setOrderVolume() {
        int volume = 20;
        Order order = new Order(volume);
        order.setVolume(volume - 10);
        assertEquals(10, order.getVolume());

    }
}
