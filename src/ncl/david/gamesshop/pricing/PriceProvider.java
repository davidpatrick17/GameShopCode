package ncl.david.gamesshop.pricing;

import ncl.david.gamesshop.model.Game;
import java.math.BigDecimal;
/**
 * A provider of prices for games.
 * Implementations can provide prices from various sources (e.g., in-memory, database, external service).
 */
@FunctionalInterface
public interface PriceProvider {
    BigDecimal priceOf(Game game);
}
