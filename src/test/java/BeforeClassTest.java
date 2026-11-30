import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class BeforeClassTest {

    @BeforeClass
    public void setUp() {
        System.out.println("Before Class: Setup");
    }

    @Test
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test
    public void searchTest() {
        System.out.println("Search Test");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("After Class: Cleanup");
    }
}