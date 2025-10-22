package ncl.david.gamesshop;



import ncl.david.gamesshop.customer.Customer;
import ncl.david.gamesshop.model.Game;
import ncl.david.gamesshop.model.Inventory;
import ncl.david.gamesshop.pricing.InMemoryPriceList;
import ncl.david.gamesshop.sales.Purchase;
import ncl.david.gamesshop.sales.TradeIn;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * A simple application to demonstrate the game shop functionality.
 * Sets up an inventory, price list, customers, and performs trade-ins and purchases.
 * Prints inventory snapshots and customer purchase details.
 */
public class App {
    public static void main(String[] args) {
        // Setup
        Inventory inv = new Inventory();
        InMemoryPriceList prices = new InMemoryPriceList();

        Game sonic = new Game("Sonic the Hedgehog", "Mega Drive", 1991);
        Game mario = new Game("Super Mario Bros.", "NES", 1985);
        Game zelda = new Game("The Legend of Zelda", "NES", 1986);

        prices.setPrice(sonic, new BigDecimal("24.99"));
        prices.setPrice(mario, new BigDecimal("19.99"));
        prices.setPrice(zelda, new BigDecimal("29.99"));

        // Seed some stock
        inv.addStock(sonic, 5);
        inv.addStock(mario, 3);
        inv.addStock(zelda, 2);

        Customer dave = new Customer("Dave", "1 Penguin Lane");

        // 1) Trade-in (customer brings in 2 copies of Sonic)
        TradeIn trade = new TradeIn(dave);
        trade.addItem(sonic, 2);
        trade.finalise(prices, inv); // issues 10% discount, increases stock (capped to 10)
        printStockSnapshot("After TradeIn (Dave)", inv);

        // We'll collect purchases to inspect later
        List<Purchase> purchases = new ArrayList<>();

        // Several purchases (some by Dave who now has a discount)
        // Purchase A: Dave buys Mario x2 (discount should apply)
        Purchase pA = new Purchase(dave);
        Map<Game, Integer> itemsA = new HashMap<>();
        itemsA.put(mario, 2);
        pA.addItem(mario, 2);
        pA.finalise(prices, inv);
        purchases.add(pA);
        printStockSnapshot("After Purchase A (Dave - Mario x2)", inv);

        // Purchase B: Dave buys Sonic x1 (discount should also apply)
        Purchase pB = new Purchase(dave);
        Map<Game, Integer> itemsB = new HashMap<>();
        itemsB.put(sonic, 1);
        pB.addItem(sonic, 1);
        pB.finalise(prices, inv);
        purchases.add(pB);
        printStockSnapshot("After Purchase B (Dave - Sonic x1)", inv);

        // Purchase C: New customer Alice buys Zelda x1 (no discount)
        Customer alice = new Customer("Alice", "42 Wonderland Ave");
        Purchase pC = new Purchase(alice);
        Map<Game, Integer> itemsC = new HashMap<>();
        itemsC.put(zelda, 1);
        pC.addItem(zelda, 1);
        pC.finalise(prices, inv);
        purchases.add(pC);
        printStockSnapshot("After Purchase C (Alice - Zelda x1)", inv);

        // Purchase D: Bob buys Mario x1 and Sonic x1 (no prior discount)
        Customer bob = new Customer("Bob", "7 Downing St");
        Purchase pD = new Purchase(bob);
        Map<Game, Integer> itemsD = new HashMap<>();
        itemsD.put(mario, 1);
        itemsD.put(sonic, 1);
        pD.addItem(mario, 1);
        pD.addItem(sonic, 1);
        pD.finalise(prices, inv);
        purchases.add(pD);
        printStockSnapshot("After Purchase D (Bob - Mario x1, Sonic x1)", inv);

        // Print final snapshot
        System.out.println("\nFinal inventory snapshot:");
        for (Map.Entry<Game, Integer> e : inv.snapshot().entrySet()) {
            System.out.println(" - " + e.getKey() + ": " + e.getValue());
        }

        // Print customers' discount status and what they purchased
        printPurchase("Dave - Purchase A (Mario x2)", dave, itemsA, pA);
        printPurchase("Dave - Purchase B (Sonic x1)", dave, itemsB, pB);
        printPurchase("Alice - Purchase C (Zelda x1)", alice, itemsC, pC);
        printPurchase("Bob - Purchase D (Mario x1, Sonic x1)", bob, itemsD, pD);

        // Find and print distinct customers who currently have a discount
        Set<Customer> discounted = getCustomersWithDiscount(purchases);
        System.out.println("\nCustomers with an active discount:");
        if (discounted.isEmpty()) {
            System.out.println(" - (none)");
        } else {
            for (Customer c : discounted) {
                System.out.println(" - " + c.getName() + " | Discount active? " + c.hasDiscount());
            }
        }
    }

    /**
     * Print details of a purchase including customer name, discount status, items, and total paid.
     */
    private static void printPurchase(String label, Customer customer, Map<Game, Integer> items, Purchase purchase) {
        System.out.println(label + " | Customer: " + customer.getName()
                + " | Discount active? " + customer.hasDiscount());
        System.out.print("  Items purchased:");
        for (Map.Entry<Game, Integer> it : items.entrySet()) {
            System.out.print(" " + it.getKey() + " x" + it.getValue() + ";");
        }
        System.out.println();
        System.out.println("  Purchase total (after any discount): £" + purchase.getTotal());
    }

    /**
     * Return a set of distinct customers from the provided purchases who currently have an active discount.
     */
    private static Set<Customer> getCustomersWithDiscount(Iterable<Purchase> purchases) {
        Set<Customer> result = new HashSet<>();
        for (Purchase p : purchases) {
            Customer c = p.getCustomer();
            if (c != null && c.hasDiscount()) {
                result.add(c);
            }
        }
        return result;
    }

    /**
     * Print a brief inventory snapshot with a header so stock levels are visible after actions.
     */
    private static void printStockSnapshot(String header, Inventory inv) {
        System.out.println("\n" + header + " - inventory:");
        for (Map.Entry<Game, Integer> e : inv.snapshot().entrySet()) {
            System.out.println("  - " + e.getKey() + ": " + e.getValue());
        }
    }
}