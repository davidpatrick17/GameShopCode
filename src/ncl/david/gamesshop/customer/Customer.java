package ncl.david.gamesshop.customer;

import java.util.Objects;
/** * A customer of the game shop.
 * Can have an active discount voucher.
 */
public class Customer {
    private String name;
    private String address;
    private Discount activeDiscount; // nullable
/**
     * @param name customer's name
     * @param address customer's address
     */
    public Customer(String name, String address) {
        this.name = Objects.requireNonNull(name);
        this.address = Objects.requireNonNull(address);
    }
/**     * Simple stable id; swap to UUID if you prefer.
     * @return unique id for this customer
     */
    public String getName() { return name; }
    public String getAddress() { return address; }

    public boolean hasDiscount() {
        return activeDiscount != null && activeDiscount.isActive();
    }

    public void assignDiscount(Discount discount) {
        this.activeDiscount = discount;
    }

    public Discount getActiveDiscount() { return activeDiscount; }

    /** Consume the active discount if any, marking it as expired. */

    public void useDiscount() {
        if (activeDiscount != null) {
            activeDiscount.expire();
            activeDiscount = null;
        }
    }
}
