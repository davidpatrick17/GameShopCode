package ncl.david.gamesshop.model;

/** Represents the stock of a specific game in the inventory.
 * Manages the quantity available and provides methods to adjust it.
 */

public class Stock {
    private final Game game;
    private int quantity;

    public Stock(Game game, int quantity) {
        this.game = game;
        this.quantity = Math.max(0, quantity);
    }

    public Game getGame() { return game; }
    public int getQuantity() { return quantity; }

    public boolean available(int q) { return q > 0 && quantity >= q; }

    public void increase(int q) {
        if (q <= 0) return;
        quantity += q;
    }
/** Decreases the stock quantity by the specified amount.
 * @param q the quantity to decrease (must be > 0 and <= current quantity)
 * @throws IllegalStateException if there is insufficient stock to decrease
 */
    public void decrease(int q) {
        if (q <= 0) return;
        if (q > quantity) throw new IllegalStateException("Insufficient stock for " + game);
        quantity -= q;
    }
}

