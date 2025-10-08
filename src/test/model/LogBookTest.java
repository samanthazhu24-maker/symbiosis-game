package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LogBookTest {

    private LogBook testLogBook;
    private Region downtownAlley;
    private Region cityCenter;

    @BeforeEach
    void runBefore() {
        testLogBook = new LogBook();
        downtownAlley = new Region("Downtown Alley");
        cityCenter = new Region("City Center");
    }

    @Test
    void testConstructor() {
        assertEquals(0, testLogBook.getLoggedRegions().size());
    }

    @Test
    void testAddRegion() {
        testLogBook.addRegion(downtownAlley);
        assertTrue(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertEquals(1, testLogBook.getLoggedRegions().size());
    }

    @Test 
    void testAddMultipleRegions() {
        testLogBook.addRegion(downtownAlley);
        assertTrue(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertEquals(1, testLogBook.getLoggedRegions().size());
        
        testLogBook.addRegion(cityCenter);
        assertTrue(testLogBook.getLoggedRegions().contains(cityCenter));
        assertEquals(2, testLogBook.getLoggedRegions().size());
    }

    @Test
    void testAddNoDuplicates() {
        testLogBook.addRegion(downtownAlley);
        testLogBook.addRegion(downtownAlley);
        assertTrue(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertEquals(1, testLogBook.getLoggedRegions().size());

    }

    @Test 
    void testRemoveRegion() {
        testLogBook.addRegion(downtownAlley);
        assertTrue(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertEquals(1, testLogBook.getLoggedRegions().size());

        testLogBook.removeRegion(downtownAlley);
        assertFalse(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertEquals(0, testLogBook.getLoggedRegions().size());
    }

    @Test 
    void testRemoveMultipleRegions() {
        testLogBook.addRegion(downtownAlley);
        testLogBook.addRegion(cityCenter);
        assertTrue(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertTrue(testLogBook.getLoggedRegions().contains(cityCenter));
        assertEquals(2, testLogBook.getLoggedRegions().size());

        testLogBook.removeRegion(downtownAlley);
        assertFalse(testLogBook.getLoggedRegions().contains(downtownAlley));
        assertEquals(1, testLogBook.getLoggedRegions().size());
        testLogBook.removeRegion(cityCenter);
        assertFalse(testLogBook.getLoggedRegions().contains(cityCenter));
        assertEquals(0, testLogBook.getLoggedRegions().size());    
    }

    @Test 
    void testRemoveNonexistent() {
        assertEquals(0, testLogBook.getLoggedRegions().size());
        testLogBook.removeRegion(cityCenter);
        assertEquals(0, testLogBook.getLoggedRegions().size());       
    }

    @Test
    void testIsLogged() {
        testLogBook.addRegion(downtownAlley);
        assertTrue(testLogBook.isLogged(downtownAlley));
        assertFalse(testLogBook.isLogged(cityCenter));

    }

}
