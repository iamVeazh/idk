import org.example.CardItem;
import org.example.Money;
import org.example.Product;
import org.example.ShoppingCartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ShoppingCartServiceTests {
    
    ShoppingCartService svc;
    private CardItem item1;
    private Product item2;


    @BeforeEach
    void setUp() {
        svc = new ShoppingCartService();
        item1 = new CardItem(new Product("1", "Pillow", new Money(new BigDecimal("100"))), 1);
//        item2 = new CardItem("1", "Lamp", new Money(new BigDecimal("100")));

    }

    @Test
    void shouldCreateNewCart() {
        String cardId = svc.createCart("ACC-1");
        assertNotNull(cardId);
    }

    @Test
    void shouldAddItemsToCart() {
        String cardId = svc.createCart("ACC-1");

        svc.addItem(cardId, item1,  new Money(new BigDecimal("100")));

        List<CardItem> items = svc.getCartItems(cardId);
        assertEquals(1, items.size());

    }

    @ParameterizedTest
    @ValueSource(strings = {"124"})
}
