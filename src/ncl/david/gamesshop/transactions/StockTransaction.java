package ncl.david.gamesshop.transactions;


import ncl.david.gamesshop.model.Game;
import ncl.david.gamesshop.model.Inventory;
import ncl.david.gamesshop.sales.Transaction;

import java.time.LocalDateTime;
import java.util.Objects;

/** «abstract» audit event for stock movement. */
public abstract class StockTransaction {
    protected final Game game;
    protected final int quantity;
    protected final LocalDateTime timestamp;
    protected final String reference;      // e.g., receipt id
    protected final Transaction origin;    // Purchase or TradeIn (nullable)

    /** Create a stock transaction.
     * @param game the game being moved
     * @param quantity the quantity being moved (must be > 0)
     * @param origin the originating transaction, if any (nullable)
     * @param reference optional reference string, e.g. receipt id (nullable)
     * @throws IllegalArgumentException if quantity is &le; 0
     * @throws NullPointerException if game is null
     */
    protected StockTransaction(Game game, int quantity, Transaction origin, String reference) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be > 0");
        this.game = Objects.requireNonNull(game);
        this.quantity = quantity;
        this.origin = origin;
        this.reference = reference;
        this.timestamp = LocalDateTime.now();
    }
/** Getters */
    public Game getGame() { return game; }
    public int getQuantity() { return quantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getReference() { return reference; }
    public Transaction getOrigin() { return origin; }



/** Apply this stock transaction to the given inventory.
     * @param inventory the inventory to update
     */
    public abstract void apply(Inventory inventory);
}


