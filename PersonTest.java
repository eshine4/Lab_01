import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    Person p;
    @BeforeEach void setUp() { p = new Person("Alice","Smith","0001","Ms.",1988); }

    @Test void testFullName(){ assertEquals("Alice Smith", p.fullName()); }
    @Test void testFormalName(){ assertEquals("Ms. Alice Smith", p.formalName()); }
    @Test void testGetAgeYear(){ assertEquals("32", p.getAge(2020)); }
    @Test void testToCSV_JSON_XML(){
        assertTrue(p.toCSV().contains("0001"));
        assertTrue(p.toJSON().contains("\"firstName\":\"Alice\""));
        assertTrue(p.toXML().contains("<FirstName>Alice</FirstName>"));
    }
    @Test void testYOBValidation(){ assertThrows(IllegalArgumentException.class, () -> p.setYOB(1939)); }
    @Test void testConstructorInvalidYOB(){ assertThrows(IllegalArgumentException.class, () -> new Person("A","B","ID2","Mr.",1930)); }
}
