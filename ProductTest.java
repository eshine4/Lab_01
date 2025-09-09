import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    Product p;
    @BeforeEach void setUp(){ p = new Product("Widget","Useful", "P001", 9.99); }

    @Test void testToCSV(){ assertTrue(p.toCSV().contains("P001")); }
    @Test void testCostValidation(){ assertThrows(IllegalArgumentException.class, () -> p.setCost(-1.0)); }
    @Test void testToJSONXML(){ assertTrue(p.toJSON().contains("\"name\":\"Widget\"")); assertTrue(p.toXML().contains("<Name>Widget</Name>")); }
}
