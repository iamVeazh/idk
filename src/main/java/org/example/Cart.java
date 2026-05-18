package org.example;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

public class Cart {
    private final String cardId;
    private final String customerId;
    private final Map<String, CardItem> items;

    public Cart(String cardId, String customerId, Map<String, CardItem> items) {
        Objects.requireNonNull(cardId);
        Objects.requireNonNull(customerId);
        this.cardId = cardId;
        this.customerId = customerId;
        this.items = items;
    }

    public synchronized Map<String, CardItem> getItems() {
        return items;
    }

    public synchronized void add(CardItem cardItem) {
        this.items.put(cardItem.getProduct().productId(), cardItem);
    }

    public synchronized Money getTotal() {
        Money amount = new Money(new BigDecimal("0"));
        for (CardItem item : items.values()) {
            amount = amount.add(item.getTotal());
        }
        return amount;
    }
}
