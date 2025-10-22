package ncl.david.gamesshop.sales;


import ncl.david.gamesshop.customer.Customer;
import ncl.david.gamesshop.customer.Discount;
import ncl.david.gamesshop.model.Inventory;
import ncl.david.gamesshop.pricing.PriceProvider;
import ncl.david.gamesshop.transactions.SoldStock;

import java.math.BigDecimal;

/**
 * A purchase transaction: decreases stock, applies discount if any.
 */
public final class Purchase extends Transaction {
    public Purchase(Customer customer) {
        super(customer);
    }
    /** Compute raw total before any discount */
    @Override
    public void finalise(PriceProvider pricing, Inventory inv) {
        BigDecimal raw = computeRawTotal(pricing);
        // Apply discount if any
        Discount d = customer.getActiveDiscount();
        if (d != null && d.isActive()) {
            total = d.applyTo(raw);
            customer.useDiscount(); // consume it
        } else {
            total = raw;
        }
        // Apply stock decreases
        for (var e : items.entrySet()) {
            new SoldStock(e.getKey(), e.getValue(), this, id).apply(inv);
        }
    }
}

