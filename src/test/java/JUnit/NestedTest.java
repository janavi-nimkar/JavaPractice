package JUnit;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assertions;

class NestedTest {

    @Nested
    class WhenConditionA {

        @BeforeEach
        void setUp() {
            System.out.println("Setting up for Condition A");
        }

        @Test
        void testA1() {
            System.out.println("Running test A1");
            Assertions.assertTrue(true);
        }

        @Test
        void testA2() {
            System.out.println("Running test A2");
            Assertions.assertTrue(true);
        }
    }

    @Nested
    class WhenConditionB {

        @BeforeEach
        void setUp() {
            System.out.println("Setting up for Condition B");
        }

        @Test
        void testB1() {
            System.out.println("Running test B1");
            Assertions.assertTrue(true);
        }

        @Test
        void testB2() {
            System.out.println("Running test B2");
            Assertions.assertTrue(true);
        }
    }
}
