package ncl.david.gamesshop.sales;

import ncl.david.gamesshop.customer.Customer;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

class TransactionHistoryTest {
    TransactionHistory th;

    @BeforeEach
    void setUp() {
        th = new TransactionHistory();
    }

    @Test
    @DisplayName("T001, T002: Add transactions and filter by customer")
    void add() {
        Customer c1 = new Customer("Alice", "123 Main St");
        TradeIn t1 = new TradeIn(c1);
        TradeIn t2 = new TradeIn(c1);

        Customer c2 = new Customer("Bob", "123 Main St");
        TradeIn t3 = new TradeIn(c2);

        th.add(t1);
        th.add(t2);
        th.add(t3);;

        Assertions.assertEquals(3, th.listAll().size());

        List<Transaction> allTs = th.byCustomer(c1);
        Assertions.assertEquals(2, allTs.size());

        allTs = th.byCustomer(c2);
        Assertions.assertEquals(1, allTs.size(), "Should only be 1 transaction for Bob");
    }

    @Test
    @DisplayName("T003: Add multiple transactions for same customer, check discount")
    void addMultiple() {
        Customer c1 = new Customer("Alice", "123 Main St");
        Customer c2 = new Customer("Bob", "123 Main St");
        Customer c3 = new Customer("Charlie", "123 Main St");
        Customer c4 = new Customer("Debra", "123 Main St");

        Assertions.assertFalse(c1.hasDiscount());

        TradeIn t1 = new TradeIn(c1);
        TradeIn t2 = new TradeIn(c1);
        TradeIn t3 = new TradeIn(c1);
        TradeIn t4 = new TradeIn(c1);
        TradeIn t5 = new TradeIn(c1);
        TradeIn t6 = new TradeIn(c1);

        th.add(t1);
        th.add(t2);
        th.add(t3);
        th.add(t4);
        th.add(t5);
        th.add(t6);

        Assertions.assertTrue(c1.hasDiscount());
        Assertions.assertEquals(6, th.listAll().size());


    }
}