package ncl.david.gamesshop.transactions;

import ncl.david.gamesshop.model.Game;
import ncl.david.gamesshop.model.Inventory;
import ncl.david.gamesshop.sales.Transaction;
/**
 * A stock sale transaction: decreases stock, throws if not enough.
 */
public final class SoldStock extends StockTransaction {
    public SoldStock(Game game, int quantity, Transaction origin, String reference) {
        super(game, quantity, origin, reference);
    }
/** Apply the stock decrease to the inventory, throwing if insufficient stock.
 * @param inventory the inventory to update
 */
    @Override public void apply(Inventory inventory) {
        inventory.removeStock(game, quantity); // throws if not enough
    }
}

