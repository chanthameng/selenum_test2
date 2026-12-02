import org.example.model.Calculator;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class JUnitTest {
    static Calculator calculator;

    @BeforeAll
    static void start(){
        calculator = new Calculator();
        System.out.println("Starting all test...");
    }

    @BeforeEach
    void beforeTest() {
        System.out.println("Preparing a test");
    }

    @Test
    void testAddition() {
        int result = calculator.add(5, 3);

        assertEquals(8, result);

        System.out.println("Addition test passed");
    }


    @Test
    void testSubtraction() {
        int result = calculator.subtract(5, 3);

        assertEquals(2, result);

        System.out.println("Subtraction test passed");
    }

    @AfterEach
    void afterTest() {
        System.out.println("Finished one test");
    }

    @AfterAll
    static void finish() {
        System.out.println("All tests finished");
    }

}
