package org.example;

import java.math.BigDecimal;
import java.util.Objects;

public class CardItem {

    private Product product;
    int quantity;

    public CardItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CardItem cardItem)) return false;
        return quantity == cardItem.quantity && Objects.equals(product, cardItem.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(product, quantity);
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public Money getTotal() {
        return new Money(this.product.price().amount().multiply(new BigDecimal(this.quantity)));
    }
}
