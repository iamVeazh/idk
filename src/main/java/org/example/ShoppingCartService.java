package org.example;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ShoppingCartService {

    private final Map<String, Cart> carts = new ConcurrentHashMap<>();


    public String createCart(String customerId, String cardId) {
        Objects.requireNonNull(customerId);
        if (customerId.isBlank()) {
            throw new IllegalArgumentException("customerId cant be blank");
        }

        carts.compute(cardId, (key, exists) -> {
            if (exists != null) {
                throw AccountAlreadyExistsException("acc all exis");
                return new Cart(cardId, customerId, new HashMap<>();
            }
        });
        return cardId;
    }

    public void addItem(String cartId, CardItem cardItem, Money money) {

        Objects.requireNonNull(cartId);
        Objects.requireNonNull(cardItem);

        if (money.amount().signum() <= 0) {
            throw new IllegalArgumentException("Invalid money amount");
        }

        var result = carts.computeIfPresent(cartId, (key, cart) -> {
            cart.add(cardItem);
            return cart;
        });

        if (result == null) {
            throw new CartNotFountException("Cart not found " + cartId);
        }


    }
//
    public List<CardItem> getCartItems(String cartId) {
        Objects.requireNonNull(cartId);

        var cart = carts.get(cartId);
        if (cart == null) {
            throw new CartNotFountException("Cart not found:" + cartId);
        }

        return cart.getItems().values().stream().toList();
    }

    public Money getTotal(String cartId) {
        Objects.requireNonNull(cartId, "Card ID cannot be null");

        var cart = carts.get(cartId);
        if (cartId == null) {
            throw new CartNotFountException("card not found: " + cartId);
        }

        return cart.getTotal();

    }

}