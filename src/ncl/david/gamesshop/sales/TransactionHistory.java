package ncl.david.gamesshop.sales;



import ncl.david.gamesshop.customer.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A history of all transactions.
 * Can filter by customer.
 */

public class TransactionHistory {
    private final List<Transaction> records = new ArrayList<>();

    public boolean add(Transaction t) { return records.add(t); }

    public List<Transaction> byCustomer(Customer c) {
        return records.stream().filter(t -> t.getCustomer().equals(c)).collect(Collectors.toList());
    }

    public List<Transaction> listAll() { return List.copyOf(records); }
}
