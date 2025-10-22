package ncl.david.gamesshop.model;

import java.util.*;
import java.util.stream.Collectors;

/** Owns Stock rows; enforces MAX_PER_GAME. */
public class Inventory {
    public static final int MAX_PER_GAME = 10;

    private final Map<Game, Stock> items = new HashMap<>();

    public synchronized int getStock(Game game) {
        return items.getOrDefault(game, new Stock(game, 0)).getQuantity();
    }
/** Sorted by name. */
    public synchronized List<Game> listAll() {
        return items.keySet().stream().sorted(Comparator.comparing(Game::getName)).collect(Collectors.toList());
    }

    /** Adds up to allowed capacity; returns actually applied quantity. */
    public synchronized int addStock(Game game, int qty) {
        if (qty <= 0) return 0;
        Stock row = items.computeIfAbsent(game, g -> new Stock(g, 0));
        int allowable = Math.max(0, MAX_PER_GAME - row.getQuantity());
        int applied = Math.min(qty, allowable);
        row.increase(applied);
        return applied;
    }

    /** Removes if available; throws if not enough. */
    public synchronized void removeStock(Game game, int qty) {
        if (qty <= 0) return;
        Stock row = items.get(game);
        if (row == null || !row.available(qty)) {
            throw new IllegalStateException("Not enough stock to remove " + qty + " of " + game);
        }
        row.decrease(qty);
    }

    /** Snapshot for views/testing. */
    public synchronized Map<Game, Integer> snapshot() {
        return items.entrySet().stream().collect(Collectors.toMap(
                Map.Entry::getKey, e -> e.getValue().getQuantity()
        ));
    }
}
