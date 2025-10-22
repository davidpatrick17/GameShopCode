package ncl.david.gamesshop.sales;



import ncl.david.gamesshop.customer.Customer;
import ncl.david.gamesshop.model.Game;
import ncl.david.gamesshop.pricing.PriceProvider;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
/**
 * A transaction: either a Purchase (decreases stock) or a Return (increases stock).
 * Uses Template Method pattern for finalise.
 */
public abstract class Transaction {
    protected final String id = UUID.randomUUID().toString();
    protected final Customer customer;
    protected final Map<Game, Integer> items = new LinkedHashMap<>();
    protected final LocalDateTime timestamp = LocalDateTime.now();
    protected BigDecimal total = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    /** Create a transaction for a specific customer.
     * @param customer the customer making the transaction
     * @throws NullPointerException if customer is null
     */
    protected Transaction(Customer customer) {
        this.customer = Objects.requireNonNull(customer);
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public BigDecimal getTotal() { return total; }

    public void addItem(Game game, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty must be > 0");
        items.merge(game, qty, Integer::sum);
    }

    /** Get an unmodifiable view of the items in this transaction. */
    public Map<Game, Integer> getItems() { return Collections.unmodifiableMap(items); }

    /** Compute raw total from a PriceProvider. */
    protected BigDecimal computeRawTotal(PriceProvider pricing) {
        BigDecimal sum = BigDecimal.ZERO;
        for (Map.Entry<Game, Integer> e : items.entrySet()) {
            BigDecimal line = pricing.priceOf(e.getKey()).multiply(BigDecimal.valueOf(e.getValue()));
            sum = sum.add(line);
        }
        return sum.setScale(2, RoundingMode.HALF_UP);
    }

    /** Template: subclass finalise should set total and perform stock changes. */
    public abstract void finalise(PriceProvider pricing, ncl.david.gamesshop.model.Inventory inv);
}

