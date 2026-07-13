package testTDD;

import demotdd.FizzBuzz;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FizzBuzzTest {

    // If number is divisible by 3, print Fizz
    @DisplayName("Divisible by Three")
    @Test
    @Order(1)
    void testForDivisibleByThree() {
        String expected = "Fizz";
        assertEquals(expected, FizzBuzz.compute(3), "Should return Fizz");
    }

    // If number is divisible by 5, print Buzz
    @DisplayName("Divisible by Five")
    @Test
    @Order(2)
    void testForDivisibleByFive() {
        String expected = "Buzz";
        assertEquals(expected, FizzBuzz.compute(5), "Should return Buzz");
    }

    // If number is divisible by 3 and 5, print FizzBuzz
    @DisplayName("Divisible by Three and Five")
    @Test
    @Order(3)
    void testForDivisibleByThreeAndFive() {
        String expected = "FizzBuzz";
        assertEquals(expected, FizzBuzz.compute(15), "Should return FizzBuzz");
    }

    // If number is NOT divisible by 3 or 5, then print the number
    @DisplayName("Not Divisible by Three or Five")
    @Test
    @Order(4)
    void testForNotDivisibleByThreeOrFive() {
        String expected = "1";
        assertEquals(expected, FizzBuzz.compute(1), "Should return 1");
    }

    //ParameterizedTest
    @DisplayName("Loop over array")
    @Test
    @Order(5)
    void testLoopOverArray() {
        String[][] data = {{"1", "1"}, {"2", "2"}, {"3", "Fizz"}, {"4", "4"}, {"5", "Buzz"}, {"6", "Fizz"}, {"7", "7"}};
        for (int i = 0; i < data.length; i++) {
            String value = data[i][0];
            String expected = data[i][1];
            assertEquals(expected, FizzBuzz.compute(Integer.parseInt(value)));
        }
    }

    @DisplayName("Testing with csv data")
    @ParameterizedTest(name = "value={0},expected={1}")
    @CsvSource({"1,1", "2,2", "3,Fizz", "4,4", "5,Buzz", "6,Fizz", "7,7"})
    @Order(6)
    void testCsvData(int value, String expected) {
        assertEquals(expected, FizzBuzz.compute(value));
    }


//    @DisplayName("Testing with Small data file")
//    @ParameterizedTest(name="value={0}, expected={1}")
////    @CsvFileSource(resources="/small-test-data.csv")
//    @Order(5)
//    void testSmallDataFile(int value, String expected) {
//
//        assertEquals(expected, FizzBuzz.compute(value));
//
//    }

}
