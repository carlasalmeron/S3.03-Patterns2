package observer;

import observer.interfaces.Observer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class StockAgentTest {

    private final ByteArrayOutputStream consoleOutput = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(consoleOutput));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void testStockAgentNotifications() {
        StockAgent agent = new StockAgent();
        Observer alphaBrokers = new StockBrokerAgency("Alpha Brokers");
        agent.addObserver(alphaBrokers);

        agent.stockMarketUp(150.75);

        String output = consoleOutput.toString();
        assertTrue(output.contains("Alpha Brokers received notification"), "Should notify Alpha Brokers");
        assertTrue(output.contains("150.75"), "Message should contain the new price");
    }

    @Test
    public void testRemoveObserver() {
        StockAgent agent = new StockAgent();
        Observer zenith = new StockBrokerAgency("Zenith Investments");

        agent.addObserver(zenith);
        agent.removeObserver(zenith);

        consoleOutput.reset();

        agent.stockMarketUp(100.00);

        String output = consoleOutput.toString().trim();
        assertTrue(output.isEmpty(), "Zenith should NOT receive notifications after being removed");
    }

}
