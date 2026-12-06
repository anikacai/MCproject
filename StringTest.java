
/*
* Class: CMSC201
* Instructor: Professor Grinberg
* Description: Testing the String Methods
* Due: 12/14/26
* Project number 6
* Platform/Compiler: Eclipse and Command Line
* I pledge that I have completed the programming assignment independently.
I have not copied the code from a student or any source.
I have not given my code to any student.
Print your Name here: Anika Cai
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
