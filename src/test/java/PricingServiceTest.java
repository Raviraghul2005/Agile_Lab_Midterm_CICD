import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class PricingServiceTest {

    private PricingService service;

    @BeforeEach
    public void setUp() {
        service = new PricingService();
    }

    @Test
    public void testNonPeakLowDemand() {
        double fare = service.calculateFare(10, false, 3);
        assertEquals(150.0, fare, 0.01);
    }

    @Test
    public void testPeakHourPricing() {
        double fare = service.calculateFare(10, true, 3);
        assertEquals(200.0, fare, 0.01);
    }

    @Test
    public void testHighDemandPricing() {
        double fare = service.calculateFare(10, false, 7);
        assertEquals(200.0, fare, 0.01);
    }

    @Test
    public void testPeakAndHighDemand() {
        double fare = service.calculateFare(10, true, 8);
        assertEquals(250.0, fare, 0.01);
    }

    @Test
    public void testZeroDistance() {
        double fare = service.calculateFare(0, true, 8);
        assertEquals(50.0, fare, 0.01);
    }
}