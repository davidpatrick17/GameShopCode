package ncl.david.gamesshop.customer;



import java.math.BigDecimal;
import java.math.RoundingMode;

/** * Represents a percentage discount that can be applied to a total amount.
 * Discounts can be active or expired.
 */

public class Discount {
    private BigDecimal percentage; // e.g. 0.10
    private boolean active;

    public Discount(BigDecimal percentage) {
        this.percentage = percentage;
        this.active = true;
    }

    public boolean isActive() { return active; }
/**
     * Apply the discount to a total amount if active.
     * @param total original amount
     * @return discounted amount if active, else original amount
     */

    public BigDecimal applyTo(BigDecimal total) {
        if (!active) return total;
        BigDecimal factor = BigDecimal.ONE.subtract(percentage);
        BigDecimal discounted = total.multiply(factor).setScale(2, RoundingMode.HALF_UP);
        return discounted;
    }

    public void expire() { this.active = false; }

    public BigDecimal getPercentage() { return percentage; }
}

