package com.sqelab.lab05;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShoppingCartTest {

    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();            // fresh cart for each test
    }

    // ---------- REQ-1: addItem ----------

    @Test
    @DisplayName("TC-01: Adding one item stores it in the cart")
    void addingOneItemStoresIt() {
        cart.addItem("Pen", 100, 2);
        assertAll("cart after adding one item",
            () -> assertEquals(2, cart.getItemCount()),
            () -> assertEquals(200.0, cart.getTotal(), 0.001));
    }

    @Test
    @DisplayName("TC-02: Adding the same item again increases its quantity")
    void addingSameItemAgainIncreasesQuantity() {
        cart.addItem("Pen", 100, 2);
        cart.addItem("Pen", 120, 3);
        assertAll("cart after adding Pen twice",
            () -> assertEquals(5, cart.getItemCount()),
            () -> assertEquals(600.0, cart.getTotal(), 0.001));
    }

    // ---------- REQ-2: invalid price, quantity or name ----------

    @ParameterizedTest(name = "TC-03: price {0} is rejected")
    @ValueSource(doubles = {0, -10})
    void priceMustBeMoreThanZero(double price) {
        assertThrows(IllegalArgumentException.class,
            () -> cart.addItem("Pen", price, 1));
    }

    @ParameterizedTest(name = "TC-04: quantity {0} is rejected")
    @ValueSource(ints = {0, -1})
    void quantityMustBeMoreThanZero(int quantity) {
        assertThrows(IllegalArgumentException.class,
            () -> cart.addItem("Pen", 100, quantity));
    }

    @Test
    @DisplayName("TC-05: Empty or null name is rejected")
    void nameMustNotBeEmpty() {
        assertThrows(IllegalArgumentException.class, () -> cart.addItem("", 100, 1));
        assertThrows(IllegalArgumentException.class, () -> cart.addItem(null, 100, 1));
    }

    // ---------- REQ-3: getTotal ----------

    @Test
    @DisplayName("TC-06: Total is the sum of price x quantity")
    void totalIsSumOfPriceTimesQuantity() {
        cart.addItem("Pen", 100, 2);
        cart.addItem("Book", 50, 1);
        assertEquals(250.0, cart.getTotal(), 0.001);
    }

    @Test
    @DisplayName("TC-07: Empty cart has total 0 and item count 0")
    void emptyCartIsZero() {
        assertAll("empty cart",
            () -> assertEquals(0.0, cart.getTotal(), 0.001),
            () -> assertEquals(0, cart.getItemCount()));
    }

    // ---------- REQ-4: applyDiscount ----------

    @ParameterizedTest(name = "TC-08: discount {0}% gives a total of {1}")
    @CsvSource({
        "0, 250.0",
        "10, 225.0",
        "25, 187.5",
        "50, 125.0"
    })
    void validDiscountReducesTotal(int percent, double expectedTotal) {
        cart.addItem("Pen", 100, 2);
        cart.addItem("Book", 50, 1);
        cart.applyDiscount(percent);
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @ParameterizedTest(name = "TC-09: discount {0}% is rejected")
    @ValueSource(ints = {-1, 51, 100})
    void invalidDiscountIsRejected(int percent) {
        assertThrows(IllegalArgumentException.class,
            () -> cart.applyDiscount(percent));
    }

    // ---------- REQ-5: removeItem ----------

    @Test
    @DisplayName("TC-10: Removing an item in the cart returns true")
    void removingExistingItemReturnsTrue() {
        cart.addItem("Pen", 100, 2);
        cart.addItem("Book", 50, 1);
        assertTrue(cart.removeItem("Pen"));
        assertAll("cart after removing Pen",
            () -> assertEquals(1, cart.getItemCount()),
            () -> assertEquals(50.0, cart.getTotal(), 0.001));
    }

    @Test
    @DisplayName("TC-11: Removing an item not in the cart returns false")
    void removingMissingItemReturnsFalse() {
        cart.addItem("Pen", 100, 2);
        assertFalse(cart.removeItem("Laptop"));
        assertEquals(2, cart.getItemCount());
    }

    // ---------- REQ-6: getItemCount ----------

    @Test
    @DisplayName("TC-12: Item count is the total quantity of all items")
    void itemCountIsTotalQuantity() {
        cart.addItem("Pen", 100, 2);
        cart.addItem("Book", 50, 3);
        cart.addItem("Pen", 100, 1);
        assertEquals(6, cart.getItemCount());
    }
}