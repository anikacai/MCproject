/*
* Class: CMSC201
* Instructor: Professor Grinberg
* Description: Testing the method isPrime
* Due: 12/14/26
* Project number 6
* Platform/Compiler: Eclipse and Sublime Text
* I pledge that I have completed the programming assignment independently.
I have not copied the code from a student or any source.
I have not given my code to any student.
Print your Name here: Anika Cai
*/

import org.junit.Test;
import static org.junit.Assert.*;

public class PrimeNumberMethodTest {

    /**
     * Tests prime numbers.
     */
    @Test
    public void testPrimeNumbers() {
        assertTrue(PrimeNumberMethod.isPrime(2));
        assertTrue(PrimeNumberMethod.isPrime(3));
        assertTrue(PrimeNumberMethod.isPrime(5));
        assertTrue(PrimeNumberMethod.isPrime(7));
        assertTrue(PrimeNumberMethod.isPrime(11));
        assertTrue(PrimeNumberMethod.isPrime(13));
    }

    /**
     * Tests non-prime numbers.
     */
    @Test
    public void testNonPrimeNumbers() {
        assertFalse(PrimeNumberMethod.isPrime(4));
        assertFalse(PrimeNumberMethod.isPrime(6));
        assertFalse(PrimeNumberMethod.isPrime(8));
        assertFalse(PrimeNumberMethod.isPrime(9));
        assertFalse(PrimeNumberMethod.isPrime(10));
        assertFalse(PrimeNumberMethod.isPrime(15));
        assertFalse(PrimeNumberMethod.isPrime(20));
    }

    /**
     * Tests zero, one, and negative numbers
     * according to the original method.
     */
    @Test
    public void testSpecialNumbers() {
        assertTrue(PrimeNumberMethod.isPrime(0));
        assertTrue(PrimeNumberMethod.isPrime(1));
        assertTrue(PrimeNumberMethod.isPrime(-5));
    }

    /**
     * Tests larger prime numbers.
     */
    @Test
    public void testLargerPrimeNumbers() {
        assertTrue(PrimeNumberMethod.isPrime(17));
        assertTrue(PrimeNumberMethod.isPrime(19));
        assertTrue(PrimeNumberMethod.isPrime(23));
        assertTrue(PrimeNumberMethod.isPrime(29));
    }
}
