package org.example;

import java.math.BigDecimal;

public record Money(BigDecimal amount) {

    public Money add(Money money) {
        return new Money((this.amount.add(money.amount)));
    }
}
