import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

// Test class for SmartMeter functionality
public class SmartMeterTest {

    private SmartMeter meter;
    private ConsumptionLog logger;

    @BeforeEach
    public void setUp() {
        // The logger is needed for the SmartMeter constructor
        logger = new ConsumptionLog();
        // Initialize with 100 UGX credit, which is 2 litres (100 / 50)
        meter = new SmartMeter("M001", 100.0, logger);
    }

    @Test
    public void testTokenReOpensValve() {
        // Consume 3 litres. Cost is 150. Credit is 100. This should fail and close the valve.
        meter.recordConsumption(3);
        assertFalse(meter.isValveOpen());
        assertEquals(0, meter.getCreditBalance(), "Credit should be zero after failed consumption.");

        // Load a token
        meter.loadToken(500);
        assertTrue(meter.isValveOpen());
        assertEquals(500, meter.getCreditBalance(), 0.001);
    }

    @Test
    public void testConsumptionClosesValve() {
        // Initial state: valve is open
        assertTrue(meter.isValveOpen(), "Valve should be open initially.");

        // Try to consume more than available credit (3 litres cost 150, credit is 100)
        boolean dispensed = meter.recordConsumption(3.0);

        // Assertions
        assertFalse(dispensed);
        assertFalse(meter.isValveOpen(), "Valve should close when credit is insufficient.");
        assertEquals(0, meter.getCreditBalance(), "Credit should be set to 0 when consumption fails.");
    }
}