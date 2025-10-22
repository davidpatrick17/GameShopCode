package ncl.david.gamesshop.pricing;


import ncl.david.gamesshop.model.Game;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple in-memory price list implementation of PriceProvider.
 * Prices can be set via setPrice method.
 */
public class InMemoryPriceList implements PriceProvider {
    private final Map<Game, BigDecimal> prices = new HashMap<>();

    /** Set the price for a specific game.
     * @param game the game to set the price for
     * @param price the price to set
     */
    public void setPrice(Game game, BigDecimal price) { prices.put(game, price); }

    @Override public BigDecimal priceOf(Game game) {
        BigDecimal p = prices.get(game);
        if (p == null) throw new IllegalStateException("No price for " + game);
        return p;
    }
}

