package ncl.david.gamesshop.sales;



import ncl.david.gamesshop.customer.Customer;
import ncl.david.gamesshop.customer.Discount;
import ncl.david.gamesshop.model.Inventory;
import ncl.david.gamesshop.pricing.PriceProvider;
import ncl.david.gamesshop.transactions.BoughtStock;

import java.math.BigDecimal;
/**
 * A trade-in transaction: increases stock, issues discount to customer.
 */
public final class TradeIn extends Transaction {
    public static final BigDecimal DEFAULT_PERCENT = new BigDecimal("0.10");

    public TradeIn(Customer customer) {
        super(customer);
    }

    /**
     * Finalise the trade-in: set total to zero, increase stock, issue discount.
     * @param pricing unused
     * @param inv inventory to update
     */
    @Override
    public void finalise(PriceProvider pricing, Inventory inv) {
        // Trade-in grants next-purchase discount; total usually zero for this flow
        total = BigDecimal.ZERO.setScale(2);
        // Increase stock
        for (var e : items.entrySet()) {
            new BoughtStock(e.getKey(), e.getValue(), this, id).apply(inv);
        }
        // Issue discount (active)
        customer.assignDiscount(new Discount(DEFAULT_PERCENT));
    }
}
