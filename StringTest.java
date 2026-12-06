
/*
 * Class: CMSC 201
 * Project: Project 6
 * Instructor: [Instructor Name]
 * Description: Tests the length, charAt, substring, and
 *              indexOf methods of the String class.
 * Date: 12/06/2026
 * Platform/Compiler: Eclipse IDE
 *
 * Print your Name here: [Your Name]
 */

/**
 * This class tests four methods of the Java String class
 * using JUnit.
 *
 * @author [Your Name]
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class StringTest {

    /**
     * Tests the length() method.
     */
    @Test
    public void testLength() {
        String str = "Hello World";

        assertEquals(11, str.length());
        assertEquals(5, "Hello".length());
        assertEquals(0, "".length());
    }

    /**
     * Tests the charAt() method.
     */
    @Test
    public void testCharAt() {
        String str = "Hello";

        assertEquals('H', str.charAt(0));
        assertEquals('e', str.charAt(1));
        assertEquals('l', str.charAt(2));
        assertEquals('o', str.charAt(4));
    }

    /**
     * Tests the substring() method.
     */
    @Test
    public void testSubstring() {
        String str = "Hello World";

        assertEquals("Hello", str.substring(0, 5));
        assertEquals("World", str.substring(6));
        assertEquals("llo", str.substring(2, 5));
    }

    /**
     * Tests the indexOf() method.
     */
    @Test
    public void testIndexOf() {
        String str = "Hello World";

        assertEquals(0, str.indexOf("H"));
        assertEquals(6, str.indexOf("World"));
        assertEquals(4, str.indexOf('o'));
        assertEquals(-1, str.indexOf("Java"));
    }
}
