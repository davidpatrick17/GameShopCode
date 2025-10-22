package ncl.david.gamesshop.transactions;

import ncl.david.gamesshop.model.Game;
import ncl.david.gamesshop.model.Inventory;
import ncl.david.gamesshop.sales.Transaction;

/**
 * A stock purchase transaction: increases stock, up to max.
 */
public final class BoughtStock extends StockTransaction {
    public BoughtStock(Game game, int quantity, Transaction origin, String reference) {
        super(game, quantity, origin, reference);
    }
/** Apply the stock increase to the inventory, clamping at maximum allowed stock.
 * @param inventory the inventory to update
 */
    @Override public void apply(Inventory inventory) {
        int applied = inventory.addStock(game, quantity);
        if (applied < quantity) {
            // silently clamped by MAX; you could log or throw depending on requirements
        }
    }
}
