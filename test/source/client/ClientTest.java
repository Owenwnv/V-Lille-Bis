package source.client;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class ClientTest {

    private Client client;
    private static final String ID = "C001";
    private static final double INITIAL_MONEY = 100.0;

    @Before
    public void setUp() {
        client = new Client(ID, INITIAL_MONEY);
    }

    @Test
    public void testGetId() {
        assertEquals(ID, client.getId());
    }

    @Test
    public void testGetMoney() {
        assertEquals(INITIAL_MONEY, client.getMoney(), 0.001);
    }

    @Test
    public void testCanPay() {
        assertTrue(client.canPay(50.0));
        assertTrue(client.canPay(100.0));
        assertFalse(client.canPay(100.1));
    }

    @Test
    public void testDebit() {
        client.debit(30.0);
        assertEquals(70.0, client.getMoney(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDebitNegativeAmount() {
        client.debit(-10.0);
    }
}